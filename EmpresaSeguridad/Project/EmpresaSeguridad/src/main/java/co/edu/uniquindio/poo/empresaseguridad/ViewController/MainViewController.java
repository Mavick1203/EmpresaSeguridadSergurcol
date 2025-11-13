package co.edu.uniquindio.poo.empresaseguridad.ViewController;

import co.edu.uniquindio.poo.empresaseguridad.model.Empresa;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class MainViewController {

    @FXML private StackPane contentArea;
    @FXML private Button btnEmpleados;
    @FXML private Button btnServicios;
    @FXML private Button btnEquipos;
    @FXML private Button btnAsignaciones;
    @FXML private Button btnReportes;
    @FXML private Button btnNovedades;
    @FXML private Button btnSalir;

    private Empresa empresa;

    @FXML
    public void initialize() {
        // Inicializar empresa
        empresa = new Empresa("SEGURCOL S.A.", "900123456-7");
        cargarDatosPrueba();
    }

    @FXML
    public void onEmpleadosClick() {
        cargarVista("/co/edu/uniquindio/poo/empresaseguridad/EmpleadosVIew.fxml");
    }

    @FXML
    public void onServiciosClick() {
        cargarVista("/co/edu/uniquindio/poo/empresaseguridad/ServiciosVIew.fxml");
    }

    @FXML
    public void onEquiposClick() {
        cargarVista("/co/edu/uniquindio/poo/empresaseguridad/EquiposVIew.fxml");
    }

    @FXML
    public void onAsignacionesClick() {
        cargarVista("/co/edu/uniquindio/poo/empresaseguridad/AsignacionesVIew.fxml");
    }

    @FXML
    public void onReportesClick() {
        cargarVista("/co/edu/uniquindio/poo/empresaseguridad/ReportesVIew.fxml");
    }

    @FXML
    public void onNovedadesClick() {
        cargarVista("/co/edu/uniquindio/poo/empresaseguridad/NovedadesVIew.fxml");
    }

    @FXML
    public void onSalirClick() {
        Stage stage = (Stage) btnSalir.getScene().getWindow();
        stage.close();
    }

    private void cargarVista(String rutaFXML) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(rutaFXML));

            if (loader.getLocation() == null) {
                mostrarError("No se encontró el archivo FXML: " + rutaFXML);
                return;
            }

            Parent vista = loader.load();

            // Pasar la empresa al controlador
            Object controller = loader.getController();
            if (controller == null) {
                mostrarError("No se pudo obtener el controlador para: " + rutaFXML);
                return;
            }

            if (controller instanceof EmpleadosViewController) {
                ((EmpleadosViewController) controller).setEmpresa(empresa);
            } else if (controller instanceof ServiciosViewController) {
                ((ServiciosViewController) controller).setEmpresa(empresa);
            } else if (controller instanceof ReportesViewController) {
                ((ReportesViewController) controller).setEmpresa(empresa);
            } else if (controller instanceof EquiposViewController) {
                ((EquiposViewController) controller).setEmpresa(empresa);
            } else if (controller instanceof AsignacionesViewController) {
                ((AsignacionesViewController) controller).setEmpresa(empresa);
            } else if (controller instanceof NovedadesViewController) {
                ((NovedadesViewController) controller).setEmpresa(empresa);
            }

            contentArea.getChildren().clear();
            contentArea.getChildren().add(vista);

        } catch (Exception e) {
            e.printStackTrace();
            mostrarError("Error al cargar vista: " + rutaFXML + "\n" + e.getMessage());
        }
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void cargarDatosPrueba() {
        // Crear empleados de prueba
        // ... (aquí puedes agregar datos de prueba)
    }
}
