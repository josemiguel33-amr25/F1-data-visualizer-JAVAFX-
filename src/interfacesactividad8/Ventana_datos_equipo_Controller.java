/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package interfacesactividad8;

import static interfacesactividad8.InterfacesActividad8.dao;
import static interfacesactividad8.Ventana_equipos_Controller.urlEquipo;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author usuario
 */
public class Ventana_datos_equipo_Controller implements Initializable {

    @FXML
    private ImageView idImagen;
    @FXML
    private TextArea textoEquipo;
    @FXML
    private ImageView idPiloto2;
    @FXML
    private Button idBotonEquipos;
    @FXML
    private Button idBotonMenuPrincipal;
    @FXML
    private ImageView idPiloto1;
    @FXML
    private ImageView piloto2;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {  
        boolean piloto1Puesto = false;
        // imagen logo
        String rutaLogo = "./src/resources/img/general/logo.png";
        idImagen.setImage(crearImagen(rutaLogo));
       try { 
        ResultSet rsHistoria = dao.obtenerHisotriaEquipo(urlEquipo);
        ResultSet imagenes = dao.obtenerPilotosPorEquipo(urlEquipo);
        rsHistoria.next();
        textoEquipo.setText(rsHistoria.getString("historia"));
        
        while (imagenes.next()) {
            String urlIm = "./src/resources/" + imagenes.getString("imagen_piloto");
            if (piloto1Puesto) {
                idPiloto2.setImage(crearImagen(urlIm));
            } else {
                idPiloto1.setImage(crearImagen(urlIm));
                piloto1Puesto = true; 
            } 
        }
       } catch (SQLException em) {
           System.out.println("ERRROR FATAL |14|");
       }
  
        
    }    


     public Image crearImagen(String ruta) {
        Image imagenCargada = null;
        try {
            imagenCargada = new Image(new FileInputStream(ruta));
            //imagen_logo.setImage(imagenCargada);
        } catch (FileNotFoundException ex) {
            System.out.println("La iamgen no existe");
        }
        
        return imagenCargada;
    }

    @FXML
    private void botonEquipos(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Ventana_equipos.fxml"));
            Parent nuevaRaizDatosEquipo = loader.load();
        
            Stage escenarioDatosEquipo  = (Stage)  idBotonEquipos.getScene().getWindow();
            Scene nuevaEscenaDatosEquipo = new Scene(nuevaRaizDatosEquipo);
        
            nuevaEscenaDatosEquipo.getStylesheets().add("resources/css/Estilo_ventana_equipos.css");

            escenarioDatosEquipo.setScene(nuevaEscenaDatosEquipo);
            escenarioDatosEquipo.show();
        } catch (IOException em) {
            System.out.println("ERROR Archivo no detectado");
        }
    }

    @FXML
    private void botonMenuPrincipal(ActionEvent event) {
    
        
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Ventana_principal.fxml"));
            Parent nuevaRaizDatosEquipo = loader.load();
        
            Stage escenarioDatosEquipo  = (Stage) idBotonMenuPrincipal.getScene().getWindow();
            Scene nuevaEscenaDatosEquipo = new Scene(nuevaRaizDatosEquipo);
        
            nuevaEscenaDatosEquipo.getStylesheets().add("resources/css/Estilo_ventana_pilotos.css");

            escenarioDatosEquipo.setScene(nuevaEscenaDatosEquipo);
            escenarioDatosEquipo.show();
        } catch (IOException em) {
            System.out.println("ERROR: Archivo no detectado para volver al menu principal");
        }
        
       
        
    }
    
 

   
    
}