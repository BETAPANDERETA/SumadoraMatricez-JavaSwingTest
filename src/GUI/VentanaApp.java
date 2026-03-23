package GUI;

import javax.swing.*;
import java.awt.*;

public class VentanaApp extends JFrame {

    int alto = 512;
    int ancho = 1024;
    int filas = 2;
    int col = 2;

    PanelCaptura panTamM = new PanelCaptura(ancho,alto/10,0,0);

    // MATRICEZ ALOJADAS EN EL PANEL DE MATRICES

    Matriz matA = new Matriz(this.filas ,this.col);
    Matriz matB = new Matriz(this.filas,col);
    MatrizResultado matR = new MatrizResultado(this.filas,this.col);

    // PANEL DE MATRICEZ

    PanContMatriz matrizA = new PanContMatriz(ancho/3,422,0,(alto/10),matA);
    PanContMatriz matrizB = new PanContMatriz(ancho/3,422,ancho/3,(alto/10),matB);
    PanContMatriz matrizR = new PanContMatriz(ancho/3,422,ancho -(ancho/3),(alto/10),matR);

    // PANEL DE ERRORES

    PanelError errorMsjMA;
    PanelError errorMsjMB;
    PanelError errorMsjMR;

    public VentanaApp(){

        // PROPIEDADES DE LA VENTANA

        this.setLayout(null);
        this.setTitle("SUMADORA DE MATRICES");
        this.getContentPane().setBackground(new Color(168,169,173));
        this.setSize(ancho,alto);
        this.setVisible(true);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //COMPONENTES DE LA VENTANA

        this.add(panTamM);
        this.add(matrizA);
        this.add(matrizB);
        this.add(matrizR);

    }

    public void actualizarMatrices(int filas, int col) {

        matA = new Matriz(filas, col);
        matB = new Matriz(filas, col);
        matR = new MatrizResultado(filas, col);

        limpiarPaneles();

        matrizA = new PanContMatriz(ancho / 3, 422, 0, (alto / 10), matA);
        matrizB = new PanContMatriz(ancho / 3, 422, ancho / 3, (alto / 10), matB);
        matrizR = new PanContMatriz(ancho / 3, 422, ancho - (ancho / 3), (alto / 10), matR);

        this.add(matrizA);
        this.add(matrizB);
        this.add(matrizR);

        this.revalidate();
        this.repaint();

    }

    public void mostrarErrorMsj() {

        limpiarPaneles();

        errorMsjMA = new PanelError(ancho / 3, 422, 0, (alto / 10), "¡ ERROR !");
        errorMsjMB = new PanelError(ancho / 3, 422, ancho / 3, (alto / 10), "¡ ERROR !");
        errorMsjMR = new PanelError(ancho / 3, 422, ancho - (ancho / 3), (alto / 10), " ¡ ERROR !");

        this.add(errorMsjMA);
        this.add(errorMsjMB);
        this.add(errorMsjMR);

        this.revalidate();
        this.repaint();

    }

    public void limpiarPaneles(){

        // REMUEVE PANEL DE ERROR

        if (errorMsjMA != null) this.remove(errorMsjMA);
        if (errorMsjMB != null) this.remove(errorMsjMB);
        if (errorMsjMR != null) this.remove(errorMsjMR);

        // REMUEVE PANEL DE MATRICES

        if (matrizA != null) this.remove(matrizA);
        if (matrizB != null) this.remove(matrizB);
        if (matrizR != null) this.remove(matrizR);

        this.revalidate();
        this.repaint();

    }

    public JButton getBtnLimp(){

        return panTamM.getBotonClear();

    }

    public JButton getBtnCap(){

        return  panTamM.getBotonCap();

    }

    public JButton getBtnSuma(){

        return panTamM.getBotonSum();

    }

    public JTextField getM(){

        return panTamM.getTamaM();

    }

    public JTextField getN(){

        return panTamM.getTamaN();

    }

    public Matriz getMatrizA(){

        return matA;
    }

    public Matriz getMatrizB(){

        return matB;

    }

    public MatrizResultado getMatR(){

        return matR;

    }

}
