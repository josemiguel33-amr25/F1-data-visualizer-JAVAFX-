/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfacesactividad8;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

/**
 * *
 * @author Pcx
 */
public class Dao {

    private String url;
    private String nombre;
    private String contrasenia;
    private Connection co;
    
    public Dao(String url, String nombre, String contrasenia) {
        this.url = url;
        this.nombre = nombre;
        this.contrasenia = contrasenia;
        this.co = null;
        crearConexion();
    }
    
    public void crearConexion() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            this.co = DriverManager.getConnection(url, nombre, contrasenia);
        } catch (ClassNotFoundException em) {
            System.out.println("ERROR FATAL |14|");
        } catch (SQLException me) {
            System.out.println("ERROR FATAL EN SQL");
        }
        
    }
    
    public ResultSet obtenerDatosPiloto(String url) {
        ResultSet rs = null;
        Statement stm = null;
        String script = "SELECT e.nombre_equipo, p.numero, p.nombre, p.apellido, p.peso, p.altura, p.nacionalidad, p.imagen_piloto FROM pilotos p INNER JOIN equipos e ON p.id_equipo = e.id_equipo WHERE p.imagen_piloto =" + "\"" + url + "\"";
        try {
            stm = co.createStatement();
            rs = stm.executeQuery(script);
            //stm.close();
        } catch (SQLException sqlEx) {
            System.out.println("ERROR FATAL SQL STATEMENT");
        }
  
        return rs;
    }
    
    
    public ResultSet obtenerDatosPatrocinador(String url) {
        ResultSet rs = null;
        Statement stm = null;
        String script = "select nombre_patrocinador, historia, imagen_logo from patrocinadores where imagen_logo = " + "\""  + url +  "\"";
        try {
            stm = co.createStatement();
            rs = stm.executeQuery(script);
            //stm.close();
        } catch (SQLException sqlEx) {
            System.out.println("ERROR FATAL SQL STATEMENT");
        }
  
        return rs;
    }
    
    
    public ResultSet obtenerPilotosPorPatrocinador(String url) {
        ResultSet rs = null;
        Statement stm = null;
        String script = "SELECT p.nombre FROM pilotos p INNER JOIN pilotos_patrocinadores pp ON p.codigo = pp.id_piloto INNER JOIN patrocinadores pat ON pp.id_patrocinador = pat.id_patrocinador WHERE pat.imagen_logo = " +  "\"" + url + "\"";
        try {
            stm = co.createStatement();
            rs = stm.executeQuery(script);
            //stm.close();
        } catch (SQLException sqlEx) {
            System.out.println("ERROR FATAL SQL STATEMENT");
        }
        
        
        return rs;
    }
    
    public ResultSet obtenerHisotriaEquipo(String urlImagen) {
       ResultSet rs = null;
        Statement stm = null;
        String script = "SELECT historia FROM equipos where imagen_moto = " +  "\"" + urlImagen + "\"";
        try {
            stm = co.createStatement();
            rs = stm.executeQuery(script);
            //stm.close();
        } catch (SQLException sqlEx) {
            System.out.println("ERROR FATAL SQL STATEMENT");
        }
  
        return rs;
    }
    
    public ResultSet obtenerPilotosPorEquipo(String urlImagen) {
        ResultSet rs = null;
        Statement stm = null;
        String script = "SELECT p.imagen_piloto FROM pilotos p INNER JOIN equipos e ON p.id_equipo = e.id_equipo WHERE e.imagen_moto = " + "\"" + urlImagen + "\"";
        try {
            stm = co.createStatement();
            rs = stm.executeQuery(script);
            //stm.close();
        } catch (SQLException sqlEx) {
            System.out.println("ERROR FATAL SQL STATEMENT");
        }
  
        return rs;
    }
    
    public ResultSet obtenerTodosLosPilotos() {
        ResultSet rs = null;
        Statement stm = null;
        String script = "SELECT e.nombre_equipo,  p.apellido, p.imagen_piloto FROM pilotos p INNER JOIN equipos e ON p.id_equipo = e.id_equipo";
        System.out.println(script);
        try {
            stm = co.createStatement();
            rs = stm.executeQuery("SELECT e.nombre_equipo,  p.apellido, p.imagen_piloto FROM pilotos p INNER JOIN equipos e ON p.id_equipo = e.id_equipo");
            //stm.close();
        } catch (SQLException sqlEx) {
            System.out.println("ERROR FATAL SQL STATEMENT");
        }
  
        return rs;
    }
    
    public ResultSet obtenerTodosLosEquipos() {
        ResultSet rs = null;
        Statement stm = null;
        String script = "select imagen_moto from equipos";
        try {
            stm = co.createStatement();
            rs = stm.executeQuery(script);
            //stm.close();
        } catch (SQLException sqlEx) {
            System.out.println("ERROR FATAL SQL STATEMENT");
        }
  
        return rs;
    }
    
    public ResultSet obtenerTodosLosPatrocinadores() {
        ResultSet rs = null;
        Statement stm = null;
        String script = "select nombre_patrocinador, imagen_logo from patrocinadores";
        try {
            stm = co.createStatement();
            rs = stm.executeQuery(script);
            //stm.close();
        } catch (SQLException sqlEx) {
            System.out.println("ERROR FATAL SQL STATEMENT");
        }
  
        return rs;
    }
    
   
            
            
    
    
    
}
