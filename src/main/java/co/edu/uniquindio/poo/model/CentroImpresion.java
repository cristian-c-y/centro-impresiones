package co.edu.uniquindio.poo.model;
import java.util.LinkedList;
import java.util.Queue;

public class CentroImpresion extends Area{

    private Queue<Documento> colaDocumentos;
    private Impresora impresora;

    public CentroImpresion(String nombre) {
        super(nombre);
        this.colaDocumentos = new LinkedList<>();
    }

    public void recibirDocumento(Documento documento) {
        colaDocumentos.add(documento);
    }

    public void imprimirDocumento(){
        if (impresora == null || !impresora.estaDisponible()) {
            System.out.println("No hay impresora conectada");
            return;
        }
        if (colaDocumentos.isEmpty()) {
            System.out.println("No hay documentos en la cola.");
            return;
        }
        Documento documento = colaDocumentos.poll();
        impresora.imprimir(documento);
    }

    public void conectarImpresora(Impresora impresora) {
        this.impresora = impresora;
        System.out.println("Impresora conectada al centro de impresión.");
    }

    public void desconectarImpresora() {
        this.impresora = null;
        System.out.println("Impresora desconectada del centro de impresión.");
    }

    public void verEstadoImpresora(){
        if (impresora == null){
            System.out.println("No hay impresora conectada");
        } else {
            System.out.println("La impresora está conectada y lista para imprimir.");
        }
    }



}
