/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXML.java to edit this template
 */
package interfacesactividad8;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author usuario
 */
public class InterfacesActividad8 extends Application {
    public static Dao dao;
    
    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("Ventana_principal.fxml"));
        Scene scene = new Scene(root);
        
        stage.setScene(scene);
        stage.show();
        
        scene.getStylesheets().add("resources/css/Estilo_ventana_principal.css");
        //Conexion a base de datos
        String url = "jdbc:mysql://localhost:3306/f33_db?serverTimezone=UTC";
        String nombre = "root";
        String contrasenia = "fernandoalonso";
        
        dao = new Dao(url, nombre, contrasenia);
        
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
