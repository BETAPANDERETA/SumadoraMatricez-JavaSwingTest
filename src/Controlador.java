import GUI.VentanaApp;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Controlador implements ActionListener {

    private final VentanaApp ventana;
    private final Logica logica;

    private int filas;
    private int col;

    public Controlador(VentanaApp ventana, Logica logica) {

        this.ventana = ventana;
        this.logica = logica;

        ventana.getBtnCap().addActionListener(this);
        ventana.getBtnLimp().addActionListener(this);
        ventana.getBtnSuma().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        Object source = e.getSource();

        if (source == ventana.getBtnCap()) {

            capturarDimensiones();

        } else if (source == ventana.getBtnLimp()) {

            limpiar();

        } else if (source == ventana.getBtnSuma()) {

            sumarMatrices();
        }

    }

    private void capturarDimensiones() {

        String textoM = ventana.getM().getText();
        String textoN = ventana.getN().getText();

        if (textoM.isEmpty() || textoN.isEmpty()) {

            System.out.println("LLENA LOS CAMPOS");
            return;

        }

        try {

            filas = Integer.parseInt(textoM);
            col = Integer.parseInt(textoN);

            if (filas >= 2 && filas <= 8 && col >= 2 && col <= 8) {

                ventana.actualizarMatrices(filas, col);
                System.out.println("M: " + filas + " - N: " + col);

            } else {

                ventana.mostrarErrorMsj();
            }

        } catch (NumberFormatException ex) {

            ventana.mostrarErrorMsj();

        }
    }

    private void limpiar() {

        ventana.limpiarPaneles();
        ventana.getM().setText("");
        ventana.getN().setText("");

        filas = 0;
        col = 0;

        System.out.println("LIMPIÉ - M: " + filas + " N: " + col);

    }

    private void sumarMatrices() {

        if (filas == 0 || col == 0) {

            ventana.mostrarErrorMsj();
            return;

        }

        JTextField[][] matrizA = ventana.getMatrizA().getMatriz();
        JTextField[][] matrizB = ventana.getMatrizB().getMatriz();

        double[][] matRes = logica.sumarMatricez(matrizA, matrizB, filas, col);

        ventana.getMatR().setMatxRes(matRes);

    }
}