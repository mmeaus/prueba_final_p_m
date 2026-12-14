package MODELO;

public class Pokemon {
    private int codigo;
    private String nombre;
    private String tipo;
    private int nivel;
    private int experiencia;

    public Pokemon() {
    }

    public Pokemon(int codigo, String nombre, String tipo, int nivel, int experiencia) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.tipo = tipo;
        this.nivel = nivel;
        this.experiencia = experiencia;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }

    @Override
    public String toString() {
        return "Pokemon{" + "codigo=" + codigo + ", nombre=" + nombre + ", tipo=" + tipo + ", nivel=" + nivel + ", experiencia=" + experiencia + '}';
    }
    
    
}
