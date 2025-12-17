/*
 * *Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package interfacesactividad8;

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
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author usuario
 */
public class Ventana_patrocinadores_Controller implements Initializable {
    public static String urlpatrocinador = "";

    @FXML
    private ImageView imagen_logo;
    @FXML
    private Button botonMenu;
    @FXML
    private ImageView patrocinador1;
    @FXML
    private ImageView patrocinador2;
    @FXML
    private ImageView patrocinador3;
    @FXML
    private ImageView patrocinador4;
    @FXML
    private ImageView patrocinador5;
    @FXML
    private ImageView patrocinador6;
    @FXML
    private ImageView patrocinador7;
    @FXML
    private ImageView patrocinador8;
    @FXML
    private ImageView patrocinador9;
    @FXML
    private ImageView patrocinador10;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        iniciarImagenesEquipos(InterfacesActividad8.dao.obtenerTodosLosPatrocinadores());
        iniciarImagenLogo();
    }    
    
    public void iniciarImagenesEquipos(ResultSet pilotos) {
        ImageView [] imagenes = new ImageView[] {patrocinador1, patrocinador2, patrocinador3,patrocinador4,patrocinador5,patrocinador6, patrocinador7, patrocinador8,patrocinador9,patrocinador10};
        int contador = 0;
        try {
            while (pilotos.next()) {
                String ruta = "./src/resources/";
                ruta = ruta + pilotos.getString("imagen_logo");
                imagenes[contador].setImage(crearImagen(ruta));
                imagenes[contador].setUserData(pilotos.getString("imagen_logo"));
                contador++;
            }
        } catch (SQLException em) {
            System.out.println("ERROR FATAL");
        }
    }
    
    public void iniciarImagenLogo() {
      String rutaLogo = "./src/resources/img/general/logo.png";
      imagen_logo.setImage(crearImagen(rutaLogo));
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
        
        Stage etapa2 = (Stage) botonMenu.getScene().getWindow();
        etapa2.close();  
    }
    
    public void irVentanaPatrocinadores() {
        Parent escena1 = null;
        try {
           escena1 = FXMLLoader.load(getClass().getResource("Ventana_datos_patrocinador.fxml"));
        } catch (IOException em) {
            System.out.println("ERROR FATAL");
        }
        
        Stage etapa1 = new Stage();
        Scene s1 = new Scene(escena1);
        s1.getStylesheets().add("resources/css/Estilo_ventana_patrocinadores.css");
        etapa1.setScene(s1);
        etapa1.show();
        
        Stage etapa2 = (Stage) botonMenu.getScene().getWindow();
        etapa2.close();  
    }
    
   @FXML
    private void tocarImagen(MouseEvent event) {
        ImageView imagenTocada = (ImageView) event.getSource();
        //FINES DEPURATIVOSSystem.out.println(imagenTocada.getUserData());
        urlpatrocinador = (String) imagenTocada.getUserData();
        irVentanaPatrocinadores();
        
    }
    
}
