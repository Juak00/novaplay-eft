package cl.novaplay.novaplay.controller;

import cl.novaplay.novaplay.dao.PersistenciaException;
import cl.novaplay.novaplay.model.Producto;
import cl.novaplay.novaplay.repository.ProductoRepository;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {

    @FXML
    private ComboBox<String> cbTipo;
    @FXML
    private ComboBox<String> cbPlataforma;
    @FXML
    private ComboBox<String> cbEdicion;
    @FXML
    private ComboBox<String> cbConexion;
    @FXML
    private TextField txtCodigo;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtMarca;
    @FXML
    private TextField txtPrecio;
    @FXML
    private TextField txtAlmacenamiento;
    @FXML
    private TextField txtGarantiaConsola;
    @FXML
    private TextField txtGarantiaAccesorio;
    @FXML
    private TableColumn<Producto, String> colCodigo;
    @FXML
    private TableColumn<Producto, String> colTipo;
    @FXML
    private TableColumn<Producto, String> colNombre;
    @FXML
    private TableColumn<Producto, String> colMarca;
    @FXML
    private TableColumn<Producto, String> colEstado;
    @FXML
    private Button btnRegistrar;
    @FXML
    private Button btnLimpiar;
    @FXML
    private TableView<Producto> tabla;
    @FXML
    private TableColumn<Producto, Integer> colPrecio;
    @FXML
    private Label lblMensaje;

    private final ProductoRepository productoRepository = new ProductoRepository();

    private final ObservableList<Producto> datos = FXCollections.observableArrayList();


    @FXML
    private void initialize() {
        cbTipo.getItems().addAll("Videojuego", "Consola", "Accesorio");
        cbPlataforma.getItems().addAll("PC", "PlayStation", "Xbox", "Switch");
        cbEdicion.getItems().addAll("Estándar", "Deluxe", "Coleccionista");
        cbConexion.getItems().addAll("Inalámbrico", "Con cable");

        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getClass().getSimpleName()));
        colPrecio.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().calcularPrecioFinal()));
        tabla.setItems(datos);
        cargarTabla();
    }

    @FXML
    private void onRegistrar() {
    }

    @FXML
    private void onLimpiar() {
    }

    @FXML
    private void onCambiarEstado() {
    }

    @FXML
    private void onEliminar() {
    }


    private void cargarTabla() {
        try {
            datos.setAll(productoRepository.listar());
        } catch (PersistenciaException e) {
            lblMensaje.setText(e.getMessage());
        }
    }
}


