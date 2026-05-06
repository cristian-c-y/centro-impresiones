package co.edu.uniquindio.poo.model;

public class ImpresoraLaser implements Impresora {

    private boolean conectada;

    public ImpresoraLaser() {
        this.conectada = true;
    }

    @Override
    public void imprimir(Documento documento) {
        System.out.println("Imprimiendo documento con impresora laser: " + documento.getNombre());
    }
    @Override
    public boolean estaDisponible() {
        return conectada;
    }
}
