package app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.VehiculoView;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        VehiculoView vista = new VehiculoView();
        Scene scene = new Scene(vista.crearEscena(), 800, 520);
        stage.setTitle("Sistema de gestión de vehículos");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
