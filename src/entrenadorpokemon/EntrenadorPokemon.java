/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package entrenadorpokemon;
import CONTROLADOR.DaoEntrenador;
import MODELO.Entrenador;
/**
 *
 * @author pablito
 */
public class EntrenadorPokemon {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
            Entrenador e = new Entrenador("12398768-9", "Ela", "Bosak", "Polana", 29, 'F');
            if(new DaoEntrenador().agregarEntrenador(e)){
                System.out.println("Entrenador Registrado");
            } else {
                System.out.println("Entrenador NO Registrado");
            }
        } catch (Exception e) {
        }
    }
    
}
