import javax.swing.*;

public class Logica {

    public double[][] crearMatrizA(JTextField[][] matrizA,int filas,int col){

        double[][] matA = new double[filas][col];

        for (int i = 0; i < filas; i++) {

            for (int j = 0; j < col; j++) {

                if (!matrizA[i][j].getText().isEmpty()){

                    matA[i][j] = Double.parseDouble(matrizA[i][j].getText());

                }
                else{

                    matA[i][j] = 0;

                }
            }

        }

        return matA;

    }

    public double[][] crearMatrizB(JTextField[][] matrizB,int filas,int col){

        double[][] matB = new double[filas][col];

        for (int i = 0; i < filas; i++) {

            for (int j = 0; j < col; j++) {

                if (!matrizB[i][j].getText().isEmpty()){

                    matB[i][j] = Double.parseDouble(matrizB[i][j].getText());

                }
                else{

                    matB[i][j] = 0;

                }

            }

        }

        return matB;

    }

    public double[][] sumarMatricez(JTextField[][] matzA,JTextField[][] matzB,int filas,int col){

        double[][] matRes = new double[filas][col];
        double[][] matA = crearMatrizA(matzA,filas,col);
        double[][] matB = crearMatrizB(matzB,filas,col);

        for (int i = 0; i < filas; i++) {

            for (int j = 0; j < col; j++) {

                matRes[i][j] = matA[i][j] + matB[i][j];
                System.out.print(matRes[i][j]+"  ");

            }

            System.out.println();

        }

        return matRes;

    }

}
