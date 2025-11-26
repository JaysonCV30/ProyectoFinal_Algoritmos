package org.OptimizadorLogistics;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CSVManager {

    public GrafoLogistica cargarGrafoDesdeCSV(String rutaArchivo) throws Exception {
        GrafoLogistica grafo = new GrafoLogistica();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            boolean primeraLinea = true;

            while ((linea = br.readLine()) != null) {
                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }

                String[] campos = linea.split(",");
                if (campos.length >= 3) {
                    String origen = campos[0].trim();
                    String destino = campos[1].trim();
                    double costo = Double.parseDouble(campos[2].trim());
                    String tipoRuta = campos[3].trim();

                    grafo.agregarRuta(new Ruta(origen, destino, costo, tipoRuta));
                }
            }
        }

        return grafo;
    }

    public List<Producto> cargarInventarioDesdeCSV(String rutaArchivo) throws Exception {
        List<Producto> productos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            boolean primeraLinea = true;

            while ((linea = br.readLine()) != null) {
                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }

                String[] campos = linea.split(",");
                if (campos.length >= 4) {
                    String id = campos[0].trim();
                    String nombre = campos[1].trim();
                    int stock = Integer.parseInt(campos[2].trim());
                    String ubicacion = campos[3].trim();

                    productos.add(new Producto(id, nombre, stock, ubicacion));
                }
            }
        }

        return productos;
    }
}