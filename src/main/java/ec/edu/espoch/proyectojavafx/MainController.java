package ec.edu.espoch.proyectojavafx;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController implements Initializable {

    @FXML
    private TextField txtCodigo;
    @FXML
    private TextField txtNombre;
    @FXML
    private ComboBox<String> cmbCategoria;
    @FXML
    private TextField txtPrecio;
    @FXML
    private DatePicker dpFecha;

    @FXML
    private TableView<Producto> tblProductos;
    @FXML
    private TableColumn<Producto, String> colCodigo;
    @FXML
    private TableColumn<Producto, String> colNombre;
    @FXML
    private TableColumn<Producto, String> colCategoria;
    @FXML
    private TableColumn<Producto, Double> colPrecio;
    @FXML
    private TableColumn<Producto, LocalDate> colFecha;

    private ObservableList<Producto> listaProductos;
    private Producto productoSeleccionado;
    @FXML
    private Button btnNuevo;
    @FXML
    private Button btnGuardar;
    @FXML
    private Button btnEditar;
    @FXML
    private Button btnEliminar;
    @FXML
    private Button btnLimpiar;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listaProductos = FXCollections.observableArrayList();
        tblProductos.setItems(listaProductos);

        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));

        cmbCategoria.getItems().add("Aseo");
        cmbCategoria.getItems().add("Comida");
        cmbCategoria.getItems().add("Tecnologia");
        cmbCategoria.getItems().add("Ropa");

        tblProductos.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSel, newSel)
                -> {
            productoSeleccionado = newSel;
        }
        );
    }

    @FXML
    public void onNuevo() {
        limpiarFormulario();
        tblProductos.getSelectionModel().clearSelection();
        productoSeleccionado = null;
    }

    @FXML
    public void onLimpiar() {
        listaProductos.clear();
        limpiarFormulario();
        tblProductos.getSelectionModel().clearSelection();
        productoSeleccionado = null;
    }

    @FXML
    public void onGuardar() {
        if (validarCampos() == false) {
            return;
        }

        Producto p = new Producto(
                txtCodigo.getText(),
                txtNombre.getText(),
                cmbCategoria.getValue(),
                Double.parseDouble(txtPrecio.getText()),
                dpFecha.getValue()
        );

        listaProductos.add(p);
        limpiarFormulario();
    }

    @FXML
    public void onEliminar() {
        Producto sel = tblProductos.getSelectionModel().getSelectedItem();

        if (sel == null) {
            mensaje("Seleccione un producto en la tabla.");
            return;
        }

        listaProductos.remove(sel);
        limpiarFormulario();
        tblProductos.getSelectionModel().clearSelection();
        productoSeleccionado = null;
    }

    @FXML
    public void onEditar() {
        Producto sel = tblProductos.getSelectionModel().getSelectedItem();

        if (sel == null) {
            mensaje("Seleccione un producto para editar.");
            return;
        }

        if (productoSeleccionado != null) {
            txtCodigo.setText(productoSeleccionado.getCodigo());
            txtNombre.setText(productoSeleccionado.getNombre());
            cmbCategoria.setValue(productoSeleccionado.getCategoria());
            txtPrecio.setText(String.valueOf(productoSeleccionado.getPrecio()));
            dpFecha.setValue(productoSeleccionado.getFecha());
        }
    }

    public boolean validarCampos() {
        if (txtCodigo.getText().isEmpty()) {
            mensaje("Ingrese el código.");
            return false;
        }

        if (txtNombre.getText().isEmpty()) {
            mensaje("Ingrese el nombre.");
            return false;
        }

        if (cmbCategoria.getValue() == null) {
            mensaje("Seleccione una categoría.");
            return false;
        }

        if (txtPrecio.getText().isEmpty()) {
            mensaje("Ingrese el precio.");
            return false;
        }

        try {
            Double.parseDouble(txtPrecio.getText());
        } catch (Exception e) {
            mensaje("El precio debe ser número.");
            return false;
        }

        if (dpFecha.getValue() == null) {
            mensaje("Seleccione la fecha.");
            return false;
        }

        return true;
    }

    public void limpiarFormulario() {
        txtCodigo.setText("");
        txtNombre.setText("");
        cmbCategoria.setValue(null);
        txtPrecio.setText("");
        dpFecha.setValue(null);
    }

    public void mensaje(String texto) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Aviso");
        alert.setHeaderText(null);
        alert.setContentText(texto);
        alert.showAndWait();
    }
}
