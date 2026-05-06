package co.edu.uniquindio.poo.model;
import java.util.ArrayList;
import java.util.List;

public class Empresa {
    private String nombre;

    private List<Area> areas;

    public Empresa(String nombre) {
        this.nombre = nombre;
        this.areas = new ArrayList<>();
    }

    public void agregarArea(Area area) {
        areas.add(area);
    }

    public void eliminarArea(Area area) {
        areas.remove(area);
    }

    public List<Area> getAreas() {
        return areas;
    }
}
