package org.OptimizadorLogistics;

import java.util.*;

public class GrafoLogistica {
    private Map<String, List<Ruta>> listaAdyacencia;
    private List<String> centros;
    private List<Ruta> rutas;

    public GrafoLogistica() {
        this.listaAdyacencia = new HashMap<>();
        this.centros = new ArrayList<>();
        this.rutas = new ArrayList<>();
    }

    public void agregarRuta(Ruta ruta) {
        rutas.add(ruta);

        if (!listaAdyacencia.containsKey(ruta.getOrigen())) {
            listaAdyacencia.put(ruta.getOrigen(), new ArrayList<>());
            centros.add(ruta.getOrigen());
        }
        if (!listaAdyacencia.containsKey(ruta.getDestino())) {
            listaAdyacencia.put(ruta.getDestino(), new ArrayList<>());
            centros.add(ruta.getDestino());
        }

        listaAdyacencia.get(ruta.getOrigen()).add(ruta);
    }

    public Map<String, Double> dijkstraIterativo(String origen) {
        Map<String, Double> distancias = new HashMap<>();
        PriorityQueue<NodoDistancia> pq = new PriorityQueue<>(Comparator.comparingDouble(n -> n.distancia));

        for (String centro : centros) {
            distancias.put(centro, Double.POSITIVE_INFINITY);
        }
        distancias.put(origen, 0.0);
        pq.offer(new NodoDistancia(origen, 0.0));

        while (!pq.isEmpty()) {
            NodoDistancia actual = pq.poll();
            String u = actual.nombre;

            if (listaAdyacencia.containsKey(u)) {
                for (Ruta ruta : listaAdyacencia.get(u)) {
                    String v = ruta.getDestino();
                    double nuevaDistancia = distancias.get(u) + ruta.getCosto();

                    if (nuevaDistancia < distancias.get(v)) {
                        distancias.put(v, nuevaDistancia);
                        pq.offer(new NodoDistancia(v, nuevaDistancia));
                    }
                }
            }
        }

        return distancias;
    }

    public Map<String, Double> dijkstraRecursivo(String origen) {
        Map<String, Double> distancias = new HashMap<>();
        Set<String> visitados = new HashSet<>();

        for (String centro : centros) {
            distancias.put(centro, Double.POSITIVE_INFINITY);
        }
        distancias.put(origen, 0.0);

        dijkstraRecursivo(origen, distancias, visitados);
        return distancias;
    }

    private void dijkstraRecursivo(String actual, Map<String, Double> distancias, Set<String> visitados) {
        visitados.add(actual);

        if (listaAdyacencia.containsKey(actual)) {
            for (Ruta ruta : listaAdyacencia.get(actual)) {
                String vecino = ruta.getDestino();
                double nuevaDistancia = distancias.get(actual) + ruta.getCosto();

                if (nuevaDistancia < distancias.get(vecino)) {
                    distancias.put(vecino, nuevaDistancia);
                }
            }

            String siguiente = null;
            double minDistancia = Double.POSITIVE_INFINITY;

            for (String centro : centros) {
                if (!visitados.contains(centro) && distancias.get(centro) < minDistancia) {
                    minDistancia = distancias.get(centro);
                    siguiente = centro;
                }
            }

            if (siguiente != null) {
                dijkstraRecursivo(siguiente, distancias, visitados);
            }
        }
    }

    public double[][] floydWarshall() {
        int n = centros.size();
        double[][] distancias = new double[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(distancias[i], Double.POSITIVE_INFINITY);
            distancias[i][i] = 0;
        }

        Map<String, Integer> indiceCentro = new HashMap<>();
        for (int i = 0; i < n; i++) {
            indiceCentro.put(centros.get(i), i);
        }

        for (Ruta ruta : rutas) {
            int i = indiceCentro.get(ruta.getOrigen());
            int j = indiceCentro.get(ruta.getDestino());
            distancias[i][j] = ruta.getCosto();
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (distancias[i][k] != Double.POSITIVE_INFINITY &&
                            distancias[k][j] != Double.POSITIVE_INFINITY) {
                        distancias[i][j] = Math.min(distancias[i][j],
                                distancias[i][k] + distancias[k][j]);
                    }
                }
            }
        }

        return distancias;
    }

    public List<Ruta> prim() {
        List<Ruta> mst = new ArrayList<>();
        Set<String> visitados = new HashSet<>();
        PriorityQueue<Ruta> pq = new PriorityQueue<>(Comparator.comparingDouble(Ruta::getCosto));

        if (centros.isEmpty()) return mst;

        String inicio = centros.get(0);
        visitados.add(inicio);

        if (listaAdyacencia.containsKey(inicio)) {
            pq.addAll(listaAdyacencia.get(inicio));
        }

        while (!pq.isEmpty() && visitados.size() < centros.size()) {
            Ruta ruta = pq.poll();
            String siguiente = ruta.getDestino();

            if (!visitados.contains(siguiente)) {
                visitados.add(siguiente);
                mst.add(ruta);

                if (listaAdyacencia.containsKey(siguiente)) {
                    for (Ruta r : listaAdyacencia.get(siguiente)) {
                        if (!visitados.contains(r.getDestino())) {
                            pq.offer(r);
                        }
                    }
                }
            }
        }

        return mst;
    }

    public List<String> obtenerCentros() { return centros; }
    public List<Ruta> obtenerRutas() { return rutas; }

    private static class NodoDistancia {
        String nombre;
        double distancia;

        NodoDistancia(String nombre, double distancia) {
            this.nombre = nombre;
            this.distancia = distancia;
        }
    }
}