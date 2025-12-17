/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package interfacesactividad8;

import static interfacesactividad8.InterfacesActividad8.dao;
import static interfacesactividad8.Ventana_patrocinadores_Controller.urlpatrocinador;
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
public class Ventana_datos_patrocinador_Controller implements Initializable {

    @FXML
    private ImageView idImagen;
    @FXML
    private TextArea textoEquipoHistoriaPatrocina;
    @FXML
    private ImageView idPiloto2;
    @FXML
    private Button idBotonEquiposPatrocinadores;
    @FXML
    private Button idBotonMenuPrincipalPatr;
    @FXML
    private ImageView idPiloto1;
    @FXML
    private ImageView idImagenPatrocinador;
    @FXML
    private VBox idVbox;
    @FXML
    private ListView<String> idListaPilotosPatrocinados;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        String rutaLogo = "./src/resources/img/general/logo.png";
        String rutaImagen = "./src/resources/" + urlpatrocinador;
        idImagen.setImage(crearImagen(rutaLogo));
        idImagenPatrocinador.setImage(crearImagen(rutaImagen));
        String prueba = urlpatrocinador;
        
        try {
            ResultSet rs = dao.obtenerDatosPatrocinador(urlpatrocinador);
            ResultSet rsPilotos = dao.obtenerPilotosPorPatrocinador(urlpatrocinador);
            rs.next();
            textoEquipoHistoriaPatrocina.setText(rs.getString("historia"));
            
            while (rsPilotos.next()) {
                idListaPilotosPatrocinados.getItems().add(rsPilotos.getString("nombre"));
            }
                    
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
    private void botonEquiposPatrocinadores(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Ventana_patrocinadores.fxml"));
            Parent nuevaRaizDatosEquipo = loader.load();
        
            Stage escenarioDatosEquipo  = (Stage)  idBotonEquiposPatrocinadores.getScene().getWindow();
            Scene nuevaEscenaDatosEquipo = new Scene(nuevaRaizDatosEquipo);
        
            nuevaEscenaDatosEquipo.getStylesheets().add("resources/css/Estilo_ventana_patrocinadores.css");

            escenarioDatosEquipo.setScene(nuevaEscenaDatosEquipo);
            escenarioDatosEquipo.show();
        } catch (IOException em) {
            System.out.println("ERROR Archivo no detectado");
        }
    }

    @FXML
    private void botonMenuPrincipalPatrocinadores(ActionEvent event) {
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
        Stage etapa2 = (Stage) idBotonMenuPrincipalPatr.getScene().getWindow();
        etapa2.close(); 
    }
    
}