package org.OptimizadorLogistics;

public class CentroDistribucion {
    private String id;
    private String nombre;
    private String ubicacion;

    public CentroDistribucion(String id, String nombre, String ubicacion) {
        this.id = id;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getUbicacion() { return ubicacion; }

    @Override
    public String toString() {
        return id + " - " + nombre;
    }
}