package GUI;

import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.io.File;
import java.io.IOException;

public class FuenteCustom {

    private Font fuente;
    private float tam;

    public FuenteCustom(float tam) {

        this.tam = tam;
        cargarFuente();

    }

    private void cargarFuente() {

        try {

            fuente = Font.createFont(Font.TRUETYPE_FONT,new File("fonts/MinecraftRegular-Bmg3.otf"));

            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(fuente);

            fuente = fuente.deriveFont(Font.PLAIN, tam);

        } catch (IOException | java.awt.FontFormatException e) {

            e.printStackTrace();
            fuente = new Font("Arial", Font.PLAIN, 20);

        }
    }

    public Font getFuente() {

        return fuente;

    }
}
