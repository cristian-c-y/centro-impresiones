package co.edu.uniquindio.poo.model;

import java.util.Date;

public class Documento {
    private String nombre;
    private String contenido;
    private Date fecha;

    public Documento(String nombre, String contenido, Date fecha) {
        this.nombre = nombre;
        this.contenido = contenido;
        this.fecha = fecha;
    }

    public String getNombre() {
        return nombre;
    }

    public String getContenido() {
        return contenido;
    }

    public Date getFecha() {
        return fecha;
    }
}
