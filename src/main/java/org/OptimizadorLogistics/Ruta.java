package org.OptimizadorLogistics;

public class Ruta {
    private String origen;
    private String destino;
    private double costo;
    private String tipoRuta;

    public Ruta(String origen, String destino, double costo, String tipoRuta) {
        this.origen = origen;
        this.destino = destino;
        this.costo = costo;
        this.tipoRuta = tipoRuta;
    }

    public String getOrigen() { return origen; }
    public String getDestino() { return destino; }
    public double getCosto() { return costo; }
    public String getTipoRuta(){ return tipoRuta; }

    @Override
    public String toString() {
        return origen + " -> " + destino + " (" + costo + ")";
    }
}