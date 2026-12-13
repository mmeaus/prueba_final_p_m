/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package VISTA;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

/**
 *
 * @author pablito
 */
public class PanelConFondo extends JPanel{
    private Image imagen;

    
    public PanelConFondo(String ruta) {
        imagen = new ImageIcon(getClass().getResource(ruta)).getImage();
    }
    
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        
        g.drawImage(imagen, 0, 0,getWidth(),getHeight(), this);
    }
    
}
