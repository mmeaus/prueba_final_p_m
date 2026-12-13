package CONTROLADOR;

import CONEXION.Conexion;
import MODELO.Entrenador;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DaoEntrenador {
    private Connection con;

    public DaoEntrenador() {
    }
    
    //AGREGAR
    public boolean agregarEntrenador(Entrenador en) throws SQLException{
        boolean centinela = false;
        try {
            this.con = new Conexion().obtenerConexion();
            String query = "insert into ENTRENADOR values(?,?,?,?,?,?)";
            CallableStatement cs = this.con.prepareCall(query);
            cs.setString(1, en.getRut());
            cs.setString(2, en.getNombre());
            cs.setString(3, en.getApellido());
            cs.setString(4, en.getRegion());
            cs.setInt(5, en.getEdad());
            cs.setString(6, String.valueOf(en.getGenero()));
            
            if(cs.executeUpdate()>0){
                centinela = true;
            }
            
        } catch (Exception e) {
            System.out.println("Error al agregar "+e.getMessage());
        } finally {
            this.con.close();
        }
        return centinela;
    }
    
    //ELIMINAR
    public boolean eliminarEntrenador(String rut) throws SQLException{
        boolean centinela = false;
        try {
            this.con = new Conexion().obtenerConexion();
            String query = "delete from ENTRENADOR where rut = '"+rut+"'";
            CallableStatement cs = this.con.prepareCall(query);
        
            if(cs.executeUpdate()>0){
                centinela = true;
            }
        } catch (Exception e) {
            System.out.println("Error al eliminar "+e.getMessage());
        } finally {
            this.con.close();
        }
        return centinela;
    }
    
    //ACTUALIZAR
    
public boolean actualizarEntrenador(Entrenador en) throws SQLException {
    boolean centinela = false;
    try {
        this.con = new Conexion().obtenerConexion();
        String query = "UPDATE ENTRENADOR SET nombre = ?,"
                + " apellido = ?,"
                + " region = ?,"
                + " edad = ?,"
                + " genero = ?"
                + " WHERE rut = ?";
        CallableStatement cs = this.con.prepareCall(query);
        cs.setString(1, en.getNombre());
        cs.setString(2, en.getApellido());
        cs.setString(3, en.getRegion());
        cs.setInt(4, en.getEdad());
        cs.setString(5, String.valueOf(en.getGenero()));
        cs.setString(6, en.getRut());

        System.out.println("RUT enviado: " + en.getRut());
        System.out.println("Nombre enviado: " + en.getNombre());
        System.out.println("Apellido enviado: " + en.getApellido());

        int filas = cs.executeUpdate();
        
        System.out.println("Filas actualizadas: " + filas);

        if (filas > 0) {
            centinela = true;
        }

    } catch (Exception e) {
        System.out.println("Error al actualizar " + e.getMessage());

    } finally {
            this.con.close();
    }

    return centinela;
}

    
    
    //LISTAR
    public ArrayList<Entrenador> listarEntrenador() throws SQLException{
        ArrayList<Entrenador> listaEn = new ArrayList<>();
        try {
            this.con = new Conexion().obtenerConexion();
            String query = "select * from ENTRENADOR";
            CallableStatement cs = this.con.prepareCall(query);
            ResultSet rs = cs.executeQuery();
            
            while(rs.next()){
                Entrenador en = new Entrenador();
                en.setRut(rs.getString("RUT"));
                en.setNombre(rs.getString("NOMBRE"));
                en.setApellido(rs.getString("APELLIDO"));
                en.setRegion(rs.getString("REGION"));
                en.setEdad(rs.getInt("EDAD"));
                en.setGenero(rs.getString("GENERO").charAt(0));
                
                
                listaEn.add(en);
            }
            
        } catch (Exception e) {
            System.out.println("Error al listar "+e.getMessage());
        } finally {
            this.con.close();
        }
        return listaEn;
    }
    
    //BUSCAR
    public Entrenador buscarEntrenador(String rut) throws SQLException{
        Entrenador en = null; 
        try {
            this.con = new Conexion().obtenerConexion();
            String query = "select * from Entrenador where rut = '"+rut+"'";
            CallableStatement cs = this.con.prepareCall(query);
            
            ResultSet rs = cs.executeQuery();
            
            while(rs.next()){
                en = new Entrenador(); //cuando se encuentra se instancia
                en.setRut(rs.getString("RUT"));
                en.setNombre(rs.getString("NOMBRE"));
                en.setApellido(rs.getString("APELLIDO"));
                en.setRegion(rs.getString("REGION"));
                en.setEdad(rs.getInt("EDAD"));
                en.setGenero(rs.getString("GENERO").charAt(0));
            }
            
        } catch (Exception e) {
            System.out.println("Error al Buscar "+e.getMessage());
        } finally {
            this.con.close();
        }
        return en;
    }
    
}
