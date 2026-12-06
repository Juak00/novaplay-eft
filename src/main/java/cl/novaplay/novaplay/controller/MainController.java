package cl.novaplay.novaplay.controller;

import cl.novaplay.novaplay.dao.PersistenciaException;
import cl.novaplay.novaplay.model.*;
import cl.novaplay.novaplay.repository.ClienteRepository;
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
    private TextField txtRutCliente;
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
    @FXML
    private TextField txtRutNuevo;
    @FXML
    private TextField txtNombreCliente;
    @FXML
    private TextField txtTelefonoCliente;

    private final ClienteRepository clienteRepository = new ClienteRepository();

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
        try {
            String tipo = cbTipo.getValue();
            if (tipo == null) {
                throw new IllegalArgumentException("Seleccione un tipo de producto");
            }
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();
            String marca = txtMarca.getText().trim();
            int precio = Integer.parseInt(txtPrecio.getText().trim());
            Producto p;
            if (tipo.equals("Videojuego")){
                p = new Videojuego(codigo, nombre, marca, precio, cbPlataforma.getValue(), cbEdicion.getValue());
            } else if (tipo.equals("Consola")){
                p = new Consola(codigo, nombre, marca, precio, Integer.parseInt(txtAlmacenamiento.getText().trim()), Integer.parseInt(txtGarantiaConsola.getText().trim()));
            } else {
                p = new Accesorio(codigo, nombre, marca, precio, cbConexion.getValue(), Integer.parseInt(txtGarantiaAccesorio.getText().trim()));
            }
            p.setRutCliente(txtRutCliente.getText().trim());
            productoRepository.registrar(p);
            cargarTabla();
            onLimpiar();
            lblMensaje.setText("Producto registrado con éxito");

        }catch (NumberFormatException e){
            lblMensaje.setText("Precio, almacenamiento y garantía deben ser números");
        }catch (IllegalArgumentException e){
            lblMensaje.setText(e.getMessage());
        } catch (PersistenciaException e){
            lblMensaje.setText(e.getMessage());
        }
    }

    @FXML
    private void onRegistrarCliente(){
        try {
            Cliente c = new Cliente(txtRutNuevo.getText().trim(), txtNombreCliente.getText().trim(), txtTelefonoCliente.getText().trim());
            clienteRepository.registrar(c);
            txtRutNuevo.setText("");
            txtNombreCliente.setText("");
            txtTelefonoCliente.setText("");
            lblMensaje.setText("Cliente registrado con éxito");
        }catch (IllegalArgumentException e){
            lblMensaje.setText(e.getMessage());
        } catch (PersistenciaException e){
            lblMensaje.setText(e.getMessage());
        }
    }

    @FXML
    private void onLimpiar() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtMarca.setText("");
        txtPrecio.setText("");
        txtRutCliente.setText("");
        txtAlmacenamiento.setText("");
        txtGarantiaConsola.setText("");
        txtGarantiaAccesorio.setText("");
        cbTipo.setValue(null);
        cbPlataforma.setValue(null);
        cbEdicion.setValue(null);
        cbConexion.setValue(null);
        lblMensaje.setText("");
    }

    @FXML
    private void onCambiarEstado() {
        Producto sel = tabla.getSelectionModel().getSelectedItem();
        if(sel == null){
            lblMensaje.setText("Seleccione un producto de la tabla");
            return;
        } try {
            String siguiente;
            if (sel.getEstado().equals("Reservado")) {
                siguiente = "Pagado";
            } else if
            (sel.getEstado().equals("Pagado")) {
                siguiente = "Retirado";
            } else {
                lblMensaje.setText("El producto ya fue retirado");
                return;
            }
            productoRepository.cambiarEstado(sel.getCodigo(), siguiente);
            cargarTabla();
            lblMensaje.setText("Estado actualizado a " + siguiente);
        } catch (PersistenciaException e){
            lblMensaje.setText(e.getMessage());
        }
    }

    @FXML
    private void onEliminar() {
        Producto sel = tabla.getSelectionModel().getSelectedItem();
        if(sel == null){
            lblMensaje.setText("Seleccione un producto de la tabla");
            return;
        } try {
            productoRepository.eliminar(sel.getCodigo());
            cargarTabla();
            lblMensaje.setText("Producto eliminado");
        }catch (PersistenciaException e){
            lblMensaje.setText(e.getMessage());
        }
    }


    private void cargarTabla() {
        try {
            datos.setAll(productoRepository.listar());
        } catch (PersistenciaException e) {
            lblMensaje.setText(e.getMessage());
        }
    }
}


