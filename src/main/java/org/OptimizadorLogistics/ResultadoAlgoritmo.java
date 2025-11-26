package org.OptimizadorLogistics;

public class ResultadoAlgoritmo {
    private final String algoritmo;
    private final String tiempoEjecucion;
    private final String centrosProcesados;
    private final String rutasAnalizadas;
    private final String estado;

    public ResultadoAlgoritmo(String algoritmo, String tiempoEjecucion,
                              String centrosProcesados, String rutasAnalizadas, String estado) {
        this.algoritmo = algoritmo;
        this.tiempoEjecucion = tiempoEjecucion;
        this.centrosProcesados = centrosProcesados;
        this.rutasAnalizadas = rutasAnalizadas;
        this.estado = estado;
    }

    // Getters para PropertyValueFactory
    public String getAlgoritmo() { return algoritmo; }
    public String getTiempoEjecucion() { return tiempoEjecucion; }
    public String getCentrosProcesados() { return centrosProcesados; }
    public String getRutasAnalizadas() { return rutasAnalizadas; }
    public String getEstado() { return estado; }
}