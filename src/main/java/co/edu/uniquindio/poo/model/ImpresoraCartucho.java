package co.edu.uniquindio.poo.model;

public class ImpresoraCartucho implements Impresora {

    private boolean conectada;

    public ImpresoraCartucho() {
        this.conectada = true;
    }

    @Override
    public void imprimir(Documento documento) {
        System.out.println("Imprimiendo documento con impresora de cartucho." + documento.getNombre());
    }

    @Override
    public boolean estaDisponible() {
        return conectada;
    }
}

