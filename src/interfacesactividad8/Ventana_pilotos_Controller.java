/*
 * *Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package interfacesactividad8;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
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
import javafx.stage.StageStyle;

/**
 * FXML Controller class
 *
 * @author usuario
 */
public class Ventana_pilotos_Controller implements Initializable {
    public static String urlPiloto = "";
    @FXML
    private ImageView imagen_logo;
    @FXML
    private Button botonMenu;
    @FXML
    private ImageView imagen1;
    @FXML
    private ImageView imagen2;
    @FXML
    private ImageView imagen3;
    @FXML
    private ImageView imagen4;
    @FXML
    private ImageView imagen5;
    @FXML
    private ImageView imagen10;
    @FXML
    private ImageView imagen20;
    @FXML
    private ImageView imagen6;
    @FXML
    private ImageView imagen7;
    @FXML
    private ImageView imagen8;
    @FXML
    private ImageView imagen9;
    @FXML
    private ImageView imagen16;
    @FXML
    private ImageView imagen17;
    @FXML
    private ImageView imagen18;
    @FXML
    private ImageView imagen19;
    @FXML
    private ImageView imagen11;
    @FXML
    private ImageView imagen12;
    @FXML
    private ImageView imagen13;
    @FXML
    private ImageView imagen14;
    @FXML
    private ImageView imagen15;

    
    public void iniciarImagenesPilotos(ResultSet pilotos) {
        ImageView [] imagenes = new ImageView[] {imagen1, imagen2, imagen3,imagen4,imagen5,imagen6, imagen7, imagen8,imagen9,imagen10,imagen11, imagen12, imagen13,imagen14,imagen15,imagen16, imagen17, imagen18,imagen19,imagen20};
        int contador = 0;
        try {
            while (pilotos.next()) {
                String ruta = "./src/resources/";
                ruta = ruta + pilotos.getString("imagen_piloto");
                imagenes[contador].setImage(crearImagen(ruta));
                imagenes[contador].setUserData(pilotos.getString("imagen_piloto"));
                contador++;
            }
        } catch (SQLException em) {
            System.out.println("ERROR FATAL");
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
    
    public void iniciarImagenLogo() {
      String rutaLogo = "./src/resources/img/general/logo.png";
      imagen_logo.setImage(crearImagen(rutaLogo));
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        iniciarImagenesPilotos(InterfacesActividad8.dao.obtenerTodosLosPilotos());
        iniciarImagenLogo();
        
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
    
    public void irVentanaPilotos() {
        Parent escena1 = null;
        try {
           escena1 = FXMLLoader.load(getClass().getResource("Ventana_datos_piloto.fxml"));
        } catch (IOException em) {
            System.out.println("ERROR FATAL");
        }
        
        Stage etapa1 = new Stage();
        Scene s1 = new Scene(escena1);
        s1.getStylesheets().add("resources/css/Estilo_ventana_datos_piloto.css");
        etapa1.setScene(s1);
        etapa1.show();
        
        Stage etapa2 = (Stage) botonMenu.getScene().getWindow();
        etapa2.close();  
    }

    @FXML
    private void tocarImagen(MouseEvent event) {
        ImageView imagenTocada = (ImageView) event.getSource();
        //FINES DEPURATIVOSSystem.out.println(imagenTocada.getUserData());
        urlPiloto = (String) imagenTocada.getUserData();
        irVentanaPilotos();
        
    }
    
}
