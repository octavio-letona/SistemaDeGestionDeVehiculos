package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Automovil;
import model.Motocicleta;
import model.Vehiculo;

public class VehiculoController extends VistaBase implements Accionable {
    private final TableView<Vehiculo> tabla;
    private final TextField txtMarca;
    private final TextField txtTarifa;
    private final Button btnAgregar;
    protected final Label lblEstado;
    Button btnLimpiar; // default: accesible solo dentro de controller
    private final ObservableList<Vehiculo> vehiculos = FXCollections.observableArrayList();

    public VehiculoController(TableView<Vehiculo> tabla, TextField txtMarca,
            TextField txtTarifa, Button btnAgregar, Button btnLimpiar, Label lblEstado) {
        this.tabla = tabla;
        this.txtMarca = txtMarca;
        this.txtTarifa = txtTarifa;
        this.btnAgregar = btnAgregar;
        this.btnLimpiar = btnLimpiar;
        this.lblEstado = lblEstado;
        configurarTabla();
        configurarEventos();
        cargarDatosIniciales();
    }

    @Override
    protected void configurarTabla() {
        TableColumn<Vehiculo, String> colCodigo = new TableColumn<>("Código");
        TableColumn<Vehiculo, String> colMarca = new TableColumn<>("Marca");
        TableColumn<Vehiculo, Double> colTarifa = new TableColumn<>("Tarifa/día");
        TableColumn<Vehiculo, String> colTipo = new TableColumn<>("Tipo");

        // PropertyValueFactory usa getters de los objetos encapsulados.
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colTarifa.setCellValueFactory(new PropertyValueFactory<>("tarifaDiaria"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        tabla.getColumns().setAll(colCodigo, colMarca, colTarifa, colTipo);
        tabla.setItems(vehiculos);
    }

    @Override
    protected void configurarEventos() {
        btnAgregar.setOnAction(e -> realizarAccion());
        btnLimpiar.setOnAction(e -> {
            txtMarca.clear();
            txtTarifa.clear();
        });
        tabla.setOnMouseClicked(e -> {
            Vehiculo vehiculo = tabla.getSelectionModel().getSelectedItem();
            if (vehiculo != null) {
                lblEstado.setText(vehiculo.getInfo());
            }
        });
    }

    @Override
    public void realizarAccion() {
        try {
            String marca = txtMarca.getText().trim();
            double tarifa = Double.parseDouble(txtTarifa.getText());
            if (marca.isEmpty() || tarifa <= 0) {
                throw new IllegalArgumentException();
            }
            vehiculos.add(new Automovil("A-" + (vehiculos.size() + 1), marca, tarifa, 4));
            lblEstado.setText("Automóvil agregado mediante Accionable.");
            txtMarca.clear();
            txtTarifa.clear();
        } catch (IllegalArgumentException ex) {
            new Alert(Alert.AlertType.WARNING, "Ingrese una marca y tarifa válidas.").showAndWait();
        }
    }

    private void cargarDatosIniciales() {
        vehiculos.addAll(
                new Automovil("A-01", "Toyota", 350.00, 4),
                new Motocicleta("M-01", "Honda", 175.00, 250)
        );
    }
}
