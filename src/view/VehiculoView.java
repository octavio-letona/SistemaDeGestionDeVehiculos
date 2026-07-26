package view;

import controller.VehiculoController;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Vehiculo;

public class VehiculoView {
    public Parent crearEscena() {
        Label titulo = new Label("Sistema de gestión de vehículos");
        titulo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField txtMarca = new TextField();
        txtMarca.setPromptText("Marca");
        TextField txtTarifa = new TextField();
        txtTarifa.setPromptText("Tarifa diaria");
        Button btnAgregar = new Button("Agregar automóvil");
        Button btnLimpiar = new Button("Limpiar");
        Label lblEstado = new Label("Seleccione un vehículo para ver su información.");
        TableView<Vehiculo> tabla = new TableView<>();

        new VehiculoController(tabla, txtMarca, txtTarifa, btnAgregar, btnLimpiar, lblEstado);
        HBox formulario = new HBox(10, txtMarca, txtTarifa, btnAgregar, btnLimpiar);
        VBox superior = new VBox(10, titulo, formulario);
        BorderPane root = new BorderPane(tabla, superior, null, lblEstado, null);
        BorderPane.setMargin(superior, new Insets(15));
        BorderPane.setMargin(tabla, new Insets(0, 15, 10, 15));
        BorderPane.setMargin(lblEstado, new Insets(10, 15, 15, 15));
        return root;
    }
}
