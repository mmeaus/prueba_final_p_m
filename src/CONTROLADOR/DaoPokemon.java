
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

    // AGREGAR
    public boolean agregarPokemon(Pokemon p) throws SQLException {
    boolean centinela = false;
    try {
        this.con = new Conexion().obtenerConexion();
        // Comprobar cuantos Pokemon tiene el entrenador
        String consulta = "SELECT COUNT(*) FROM POKEMON WHERE FK_ENTRENADOR = ?";

        CallableStatement cs1 = this.con.prepareCall(consulta);
        cs1.setString(1, p.getFk_entrenador());
        ResultSet rs = cs1.executeQuery();
        int cantidad = 0;
        if (rs.next()) {
            cantidad = rs.getInt(1);
        }
        if (cantidad >= 6) {
            System.out.println("El entrenador ya tiene 6 Pokemon.");
            return false;
        }
        // Agregar Pokemon
        String query = "INSERT INTO POKEMON VALUES(?,?,?,?,?,?)";
        CallableStatement cs = this.con.prepareCall(query);
        cs.setInt(1, p.getCodigo());
        cs.setString(2, p.getNombre());
        cs.setString(3, p.getTipo());
        cs.setInt(4, p.getNivel());
        cs.setInt(5, p.getExperiencia());
        cs.setString(6, p.getFk_entrenador());
        if (cs.executeUpdate() > 0) {
            centinela = true;
        }
    } catch (Exception e) {
        System.out.println("Error al agregar Pokemon: " + e.getMessage());
    } finally {
        if (this.con != null) {
            this.con.close();
        }
    }
    return centinela;
}
    
public int contarPokemon(String rut) throws SQLException {
    int cantidad = 0;
    try {
        this.con = new Conexion().obtenerConexion();
        String query = "SELECT COUNT(*) FROM POKEMON WHERE FK_ENTRENADOR = ?";

        CallableStatement cs = this.con.prepareCall(query);
        cs.setString(1, rut);
        ResultSet rs = cs.executeQuery();
        if (rs.next()) {
            cantidad = rs.getInt(1);
        }
    } catch (Exception e) {
        System.out.println("Error al contar Pokemon: " + e.getMessage());
    } finally {
        if (this.con != null) {
            this.con.close();
        }
    }

    return cantidad;
}




public boolean aumentarExperienciaPokemon(int codigo) throws SQLException {
    boolean centinela = false;

    try {
        this.con = new Conexion().obtenerConexion();

        String query = "SELECT EXPERIENCIA, NIVEL FROM POKEMON WHERE CODIGO = ?";
        CallableStatement cs = this.con.prepareCall(query);
        cs.setInt(1, codigo);

        ResultSet rs = cs.executeQuery();

        if (rs.next()) {
            int experiencia = rs.getInt("EXPERIENCIA");
            int nivel = rs.getInt("NIVEL");

            if (nivel >= 100) {
                return false;
            }

            experiencia = (int) Math.round(experiencia * 1.25);

            if (experiencia >= 10000) {
                nivel++;
                experiencia = experiencia - 10000;
            }

            String actualizar = "UPDATE POKEMON SET EXPERIENCIA = ?, NIVEL = ? WHERE CODIGO = ?";
            CallableStatement cs2 = this.con.prepareCall(actualizar);

            cs2.setInt(1, experiencia);
            cs2.setInt(2, nivel);
            cs2.setInt(3, codigo);

            if (cs2.executeUpdate() > 0) {
                centinela = true;
            }
        }

    } catch (Exception e) {
        System.out.println("Error al aumentar experiencia: " + e.getMessage());
    } finally {
        if (this.con != null) {
            this.con.close();
        }
    }

    return centinela;
}





    // ELIMINAR
    public boolean eliminarPokemon(int codigo) throws SQLException {
        boolean centinela = false;
        try {
            this.con = new Conexion().obtenerConexion();
            String query = "delete from POKEMON where codigo = ?";
            CallableStatement cs = this.con.prepareCall(query);
            cs.setInt(1, codigo);

            if (cs.executeUpdate() > 0) {
                centinela = true;
            }
        } catch (Exception e) {
            System.out.println("Error al eliminar " + e.getMessage());
        } finally {
            this.con.close();
        }
        return centinela;
    }

    // ACTUALIZAR
    public boolean actualizarPokemon(Pokemon p) throws SQLException {
        boolean centinela = false;
        try {
            this.con = new Conexion().obtenerConexion();
            String query = "update POKEMON set nombre = ?, tipo = ?, nivel = ?, experiencia = ?, fk_entrenador = ? where codigo = ?";
            CallableStatement cs = this.con.prepareCall(query);
            cs.setString(1, p.getNombre());
            cs.setString(2, p.getTipo());
            cs.setInt(3, p.getNivel());
            cs.setInt(4, p.getExperiencia());
            cs.setString(5, p.getFk_entrenador());
            cs.setInt(6, p.getCodigo());

            if (cs.executeUpdate() > 0) {
                centinela = true;
            }

        } catch (Exception e) {
            System.out.println("Error al actualizar " + e.getMessage());
        } finally {
            this.con.close();
        }
        return centinela;
    }

    // LISTAR
    public ArrayList<Pokemon> listarPokemon() throws SQLException {
        ArrayList<Pokemon> listaPo = new ArrayList<>();
        try {
            this.con = new Conexion().obtenerConexion();
            String query = "select * from POKEMON order by CODIGO asc";
            CallableStatement cs = this.con.prepareCall(query);
            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                Pokemon p = new Pokemon();
                p.setCodigo(rs.getInt("CODIGO"));
                p.setNombre(rs.getString("NOMBRE"));
                p.setTipo(rs.getString("TIPO"));
                p.setNivel(rs.getInt("NIVEL"));
                p.setExperiencia(rs.getInt("EXPERIENCIA"));
                p.setFk_entrenador(rs.getString("FK_ENTRENADOR"));
                listaPo.add(p);
            }

        } catch (Exception e) {
            System.out.println("Error al listar " + e.getMessage());
        } finally {
            this.con.close();
        }
        return listaPo;
    }

    // BUSCAR
    public Pokemon buscarPokemon(int codigo) throws SQLException {
        Pokemon p = null;
        try {
            this.con = new Conexion().obtenerConexion();
            String query = "select * from POKEMON where codigo = ?";
            CallableStatement cs = this.con.prepareCall(query);
            cs.setInt(1, codigo);

            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                p = new Pokemon();
                p.setCodigo(rs.getInt("CODIGO"));
                p.setNombre(rs.getString("NOMBRE"));
                p.setTipo(rs.getString("TIPO"));
                p.setNivel(rs.getInt("NIVEL"));
                p.setExperiencia(rs.getInt("EXPERIENCIA"));
                p.setFk_entrenador(rs.getString("FK_ENTRENADOR"));
            }

        } catch (Exception e) {
            System.out.println("Error al buscar " + e.getMessage());
        } finally {
            this.con.close();
        }
        return p;
    }
}

