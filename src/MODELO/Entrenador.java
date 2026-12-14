package MODELO;

public class Entrenador {
    private String rut;
    private String nombre;
    private String apellido;
    private String region;
    private int edad;
    private char genero;

    public Entrenador() {
    }

    public Entrenador(String rut, String nombre, String apellido, String region, int edad, char genero) {
        this.rut = rut;
        this.nombre = nombre;
        this.apellido = apellido;
        this.region = region;
        this.edad = edad;
        this.genero = genero;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public char getGenero() {
        return genero;
    }

    public void setGenero(char genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Entrenador{" + "rut=" + rut + ", nombre=" + nombre + ", apellido=" + apellido + ", region=" + region + ", edad=" + edad + ", genero=" + genero + '}';
    }
    
    
}
