package co.edu.uniquindio.poo.model;

public class Impresora3D implements Impresora{

    private boolean conectada;

    public Impresora3D() {
        this.conectada = true;
    }

    @Override
    public void imprimir(Documento documento) {
        System.out.println("Imprimiendo documento con impresora 3D: " + documento.getNombre());
    }

    @Override
    public boolean estaDisponible() {
        return conectada;
    }
}
