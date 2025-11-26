package org.OptimizadorLogistics;

public class Ruta {
    private String origen;
    private String destino;
    private int costo;

    public Ruta(String origen, String destino, int costo) {
        this.origen = origen;
        this.destino = destino;
        this.costo = costo;
    }

    public String getOrigen() { return origen; }
    public String getDestino() { return destino; }
    public int getCosto() { return costo; }

    @Override
    public String toString() {
        return origen + " -> " + destino + " (" + costo + ")";
    }
}