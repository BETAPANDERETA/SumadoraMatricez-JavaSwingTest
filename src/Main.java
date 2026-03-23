import GUI.VentanaApp;

public class Main {

    public void main(String[] args){

        VentanaApp vista = new VentanaApp();
        Logica logic = new Logica();
        new Controlador(vista,logic);

    }

}
