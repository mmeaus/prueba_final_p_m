package MODELO;

public class Pokemon {
    private int codigo;
    private String nombre;
    private String tipo;
    private int nivel;
    private int experiencia;
    private String fk_entrenador;

    public Pokemon() {
    }

    public Pokemon(int codigo, String nombre, String tipo, int nivel, int experiencia, String fk_entrenador) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.tipo = tipo;
        this.nivel = nivel;
        this.experiencia = experiencia;
        this.fk_entrenador = fk_entrenador;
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

    public String getFk_entrenador() {
        return fk_entrenador;
    }

    public void setFk_entrenador(String fk_entrenador) {
        this.fk_entrenador = fk_entrenador;
    }

    @Override
    public String toString() {
        return nombre+"("+tipo+")";
    }

    
}
