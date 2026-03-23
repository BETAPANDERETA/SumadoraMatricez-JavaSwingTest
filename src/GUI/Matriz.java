package GUI;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class Matriz extends JPanel {

    int filas;
    int col;

    JTextField[][] matriz;
    FuenteCustom custFuente = new FuenteCustom(18f);

    public Matriz(int filas, int col) {

        this.filas = filas;
        this.col = col;

        matriz = new JTextField[filas][col];

        // PROPIEDADES DEL PANEL

        this.setLayout(new GridLayout(filas, col));
        this.setBackground(new Color(0, 0, 0, 0));
        this.setOpaque(false);

        // PROPIEDADES DEL TEXTFIELD


        // COMPONENTES DEL PANEL

        for (int i = 0; i < filas; i++) {

            for (int j = 0; j < col; j++) {

                matriz[i][j] = new JTextField();

                matriz[i][j].setBorder(new LineBorder(new Color(190,190,190), 2));
                matriz[i][j].setBackground(new Color(0, 0, 0, 0));
                matriz[i][j].setOpaque(false);
                matriz[i][j].setHorizontalAlignment(JTextField.CENTER);
                matriz[i][j].setFont(custFuente.getFuente());

                this.add(matriz[i][j]);

            }

        }

    }

    public JTextField[][] getMatriz(){

        return  matriz;

    }

}
