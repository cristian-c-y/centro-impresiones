package co.edu.uniquindio.poo.app;
import co.edu.uniquindio.poo.model.*;
import java.util.Date;


public class Main {
    public static void main(String[] args) {

        System.out.println("=== INICIO PRUEBA CENTRO DE IMPRESIÓN ===");


        Empresa empresa = new Empresa("Empresa Tech");


        CentroImpresion centro = new CentroImpresion("Centro Principal");
        empresa.agregarArea(centro);


        Documento doc1 = new Documento("Documento 1", "Contenido 1", new Date());
        Documento doc2 = new Documento("Documento 2", "Contenido 2", new Date());
        Documento doc3 = new Documento("Documento 3", "Contenido 3", new Date());


        System.out.println("\nAgregando documentos en orden:");
        centro.recibirDocumento(doc1);
        System.out.println("→ Llega Documento 1");

        centro.recibirDocumento(doc2);
        System.out.println("→ Llega Documento 2");

        centro.recibirDocumento(doc3);
        System.out.println("→ Llega Documento 3");

        centro.conectarImpresora(new ImpresoraLaser());


        System.out.println("\nImprimiendo documentos...");
        centro.imprimirDocumento();
        centro.imprimirDocumento();
        centro.imprimirDocumento();

        System.out.println("\nIntentando imprimir sin documentos:");
        centro.imprimirDocumento();

        System.out.println("\nEstado de la impresora:");
        centro.verEstadoImpresora();

        System.out.println("\nCambiando a impresora 3D...");
        centro.conectarImpresora(new Impresora3D());

        Documento doc4 = new Documento("Documento 4", "Modelo 3D", new Date());
        centro.recibirDocumento(doc4);

        centro.imprimirDocumento();

        System.out.println("\n=== FIN PRUEBA ===");
    }

}