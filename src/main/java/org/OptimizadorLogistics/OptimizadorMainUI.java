package org.OptimizadorLogistics;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.FileChooser;
import java.io.File;
import java.util.*;

public class OptimizadorMainUI extends Application {

    private TextField archivoGrafoField;
    private TextField archivoInventarioField;
    private Button cargarGrafoBtn;
    private Button cargarInventarioBtn;
    private Button dijkstraIterativoBtn;
    private Button dijkstraRecursivoBtn;
    private Button floydWarshallBtn;
    private Button primBtn;
    private Button insertarProductoBtn;
    private Button buscarProductoBtn;
    private Button inordenBtn;
    private Button preordenBtn;
    private Button postordenBtn;
    private TextArea resultadosArea;
    private Label estadoLabel;

    private CSVManager csvManager;
    private GrafoLogistica grafo;
    private ArbolAVL<Producto> inventario;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Optimizador Logístico - Graph Explorer");
        primaryStage.setWidth(1200);
        primaryStage.setHeight(700);

        csvManager = new CSVManager();
        inventario = new ArbolAVL<>();

        crearControles();
        BorderPane root = crearInterfaz();

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();

        actualizarEstado("Sistema listo. Cargue los archivos CSV.");
    }

    private void crearControles() {
        archivoGrafoField = new TextField();
        archivoGrafoField.setPromptText("Ruta del archivo CSV del grafo");
        archivoGrafoField.setPrefWidth(300);

        archivoInventarioField = new TextField();
        archivoInventarioField.setPromptText("Ruta del archivo CSV de inventario");
        archivoInventarioField.setPrefWidth(300);

        cargarGrafoBtn = new Button("Cargar Grafo");
        cargarGrafoBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        cargarGrafoBtn.setOnAction(e -> cargarGrafo());

        cargarInventarioBtn = new Button("Cargar Inventario");
        cargarInventarioBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        cargarInventarioBtn.setOnAction(e -> cargarInventario());

        dijkstraIterativoBtn = new Button("Dijkstra Iterativo");
        dijkstraIterativoBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        dijkstraIterativoBtn.setOnAction(e -> ejecutarDijkstraIterativo());
        dijkstraIterativoBtn.setDisable(true);

        dijkstraRecursivoBtn = new Button("Dijkstra Recursivo");
        dijkstraRecursivoBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        dijkstraRecursivoBtn.setOnAction(e -> ejecutarDijkstraRecursivo());
        dijkstraRecursivoBtn.setDisable(true);

        floydWarshallBtn = new Button("Floyd-Warshall");
        floydWarshallBtn.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white;");
        floydWarshallBtn.setOnAction(e -> ejecutarFloydWarshall());
        floydWarshallBtn.setDisable(true);

        primBtn = new Button("Prim - Red Minima");
        primBtn.setStyle("-fx-background-color: #9C27B0; -fx-text-fill: white;");
        primBtn.setOnAction(e -> ejecutarPrim());
        primBtn.setDisable(true);

        insertarProductoBtn = new Button("Insertar Producto");
        insertarProductoBtn.setStyle("-fx-background-color: #607D8B; -fx-text-fill: white;");
        insertarProductoBtn.setOnAction(e -> insertarProducto());
        insertarProductoBtn.setDisable(true);

        buscarProductoBtn = new Button("Buscar Producto");
        buscarProductoBtn.setStyle("-fx-background-color: #607D8B; -fx-text-fill: white;");
        buscarProductoBtn.setOnAction(e -> buscarProducto());
        buscarProductoBtn.setDisable(true);

        inordenBtn = new Button("Recorrido Inorden");
        inordenBtn.setStyle("-fx-background-color: #795548; -fx-text-fill: white;");
        inordenBtn.setOnAction(e -> mostrarInorden());
        inordenBtn.setDisable(true);

        preordenBtn = new Button("Recorrido Preorden");
        preordenBtn.setStyle("-fx-background-color: #795548; -fx-text-fill: white;");
        preordenBtn.setOnAction(e -> mostrarPreorden());
        preordenBtn.setDisable(true);

        postordenBtn = new Button("Recorrido Postorden");
        postordenBtn.setStyle("-fx-background-color: #795548; -fx-text-fill: white;");
        postordenBtn.setOnAction(e -> mostrarPostorden());
        postordenBtn.setDisable(true);

        resultadosArea = new TextArea();
        resultadosArea.setPrefHeight(400);
        resultadosArea.setEditable(false);
        resultadosArea.setStyle("-fx-font-family: 'Courier New'; -fx-font-size: 12px;");

        estadoLabel = new Label("Sistema listo.");
    }

    private BorderPane crearInterfaz() {
        BorderPane root = new BorderPane();

        VBox topPanel = new VBox(10);
        topPanel.setStyle("-fx-background-color: #00723f; -fx-padding: 15;");

        Label titleLabel = new Label("Optimizador Logístico - Graph Explorer");
        titleLabel.setStyle("-fx-text-fill: #82a0ec; -fx-font-size: 20px; -fx-font-weight: bold;");

        HBox filePanel = new HBox(15);

        VBox grafoBox = new VBox(5);
        Label grafoLabel = new Label("Archivo Grafo CSV:");
        grafoLabel.setStyle("-fx-text-fill: white;");
        HBox grafoInput = new HBox(5);
        grafoInput.getChildren().addAll(archivoGrafoField, crearBotonSeleccionar("Grafo"), cargarGrafoBtn);
        grafoBox.getChildren().addAll(grafoLabel, grafoInput);

        VBox inventarioBox = new VBox(5);
        Label inventarioLabel = new Label("Archivo Inventario CSV:");
        inventarioLabel.setStyle("-fx-text-fill: white;");
        HBox inventarioInput = new HBox(5);
        inventarioInput.getChildren().addAll(archivoInventarioField, crearBotonSeleccionar("Inventario"), cargarInventarioBtn);
        inventarioBox.getChildren().addAll(inventarioLabel, inventarioInput);

        filePanel.getChildren().addAll(grafoBox, inventarioBox);
        topPanel.getChildren().addAll(titleLabel, filePanel);
        root.setTop(topPanel);

        VBox centerPanel = new VBox(15);
        centerPanel.setStyle("-fx-padding: 15;");

        VBox algoritmosPanel = new VBox(10);
        Label algoritmosLabel = new Label("ALGORITMOS DE GRAFOS");
        algoritmosLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        HBox algoritmosBox = new HBox(10);
        algoritmosBox.getChildren().addAll(dijkstraIterativoBtn, dijkstraRecursivoBtn, floydWarshallBtn, primBtn);
        algoritmosPanel.getChildren().addAll(algoritmosLabel, algoritmosBox);

        VBox inventarioPanel = new VBox(10);
        Label inventarioTitle = new Label("GESTION DE INVENTARIO AVL");
        inventarioTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        HBox inventarioButtons = new HBox(10);
        inventarioButtons.getChildren().addAll(insertarProductoBtn, buscarProductoBtn, inordenBtn, preordenBtn, postordenBtn);
        inventarioPanel.getChildren().addAll(inventarioTitle, inventarioButtons);

        VBox resultadosPanel = new VBox(5);
        Label resultadosLabel = new Label("RESULTADOS:");
        resultadosLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        resultadosPanel.getChildren().addAll(resultadosLabel, resultadosArea);

        centerPanel.getChildren().addAll(algoritmosPanel, inventarioPanel, resultadosPanel);
        root.setCenter(centerPanel);

        HBox bottomPanel = new HBox();
        bottomPanel.setStyle("-fx-background-color: #ECF0F1; -fx-padding: 10;");
        bottomPanel.getChildren().add(estadoLabel);
        root.setBottom(bottomPanel);

        return root;
    }

    private Button crearBotonSeleccionar(String tipo) {
        Button btn = new Button("Seleccionar");
        btn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Seleccionar archivo CSV de " + tipo);
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));
            File archivo = fileChooser.showOpenDialog(null);
            if (archivo != null) {
                if (tipo.equals("Grafo")) {
                    archivoGrafoField.setText(archivo.getAbsolutePath());
                } else {
                    archivoInventarioField.setText(archivo.getAbsolutePath());
                }
            }
        });
        return btn;
    }

    private void cargarGrafo() {
        try {
            String rutaArchivo = archivoGrafoField.getText();
            if (rutaArchivo.isEmpty()) {
                mostrarError("Seleccione un archivo CSV para el grafo");
                return;
            }

            grafo = csvManager.cargarGrafoDesdeCSV(rutaArchivo);
            actualizarEstado("Grafo cargado: " + grafo.obtenerCentros().size() + " centros, " + grafo.obtenerRutas().size() + " rutas");

            dijkstraIterativoBtn.setDisable(false);
            dijkstraRecursivoBtn.setDisable(false);
            floydWarshallBtn.setDisable(false);
            primBtn.setDisable(false);

            mostrarResultado("GRAFO CARGADO EXITOSAMENTE\n\n" + generarResumenGrafo());

        } catch (Exception e) {
            mostrarError("Error al cargar grafo: " + e.getMessage());
        }
    }

    private void cargarInventario() {
        try {
            String rutaArchivo = archivoInventarioField.getText();
            if (rutaArchivo.isEmpty()) {
                mostrarError("Seleccione un archivo CSV para el inventario");
                return;
            }

            List<Producto> productos = csvManager.cargarInventarioDesdeCSV(rutaArchivo);
            for (Producto producto : productos) {
                inventario.insertar(producto);
            }

            actualizarEstado("Inventario cargado: " + productos.size() + " productos");

            insertarProductoBtn.setDisable(false);
            buscarProductoBtn.setDisable(false);
            inordenBtn.setDisable(false);
            preordenBtn.setDisable(false);
            postordenBtn.setDisable(false);

            mostrarResultado("INVENTARIO CARGADO EXITOSAMENTE\n\n" + generarResumenInventario());

        } catch (Exception e) {
            mostrarError("Error al cargar inventario: " + e.getMessage());
        }
    }

    private void ejecutarDijkstraIterativo() {
        if (grafo == null) {
            mostrarError("Primero cargue un archivo de grafo");
            return;
        }
        try {
            Map<String, Double> distancias = grafo.dijkstraIterativo("CD-Mexicali");
            mostrarResultado("DIJKSTRA ITERATIVO - RUTAS DE DESPACHO\n\nOrigen: CD-Mexicali\n\n" + generarDistanciasDijkstra(distancias));
        } catch (Exception e) {
            mostrarError("Error en Dijkstra iterativo: " + e.getMessage());
        }
    }

    private void ejecutarDijkstraRecursivo() {
        if (grafo == null) {
            mostrarError("Primero cargue un archivo de grafo");
            return;
        }
        try {
            Map<String, Double> distancias = grafo.dijkstraRecursivo("CD-Mexicali");
            mostrarResultado("DIJKSTRA RECURSIVO - RUTAS DE DESPACHO\n\nOrigen: CD-Mexicali\n\n" + generarDistanciasDijkstra(distancias));
        } catch (Exception e) {
            mostrarError("Error en Dijkstra recursivo: " + e.getMessage());
        }
    }

    private void ejecutarFloydWarshall() {
        if (grafo == null) {
            mostrarError("Primero cargue un archivo de grafo");
            return;
        }
        try {
            double[][] matriz = grafo.floydWarshall();
            mostrarResultado("FLOYD-WARSHALL - CONECTIVIDAD TOTAL\n\n" + generarMatrizFloydWarshall(matriz));
        } catch (Exception e) {
            mostrarError("Error en Floyd-Warshall: " + e.getMessage());
        }
    }

    private void ejecutarPrim() {
        if (grafo == null) {
            mostrarError("Primero cargue un archivo de grafo");
            return;
        }
        try {
            List<Ruta> mst = grafo.prim();
            mostrarResultado("PRIM - RED DE FIBRA OPTICA\n\n" + generarRedMinima(mst));
        } catch (Exception e) {
            mostrarError("Error en Prim: " + e.getMessage());
        }
    }

    private void insertarProducto() {
        mostrarResultado("INSERTAR PRODUCTO - ARBOL AVL\n\nInsercion con balanceo automatico despues de cada operacion");
        if (inventario == null) {
            mostrarError("Primero cargue un archivo de inventario");
            return;
        }

        Dialog<Producto> dialog = new Dialog<>();
        dialog.setTitle("Insertar Producto");
        dialog.setHeaderText("Ingrese los datos del nuevo producto:");

        // Botones OK / Cancelar
        ButtonType okButtonType = new ButtonType("Insertar", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(okButtonType, ButtonType.CANCEL);

        // Campos de entrada
        TextField idField = new TextField();
        idField.setPromptText("ID (número entero)");

        TextField nombreField = new TextField();
        nombreField.setPromptText("Nombre");

        TextField stockField = new TextField();
        stockField.setPromptText("Stock (número entero)");

        TextField ubicacionField = new TextField();
        ubicacionField.setPromptText("Ubicación");

        VBox content = new VBox(10);
        content.getChildren().addAll(
                new Label("ID:"), idField,
                new Label("Nombre:"), nombreField,
                new Label("Stock:"), stockField,
                new Label("Ubicación:"), ubicacionField
        );
        dialog.getDialogPane().setContent(content);

        // Convertir resultado
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == okButtonType) {
                try {
                    String id = idField.getText().trim();
                    String nombre = nombreField.getText().trim();
                    int stock = Integer.parseInt(stockField.getText().trim());
                    String ubicacion = ubicacionField.getText().trim();
                    return new Producto(id, nombre, stock, ubicacion);
                } catch (NumberFormatException e) {
                    mostrarError("ID y Stock deben ser números enteros válidos.");
                    return null;
                }
            }
            return null;
        });

        Optional<Producto> result = dialog.showAndWait();
        result.ifPresent(producto -> {
            inventario.insertar(producto);
            mostrarResultado("PRODUCTO INSERTADO EN AVL\n\n"
                    + "ID: " + producto.getId() + "\n"
                    + "Nombre: " + producto.getNombre() + "\n"
                    + "Stock: " + producto.getStock() + "\n"
                    + "Ubicación: " + producto.getUbicacion() + "\n\n"
                    + "El árbol AVL se balanceó automáticamente.");
        });
    }

    private void buscarProducto() {
        mostrarResultado("BUSCAR PRODUCTO - ARBOL AVL\n\nBusqueda estandar O(log n) en arbol binario balanceado");
        if (inventario == null) {
            mostrarError("Primero cargue un archivo de inventario");
            return;
        }

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Buscar Producto");
        dialog.setHeaderText("Ingrese el ID del producto a buscar:");
        dialog.setContentText("ID: ");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(idStr -> {
            try {
                String id = idStr.trim();
                Producto buscado = inventario.buscar(new Producto(id, "", 0, ""));

                if (buscado != null) {
                    mostrarResultado("PRODUCTO ENCONTRADO\n\n"
                            + "ID: " + buscado.getId() + "\n"
                            + "Nombre: " + buscado.getNombre() + "\n"
                            + "Stock: " + buscado.getStock() + "\n"
                            + "Ubicación: " + buscado.getUbicacion());
                } else {
                    mostrarResultado("El producto con ID " + id + " no existe en el inventario.");
                }
            } catch (NumberFormatException e) {
                mostrarError("El ID debe ser un numero entero valido");
            }
        });
    }

    private void mostrarInorden() {
        if (inventario == null) {
            mostrarError("Primero cargue un archivo de inventario");
            return;
        }
        List<Producto> productos = inventario.inorden();
        mostrarResultado("RECORRIDO INORDEN - ORDEN ASCENDENTE\n\n" + generarListaProductos(productos));
    }

    private void mostrarPreorden() {
        if (inventario == null) {
            mostrarError("Primero cargue un archivo de inventario");
            return;
        }
        List<Producto> productos = inventario.preorden();
        mostrarResultado("RECORRIDO PREORDEN - ESTRUCTURA ARBOL\n\n" + generarListaProductos(productos));
    }

    private void mostrarPostorden() {
        if (inventario == null) {
            mostrarError("Primero cargue un archivo de inventario");
            return;
        }
        List<Producto> productos = inventario.postorden();
        mostrarResultado("RECORRIDO POSTORDEN - LIBERACION MEMORIA\n\n" + generarListaProductos(productos));
    }

    private void mostrarResultado(String texto) {
        resultadosArea.setText(texto);
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void actualizarEstado(String mensaje) {
        estadoLabel.setText(mensaje);
    }

    private String generarResumenGrafo() {
        if (grafo == null) {
            return "Grafo no cargado";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("CENTROS:\n");
        for (String centro : grafo.obtenerCentros()) {
            sb.append("- ").append(centro).append("\n");
        }
        sb.append("\nRUTAS:\n");
        for (Ruta ruta : grafo.obtenerRutas()) {
            sb.append("- ").append(ruta.getOrigen()).append(" -> ").append(ruta.getDestino())
                    .append(" (Costo: ").append(ruta.getCosto())
                    .append(", Tipo: ").append(ruta.getTipoRuta()).append(")\n");
        }
        return sb.toString();
    }

    private String generarResumenInventario() {
        if (inventario == null) {
            return "Inventario no cargado";
        }
        List<Producto> productos = inventario.inorden();
        StringBuilder sb = new StringBuilder();
        sb.append("ID    | Nombre                      | Stock | Ubicacion\n");
        sb.append("------------------------------------------------------\n");
        for (Producto producto : productos) {
            sb.append(String.format("%-6s| %-28s| %-6s| %s\n",
                    producto.getId(), producto.getNombre(), producto.getStock(), producto.getUbicacion()));
        }
        return sb.toString();
    }

    private String generarDistanciasDijkstra(Map<String, Double> distancias) {
        StringBuilder sb = new StringBuilder();
        sb.append("Destino          | Distancia\n");
        sb.append("----------------------------\n");
        for (Map.Entry<String, Double> entry : distancias.entrySet()) {
            if (!entry.getKey().equals("CD-Mexicali")) {
                sb.append(String.format("%-16s | %9.2fd\n", entry.getKey(), entry.getValue()));
            }
        }
        return sb.toString();
    }

    private String generarMatrizFloydWarshall(double[][] matriz) {
        StringBuilder sb = new StringBuilder();
        List<String> centros = grafo.obtenerCentros();
        sb.append(String.format("%-4s", ""));
        for (String centro : centros) {
            sb.append(String.format("%-8s", centro.substring(0, Math.min(6, centro.length()))));
        }
        sb.append("\n");
        for (int i = 0; i < centros.size(); i++) {
            sb.append(String.format("%-4s", centros.get(i).substring(0, Math.min(3, centros.get(i).length()))));
            for (int j = 0; j < centros.size(); j++) {
                sb.append(String.format("%-8s", matriz[i][j] == Double.POSITIVE_INFINITY ? "INF" : matriz[i][j]));
            }
            sb.append("\n");
        }

        sb.append("\nLeyenda:\n");
        sb.append("INF = No hay conexión posible\n");
        sb.append("0.00 = Nodo consigo mismo\n");

        return sb.toString();
    }

    private String generarRedMinima(List<Ruta> mst) {
        StringBuilder sb = new StringBuilder();
        double costoTotal = 0.0;
        for (Ruta ruta : mst) {
            sb.append("- ").append(ruta.getOrigen()).append(" <-> ").append(ruta.getDestino())
                    .append(" (Costo: ").append(ruta.getCosto()).append(", Tipo: ").append(ruta.getTipoRuta()).append(")\n");
            costoTotal += ruta.getCosto();
        }
        sb.append("\nCosto total: ").append(String.format("%.2f", costoTotal)).append("\nConexiones: ").append(mst.size());
        return sb.toString();
    }

    private String generarListaProductos(List<Producto> productos) {
        StringBuilder sb = new StringBuilder();
        for (Producto producto : productos) {
            sb.append("- ").append(producto.getId()).append(" - ").append(producto.getNombre())
                    .append(" (Stock: ").append(producto.getStock()).append(")\n");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
