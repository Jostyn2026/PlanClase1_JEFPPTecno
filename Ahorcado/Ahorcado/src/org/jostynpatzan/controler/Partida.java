/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.jostynpatzan.controler;

import java.time.Duration;
import java.time.Instant;

/**
 *
 * @author Jostyn Patzan
 */
public class Partida {

    private static int contadorId;
    private final int id;
    private final String palabra;
    private final int aparicion;
    private final Instant tiempoInicio;
    private String tiempo;

    public Partida(String palabra, int aparicion) {
        this.id = ++Partida.contadorId;
        this.palabra = palabra;
        this.aparicion = aparicion;
        this.tiempoInicio = Instant.now();
    }

    public void detenerTiempo() {
        Instant tiempoFin = Instant.now();
        Duration duracion = Duration.between(tiempoInicio, tiempoFin);

        long millis = duracion.toMillis();
        long minutos = millis / 60000;
        long segundos = (millis % 60000) / 1000;
        long centesimas = (millis % 1000) / 10;

        tiempo = String.format("%02d:%02d.%02d", minutos, segundos, centesimas);
    }

    @Override
    public String toString() {
        return String.format(
                "╔════════════════════\n"
                + "║ 📌 Número de partida : %-3d\n"
                + "║ 🔤 Palabra          : %-10s\n"
                + "║ 🔢 Aparición        : %-3d\n"
                + "║ ⏱  Tiempo           : %-8s\n"
                + "╚════════════════════\n",
                id, palabra, aparicion, tiempo
        );
    }
    
    public String getPalabra() {
        return palabra;
    }
    
    public int getAparicion() {
        return aparicion;
    }

}
