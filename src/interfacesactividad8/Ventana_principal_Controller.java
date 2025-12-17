/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package interfacesactividad8;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author usuario
 */
public class Ventana_principal_Controller implements Initializable {

    @FXML
    private Button botonPilotos;
    @FXML
    private Button botonEquipos;
    @FXML
    private Button botonPatrocinadores;
    @FXML
    private Button botonSalir;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void irPilotos(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Ventana_pilotos.fxml"));
        Parent nuevaRaiz = loader.load();
        Scene nuevaEscena = new Scene(nuevaRaiz);
        
        Stage escenario = (Stage) botonPilotos.getScene().getWindow();
                
        nuevaEscena.getStylesheets().add("resources/css/Estilo_ventana_pilotos.css");
        
        escenario.setScene(nuevaEscena);
        escenario.show();
    }

    @FXML
    private void irEquipos(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Ventana_equipos.fxml"));
        Parent nuevaRaiz = loader.load();
        Scene nuevaEscena = new Scene(nuevaRaiz);
        nuevaEscena.getStylesheets().add("resources/css/Estilo_ventana_equipos.css");
        Stage escenario = (Stage) botonEquipos.getScene().getWindow();
                
        escenario.setScene(nuevaEscena);
        escenario.show();
    }

    @FXML
    private void irPatrocinadores(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Ventana_patrocinadores.fxml"));
        Parent nuevaRaiz = loader.load();
        Scene nuevaEscena = new Scene(nuevaRaiz);
        nuevaEscena.getStylesheets().add("resources/css/Estilo_ventana_patrocinadores.css");
        Stage escenario = (Stage) botonPatrocinadores.getScene().getWindow();
                
        escenario.setScene(nuevaEscena);
        escenario.show();
    }

    @FXML
    private void salir(ActionEvent event) {
        Platform.exit();
    }
    
}
