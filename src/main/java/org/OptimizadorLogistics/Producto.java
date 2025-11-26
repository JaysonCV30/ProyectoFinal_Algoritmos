package org.OptimizadorLogistics;

public class Producto implements Comparable<Producto> {
    private String id;
    private String nombre;
    private int stock;
    private String ubicacion;

    public Producto(String id, String nombre, int stock, String ubicacion) {
        this.id = id;
        this.nombre = nombre;
        this.stock = stock;
        this.ubicacion = ubicacion;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public int getStock() { return stock; }
    public String getUbicacion() { return ubicacion; }

    @Override
    public int compareTo(Producto otro) {
        return Integer.compare(Integer.parseInt(this.id), Integer.parseInt(otro.id));
    }

    @Override
    public String toString() {
        return id + " - " + nombre + " (Stock: " + stock + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Producto producto = (Producto) obj;
        return id.equals(producto.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}