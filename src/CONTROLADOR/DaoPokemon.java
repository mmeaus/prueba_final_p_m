package CONTROLADOR;

import CONEXION.Conexion;
import MODELO.Pokemon;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DaoPokemon {
    private Connection con;

    public DaoPokemon() {
    }
    
    //AGREGAR
    public boolean agregarPokemon(Pokemon p) throws SQLException{
        boolean centinela = false;
        try {
            this.con = new Conexion().obtenerConexion();
            String query = "insert into POKEMON values(?,?,?,?,?,?)";
            CallableStatement cs = this.con.prepareCall(query);
            cs.setInt(1, p.getCodigo());
            cs.setString(2, p.getNombre());
            cs.setString(3, p.getTipo());
            cs.setInt(4, p.getNivel());
            cs.setInt(5, p.getExperiencia());
            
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
    public boolean eliminarPokemon(int codigo) throws SQLException{
        boolean centinela = false;
        try {
            this.con = new Conexion().obtenerConexion();
            String query = "delete from POKEMON where rut = '"+codigo+"'";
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
    public boolean actualizarPokemon(Pokemon p) throws SQLException{
        boolean centinela = false;
        try {
            this.con = new Conexion().obtenerConexion();
            String query = "update ENTRENADOR set nombre = ?," +
"                                tipo = ?," +
"                                nivel = ?," +
"                                experiencia = ?" +
"                                where codigo = ?";
            CallableStatement cs = this.con.prepareCall(query);
            cs.setInt(1, p.getCodigo());
            cs.setString(2, p.getNombre());
            cs.setString(3, p.getTipo());
            cs.setInt(4, p.getNivel());
            cs.setInt(5, p.getExperiencia());
            
            if(cs.executeUpdate()>0){
                centinela = true;
            }
            
        } catch (Exception e) {
            System.out.println("Error al actualizar "+e.getMessage());
        } finally {
            this.con.close();
        }
        return centinela;
    }
    
    
    //LISTAR
    public ArrayList<Pokemon> listarPokemon() throws SQLException{
        ArrayList<Pokemon> listaPo = new ArrayList<>();
        try {
            this.con = new Conexion().obtenerConexion();
            String query = "select * from JUGADOR order by numero asc";
            CallableStatement cs = this.con.prepareCall(query);
            ResultSet rs = cs.executeQuery();
            
            while(rs.next()){
                Pokemon p = new Pokemon();
                p.setCodigo(rs.getInt("CODIGO"));
                p.setNombre(rs.getString("NOMBRE"));
                p.setTipo(rs.getString("TIPO"));
                p.setNivel(rs.getInt("NIVEL"));
                p.setExperiencia(rs.getInt("EXPERIENCIA"));
                listaPo.add(p);
            }
            
        } catch (Exception e) {
            System.out.println("Error al listar "+e.getMessage());
        } finally {
            this.con.close();
        }
        return listaPo;
    }
    
    //BUSCAR
    public Pokemon buscarPokemon(int codigo) throws SQLException{
        Pokemon p = null;
        try {
            this.con = new Conexion().obtenerConexion();
            String query = "select * from Entrenador where rut = '"+codigo+"'";
            CallableStatement cs = this.con.prepareCall(query);
            
            ResultSet rs = cs.executeQuery();
            
            while(rs.next()){
                p = new Pokemon();
                p.setCodigo(rs.getInt("CODIGO"));
                p.setNombre(rs.getString("NOMBRE"));
                p.setTipo(rs.getString("TIPO"));
                p.setNivel(rs.getInt("NIVEL"));
                p.setExperiencia(rs.getInt("EXPERIENCIA"));
            }
            
        } catch (Exception e) {
            System.out.println("Error al listar "+e.getMessage());
        } finally {
            this.con.close();
        }
        return p;
    }
    
}
