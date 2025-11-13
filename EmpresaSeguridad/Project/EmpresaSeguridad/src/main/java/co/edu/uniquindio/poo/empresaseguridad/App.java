package co.edu.uniquindio.poo.empresaseguridad;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Carga el FXML desde la ruta de recursos correcta (con / al inicio)
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/co/edu/uniquindio/poo/empresaseguridad/MainView.fxml"));

        // Carga el Parent (la raíz de tu escena) ANTES de usarlo
        Parent root = fxmlLoader.load();

        primaryStage.setTitle("SEGURCOL S.A. - Sistema de Gestión");
        primaryStage.setScene(new Scene(root));
        primaryStage.setMaximized(true);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}