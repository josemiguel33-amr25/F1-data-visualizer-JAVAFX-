/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package interfacesactividad8;

import static interfacesactividad8.InterfacesActividad8.dao;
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
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author usuario
 */
public class Ventana_datos_piloto_Controller implements Initializable {

    @FXML
    private Label nombre;
    @FXML
    private Label numero;
    @FXML
    private Label apellido;
    @FXML
    private Label equipo;
    @FXML
    private Label peso;
    @FXML
    private Label altura;
    @FXML
    private Label nacionalidad;
    @FXML
    private Button botonMenuPrincipal;
    @FXML
    private Button botonVolver;
    @FXML
    private ImageView fotoPiloto;
    @FXML
    private ImageView fotoPiloto1;
    @FXML
    private ImageView logoF1;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb)  {
       logoF1.setImage(crearImagen("./src/resources/img/general/logo.png"));
       ResultSet rs =  dao.obtenerDatosPiloto(Ventana_pilotos_Controller.urlPiloto);
       try {
        rs.next();
        String apellido = rs.getString("nombre") + " " + rs.getString("apellido");
        String numeroSeleccionado = rs.getInt("numero") + "";
        String alturaSelec = rs.getDouble("altura") + "";
        String pesoSelec = rs.getDouble("peso") + "";
        String urlPiloto  = "./src/resources/" + rs.getString("imagen_piloto");
        
        numero.setText(numeroSeleccionado);
        nombre.setText(apellido);
        nacionalidad.setText(rs.getString("nacionalidad"));
        altura.setText(alturaSelec);
        peso.setText(pesoSelec);
        equipo.setText(rs.getString("e.nombre_equipo"));
        fotoPiloto.setImage(crearImagen(urlPiloto));
        
        
       } catch(SQLException em) {
           System.out.println("ERROR FATAL |14|");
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
    private void irMenuPrincipal(ActionEvent event) {
       Parent escena1 = null;
        try {
           escena1 = FXMLLoader.load(getClass().getResource("Ventana_principal.fxml"));
        } catch (IOException em) {
            System.out.println("ERROR FATAL");
        }
        
        Stage etapa1 = new Stage();
        Scene s1 = new Scene(escena1);
        s1.getStylesheets().add("resources/css/Estilo_ventana_principal.css");
        etapa1.setScene(s1);
        etapa1.show();
        
        Stage etapa2 = (Stage) botonMenuPrincipal.getScene().getWindow();
        etapa2.close(); 
        
    }

    @FXML
    private void volverAnterior(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Ventana_pilotos.fxml"));
        Parent nuevaRaiz = loader.load();
        Scene nuevaEscena = new Scene(nuevaRaiz);
        
        Stage escenario = (Stage) botonVolver.getScene().getWindow();
                
        nuevaEscena.getStylesheets().add("resources/css/Estilo_ventana_pilotos.css");
        
        escenario.setScene(nuevaEscena);
        escenario.show();
    }
    
}
