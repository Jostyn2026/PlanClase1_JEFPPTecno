/*
 *Jostyn Fernando Patzan Polanco
  4to Computacion B
  clave: 12
  Guia de aprendizaje 3
  parte main
 */
package org.jostynpatzan.ahorcado;


import javafx.scene.image.Image;
import java.io.IOException; 
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.jostynpatzan.controler.AhorcadoController;

/**
 *
 * @author 4TO COMPUTACIÓN
 */
// Hereda de Application para JavaFX
public class main extends Application {
    
     // Método principal que inicia la aplicación
    @Override
    public void start(Stage escenario) throws IOException{
     try{   
      FXMLLoader loader = new FXMLLoader (getClass().getResource("/org/jostynpatzan/view/ahorcadoview.fxml")); // Carga el archivo FXML que contiene la interfaz 
      Parent root = loader.load();// Carga la jerarquía de nodos desde el FXML
      
      AhorcadoController juego = loader.getController();// Obtiene el controlador asociado al FXML
      juego.asignarPalabra();// Asigna una palabra aleatoria para el juego
      juego.generarPalabraOculta();// Genera la palabra oculta con asteriscos
      
      escenario.setScene(new Scene (root , 903 ,515));// Crea la vista con tamaño específico
      escenario.setTitle("El Juego del Ahorcado");//Título de la ventana
      
      
      escenario.getIcons().add(new Image("/org/jostynpatzan/utils/palito.png")); //logo de la applicacion


      escenario.show();// Muestra la ventana principal
              
              
     }catch (Exception e) { // Captura cualquier excepción durante la carga
         e.printStackTrace();// Muestra el error en la consola
     }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        // Lanza la aplicación JavaFX
        launch(args);
    }
    
}
