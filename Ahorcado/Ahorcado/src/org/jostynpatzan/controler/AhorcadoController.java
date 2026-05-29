/*
 *Jostyn Fernando Patzan Polanco
  4to Computacion B
  clave: 12
  Guia de aprendizaje 3
  parte de controller
 */
package org.jostynpatzan.controler;

// importamos cada una de las librerias que usaremos o se implementas con las lineas de codigo 
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;

import java.util.Random;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javax.swing.JOptionPane;

/**
 * FXML Controller class
 *
 * @author 4TO COMPUTACIÓN
 */
public class AhorcadoController implements Initializable {

    @FXML private TextArea txtAhorcado;// Área de texto que muestra el ahorcado
    @FXML private TextField txtAdivinanza;// Campo donde el usuario ingresa letras
    @FXML private TextArea txtLetrasIncorrectas;// Área de texto que muestra letras que no pertenecen ala palabra 
    @FXML private Button btnOk;//Botón OK
    @FXML private Button btnRendirse;// Botón para rendirse
    @FXML private Button btnNuevaPartida; // Botón para iniciar nueva partida o una nueva oportunidad
    @FXML private TextField txtPalabra;// Campo que muestra la palabra oculta que se ocultaran con asterisco 
    @FXML private TextArea txtHistorial;// Área de texto que muestra historial de las palabras donde el usuario se rindio,gano,o inicio una nueva palabra 

    // Variables que almacenan las palabras palabra, palabra a adivinar
    private String palabra;
    private String PalabraAdivinar;
    
    private Partida partidaActual;

    ArrayList<Partida> partidas = new ArrayList<>();
    ArrayList<Character> letras = new ArrayList<>();
    ArrayList<String> AhorcadoIntentos = new ArrayList<>(Arrays.asList(
            "+---+\n"
            + "|   |\n"
            + "    |\n"
            + "    |\n"
            + "    |\n"
            + "    |\n"
            + "=========",
            "+---+\n"
            + "|   |\n"
            + " O  |\n"
            + "    |\n"
            + "    |\n"
            + "    |\n"
            + "=========",
            "+---+\n"
            + "|   |\n"
            + " O  |\n"
            + "|   |\n"
            + "    |\n"
            + "    |\n"
            + "=========",
            "+---+\n"
            + "|   |\n"
            + " O  |\n"
            + "/|  |\n"
            + "    |\n"
            + "    |\n"
            + "=========",
            "+---+\n"
            + "|   |\n"
            + " O  |\n"
            + "/|\\ |\n"
            + "    |\n"
            + "    |\n"
            + "=========",
            "+---+\n"
            + "|   |\n"
            + " O  |\n"
            + "/|\\ |\n"
            + "/   |\n"
            + "    |\n"
            + "=========",
            "+---+\n"
            + "|   |\n"
            + " O  |\n"
            + "/|\\ |\n"
            + "/ \\ |\n"
            + "    |\n"
            + "========="
    ));

    // Método para asignar una palabra aleatoria
    public void asignarPalabra() {

        // Crea un objeto Random
        Random random = new Random();
        // Genera un número del 1 al 10 donde solo se tomaran 9 por que ya cuenta el 0 como un digito y se le sumara 1 para completar al 10
        int numeroAleatorio = random.nextInt(10);

        String[] palabras = {
            "ChatGPT",
            "Computacion",
            "ProgramadorStar",
            "BaseDeDatos",
            "Amarrados",
            "WichoUwU",
            "Roblox",
            "Alexandra",
            "coca",
            "pupus"
        };

        try {
            PalabraAdivinar = palabras[numeroAleatorio];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Numero aleatorio fuera de rango");// Mensaje de erro si el usuario llegase a ingresar un caracter que no sea de tipo String
        }

    }
    // Método que oculta la palabra con asteriscos

    public void generarPalabraOculta() {
        StringBuilder palabraOculta = new StringBuilder();// Crea un StringBuilder para que la palabra se puedan modificar el numero de caracteres 
        // Crea un for para ocultar la palabra con asteriscos 
        for (int i = 0; i < PalabraAdivinar.length(); i++) {
            palabraOculta.append("●");
        }
        txtPalabra.setText(String.valueOf(palabraOculta));// Muestra la palabra oculta en la interfaz
        agregarPartida();
    }

    // Método que devuelve la palabra a adivinar
    public String getPalabraAdivinar() {
        return PalabraAdivinar;
    }

    // Método que devuelve la variable palabra
    public String getPalabra() {
        return palabra;
    }

    // Método que procesa la letra ingresada
    public void adivinarLetra(String letra) {

        // Variable para saber si la letra está en la palabra
        boolean letraEncontrada = false;

        StringBuilder palabraOculta = new StringBuilder(txtPalabra.getText());// Obtiene la palabra oculta
        letra = letra.toUpperCase();// Convierte letra a mayúscula
        letras.add(letra.charAt(0));

        // Recorre la palabra
        for (int i = 0; i < PalabraAdivinar.length(); i++) {
            char letraActual = PalabraAdivinar.charAt(i);

            if (Character.toUpperCase(letraActual) == letra.charAt(0)) {// Compara cada una de las letras
                palabraOculta.setCharAt(i, letraActual);// Reemplaza asterisco por letra

                if (!letraEncontrada) {
                    letraEncontrada = true;// Marca como encontrada
                }
            }
        }

        txtPalabra.setText(palabraOculta.toString());// Actualiza la palabra oculta en la interfaz
        txtAdivinanza.clear();// Limpia el campo de entrada

        // Si la letra no estaba en la palabra
        if (!letraEncontrada) {
            int posicion = AhorcadoIntentos.indexOf(txtAhorcado.getText());// Encuentra el estado actual del ahorcado
            if (posicion < AhorcadoIntentos.size() - 1) {// Si no ha llegado al final

                txtAhorcado.setText(AhorcadoIntentos.get(posicion + 1));// Actualiza al siguiente estado
            } else {
                JOptionPane.showMessageDialog(null, "Perdiste :(", "Mensaje", JOptionPane.INFORMATION_MESSAGE);
                txtPalabra.clear();
                terminarPartida();// Termina partida si ya no hay más intentos
            }
            txtLetrasIncorrectas.appendText(letra + ""); // Muestra letra incorrecta
        }

        // Si el jugador ganó
        if (palabraOculta.toString().equals(PalabraAdivinar)) {
            JOptionPane.showMessageDialog(null, "Has ganado !" + "\n" + "Haz click en el Button Ok para continuar");// Se muestra el mensaje de felicitaciones 
            txtLetrasIncorrectas.clear(); // Limpia las letras incorrectas
            txtPalabra.clear(); // Borra o limpia la palabra
            txtAhorcado.setText(AhorcadoIntentos.get(0));// Reinicia el ahorcado
            terminarPartida();// Termina partida
            mostrarHistorial();// Muestra historial de las palabras 
        }

    }
    
    public void agregarPartida(){
        int contador = 1;

        for (Partida p : partidas) {
            if (p.getPalabra().equals(PalabraAdivinar)) {
                contador = p.getAparicion() + 1;
            }
        }

        partidaActual = new Partida(PalabraAdivinar, contador);
        partidas.add(partidaActual);
    }

    // Método para mostrar el historial de las partidas
    public void mostrarHistorial() {
        partidaActual.detenerTiempo();
        StringBuilder historial = new StringBuilder();// Crea StringBuilder para el historial
        
        partidas.forEach((p) -> {
            historial.append(p);
        });
        
        txtHistorial.setText(historial.toString());// Muestra el historial en la interfaz
    }
    
    // Método que indica fin del juego o la partida 
    public void terminarPartida() {
        System.out.println(" Fin del juego");// Muestra mensaje en la consola
        letras.clear();
        txtAdivinanza.setDisable(true);
        btnOk.setDisable(true);
        btnRendirse.setDisable(true);
        btnNuevaPartida.setDisable(false);
        
    }

    // Método que agrega letra incorrecta este no lo usamos directamente
    public void agregarLetraIncorrecta(String letra) {
        txtLetrasIncorrectas.appendText(letra + " ");// Muestra letra incorrecta
    }

    // Método para rendirse
    public void rendirse() {
        mostrarHistorial();// Muestra historial
        txtLetrasIncorrectas.clear();// Limpia las letras incorrectas
        txtPalabra.clear();
        txtAhorcado.setText(AhorcadoIntentos.get(0));// Reinicia el ahorcado
        letras.clear();
        btnNuevaPartida.setDisable(false);
        btnRendirse.setDisable(true);
    }

    // Evento al presionar rendirse
    @FXML
    public void handleRendirse(ActionEvent event) {
        rendirse();//Llamamos al método rendirse
    }

    // Evento al presionar nueva partida
    @FXML
    public void handleNuevaPartida(ActionEvent event) {
        nuevaPartida();// Llamamos al método nuevaPartida
    }

    // Método para iniciar nueva partida
    public void nuevaPartida() {
        mostrarHistorial();
        asignarPalabra(); // Asigna una nueva palabra
        generarPalabraOculta();// Genera la palabra oculta
        txtLetrasIncorrectas.clear();// Limpia las letras incorrectas
        txtAhorcado.setText(AhorcadoIntentos.get(0)); // Reinicia ahorcado
        txtAdivinanza.setDisable(false);
        btnOk.setDisable(false);
        btnRendirse.setDisable(false);
        btnNuevaPartida.setDisable(true);
    }

    // Evento al presionar botón OK
    @FXML
    public void handleButtonAction(ActionEvent event) {
        String letra = txtAdivinanza.getText().toUpperCase();// Obtiene letra ingresada
        // Valida que sea una letra
        if (letra.length() == 1 && Character.isLetter(letra.charAt(0))) {
            if (!letras.contains(Character.toUpperCase(letra.charAt(0)))) {
                adivinarLetra(letra);// Llama método adivinarLetra
            } else{
                JOptionPane.showMessageDialog(null, "La letra ingresada ya se encuentra", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        } else {
            System.out.println("Porfavor ingrese una letra valida !!!");// Mensaje de error en la consola
        }
        txtAdivinanza.clear(); 
    }

    // Método que se ejecuta al iniciar la interfaz
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        txtAhorcado.setEditable(false); // Ahorcado no editable
        txtLetrasIncorrectas.setEditable(false);// Letras incorrectas no editable
        txtAhorcado.setText(AhorcadoIntentos.get(0));// Inicializa ahorcado
        txtPalabra.setEditable(false);// Palabra no editable
        btnNuevaPartida.setDisable(true);
    }

}
