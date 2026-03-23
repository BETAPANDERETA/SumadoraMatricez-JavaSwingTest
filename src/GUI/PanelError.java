package GUI;

import javax.swing.*;
import java.awt.*;

public class PanelError extends JPanel {

    int ancho;
    int alto;
    int posX;
    int posY;
    String mensaje;

    JLabel msjLabel = new JLabel();
    FuenteCustom custFuente = new FuenteCustom(16f);

    PanelError(int ancho, int alto, int posX, int posY, String msg){

        this.posX = posX;
        this.posY = posY;
        this.ancho = ancho;
        this.alto = alto;
        this.mensaje = msg;

        // PROPIEDADES DEL PANEL

        this.setLayout(null);
        this.setBounds(posX,posY,ancho,alto);
        this.setBackground(new Color(0 ,0,0,0));
        this.setOpaque(false);

        // PROPIEDADES COMPONENTES DEL PANEL

        msjLabel.setText(msg);
        msjLabel.setBounds(ancho/2,alto/2,100,100);
        msjLabel.setFont(custFuente.getFuente().deriveFont(Font.BOLD));
        msjLabel.setForeground(new Color(139,0,0));

        // COMPONENTES DEL PANEL

        this.add(msjLabel);

    }

}
