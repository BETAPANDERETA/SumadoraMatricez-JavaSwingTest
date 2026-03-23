package GUI;

import javax.swing.*;
import java.awt.*;

public class MatrizResultado extends JPanel {

    int filas;
    int col;

    double[][] matxRes;
    JLabel[][] matRes ;
    FuenteCustom custFuente = new FuenteCustom(26f);

    MatrizResultado(int filas, int col) {

        this.filas = filas;
        this.col = col;
        matRes = new JLabel[filas][col];

        // PROPIEDADES DEL PANEL MATRIZ

        this.setLayout(new GridLayout(filas, col));
        this.setBackground(new Color(0 ,0,0,0));
        this.setOpaque(false);

        // COMPONENTES DEL PANEL

        for (int i = 0; i < filas; i++) {

            for (int j = 0; j < col; j++) {

                matRes[i][j] = new JLabel();

                matRes[i][j].setText("0");
                matRes[i][j].setForeground(new Color(229,228,226));
                matRes[i][j].setBackground(new Color(0 ,0,0,0));
                matRes[i][j].setOpaque(false);
                matRes[i][j].setHorizontalAlignment(JLabel.CENTER);
                matRes[i][j].setFont(custFuente.getFuente());

                this.add(matRes[i][j]);

            }

        }

    }

    public void setMatxRes(double[][] matRes){

        this.matxRes = matRes;

        for (int i = 0; i < filas; i++) {

            for (int j = 0; j < col; j++) {

                this.matRes[i][j].setText(Double.toString(matRes[i][j]));

            }
        }

        this.revalidate();
        this.repaint();

    }


}
