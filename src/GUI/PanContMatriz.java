package GUI;

import javax.swing.*;
import java.awt.*;

public class PanContMatriz extends JPanel {

    int ancho;
    int alto;
    int posX;
    int posY;

    PanContMatriz(int ancho, int alto, int posX, int posY, JPanel matriz){

        this.posX = posX;
        this.posY = posY;
        this.ancho = ancho;
        this.alto = alto;

        //PROPIEDADES DEL PANEL

        this.setLayout(null);
        this.setBounds(posX,posY,ancho,alto);
        this.setBackground(new Color(0 ,0,0,0));
        this.setOpaque(false);
        //this.setBorder(new LineBorder(new Color(244,240,236), 0));

        //PANEL MATRIZ

        matriz.setBounds(25,25,ancho-50,alto-50);

        //COMPONENTES DEL PANEL

        this.add(matriz);

    }

}
