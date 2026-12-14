package CONEXION;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    private static Connection con;
    private String usuario     = "TRANSPK";
    private String contrasenia = "TRANSPK";
    private String url = "jdbc:oracle:thin:"+usuario+"/"+contrasenia+"@localhost:1521:orcl";
    
    public Conexion() {
        try {
            Class.forName("oracle.jdbc.OracleDriver").newInstance();
            this.con = DriverManager.getConnection(url,usuario,contrasenia);
        } catch (Exception e) {
            System.out.println("Error de conexión "+e.getMessage());
        }
    }
    public static Connection obtenerConexion() {
        return con;
    }
}

