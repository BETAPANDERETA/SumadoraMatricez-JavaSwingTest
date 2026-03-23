package GUI;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class PanelCaptura extends JPanel {

    int ancho;
    int alto;
    int posX;
    int posY;

    JButton botonCap = new JButton();
    JButton botonSum = new JButton();
    JButton botonClear = new JButton();
    JTextField tamM = new JTextField();
    JTextField tamN = new JTextField();

    JLabel simbolX = new JLabel();
    JLabel textDes = new JLabel();
    FuenteCustom custFuente = new FuenteCustom(16f);

    PanelCaptura(){

    }

    PanelCaptura(int ancho, int alto, int posX,int posY){

        this.ancho = ancho;
        this.alto = alto;
        this.posX = posX;
        this.posY = posY;

        // PROPIEDADES DEL PANEL

        this.setLayout(new FlowLayout());
        this.setBackground(new Color(157,34,53));
        this.setBounds(posX,posY,ancho,alto);
        this.setBorder(new LineBorder(new Color(153,71,88), 4));

        // PROPIEDADES DE LOS COMPONENTES

        // --   BOTONES

        // ---- CAPTURAR

        botonCap.setText("CREAR");
        botonCap.setFont(custFuente.getFuente().deriveFont(Font.BOLD));
        botonCap.setPreferredSize(new Dimension(100,25));
        botonCap.setBorder(new LineBorder(new Color(153,71,88), 2));
        botonCap.setBackground(new Color(171,35,40));
        botonCap.setForeground(new Color(244,240,236));

        // ---- SUMAR

        botonSum.setText("SUMAR");
        botonSum.setFont(custFuente.getFuente().deriveFont(Font.BOLD));
        botonSum.setPreferredSize(new Dimension(100,25));
        botonSum.setBorder(new LineBorder(new Color(153,71,88), 2));
        botonSum.setBackground(new Color(171,35,40));
        botonSum.setForeground(new Color(244,240,236));

        
        // ---- LIMPIAR

        botonClear.setText("LIMPIAR");
        botonClear.setFont(custFuente.getFuente());
        botonClear.setPreferredSize(new Dimension(100,25));
        botonClear.setBorder(new LineBorder(new Color(153,71,88), 2));
        botonClear.setBackground(new Color(171,35,40));
        botonClear.setForeground(new Color(244,240,236));

        // -- TEXTFIELD

        // ---- M

        //tamM.setText(" M ");
        tamM.setPreferredSize(new Dimension(50,25));
        tamM.setFont(custFuente.getFuente());
        tamM.setBackground(new Color(171,35,40));
        tamM.setForeground(new Color(244,240,236));
        tamM.setBorder(new LineBorder(new Color(153,71,88), 2));
        tamM.setHorizontalAlignment(JTextField.CENTER);

        // ---- N
        //tamN.setText(" N ");
        tamN.setPreferredSize(new Dimension(50,25));
        tamN.setFont(custFuente.getFuente());
        tamN.setBackground(new Color(171,35,40));
        tamN.setForeground(new Color(244,240,236));
        tamN.setBorder(new LineBorder(new Color(153,71,88), 2));
        tamN.setHorizontalAlignment(JTextField.CENTER);

        // -- LABELS

        // ---- LABEL A

        textDes.setText("M X N");
        textDes.setFont(custFuente.getFuente());
        textDes.setForeground(new Color(244,240,236));

        // ---- LABEL B

        simbolX.setText(" X ");
        simbolX.setForeground(new Color(244,240,236));
        simbolX.setFont(custFuente.getFuente().deriveFont(Font.BOLD));


        // AÑADIENDO COMPONENTES
        this.add(textDes);
        this.add(tamM);
        this.add(simbolX);
        this.add(tamN);
        this.add(botonCap);
        this.add(botonSum);
        this.add(botonClear);

    }

    public JButton getBotonCap(){

        return  botonCap;
    }

    public  JButton getBotonSum(){

        return  botonSum;

    }

    public JButton getBotonClear(){

        return  botonClear;

    }

    public JTextField getTamaM(){

        return tamM;

    }

    public JTextField getTamaN(){

        return tamN;

    }

}
