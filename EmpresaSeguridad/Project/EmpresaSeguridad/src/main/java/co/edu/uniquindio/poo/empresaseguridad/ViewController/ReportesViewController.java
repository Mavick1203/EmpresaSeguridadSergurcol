package co.edu.uniquindio.poo.empresaseguridad.ViewController;

import co.edu.uniquindio.poo.empresaseguridad.model.*;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDateTime;

public class ReportesViewController {

    @FXML private ComboBox<String> cboTipoReporte;
    @FXML private ComboBox<Empleado> cboEmpleado;
    @FXML private DatePicker dpDesde;
    @FXML private DatePicker dpHasta;
    @FXML private Button btnGenerar;
    @FXML private TextArea txtAreaReporte;
    @FXML private Label lblGastoNomina;
    @FXML private Label lblGastoRecursos;
    @FXML private Label lblGastoTotal;

    private Empresa empresa;

    @FXML
    public void initialize() {
        // Este método se llama automáticamente después de cargar el FXML
        // No inicializar aquí porque empresa aún no está asignada
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
        if (empresa != null) {
            cboEmpleado.setItems(FXCollections.observableArrayList(empresa.listarTodosEmpleados()));
            actualizarEstadisticas();
        }
    }

    @FXML
    public void onTipoReporteChange() {
        String tipo = cboTipoReporte.getValue();

        // Mostrar/ocultar controles según el tipo
        cboEmpleado.setVisible(tipo != null && tipo.equals("Dotación de Empleado"));
        dpDesde.setVisible(tipo != null && tipo.equals("Novedades"));
        dpHasta.setVisible(tipo != null && tipo.equals("Novedades"));
    }

    @FXML
    public void onGenerarReporteClick() {
        if (empresa == null) {
            mostrarAlerta("Error", "No hay datos de empresa cargados", Alert.AlertType.ERROR);
            return;
        }

        String tipo = cboTipoReporte.getValue();
        if (tipo == null) {
            mostrarAlerta("Error", "Seleccione un tipo de reporte", Alert.AlertType.ERROR);
            return;
        }

        String reporte = "";

        switch (tipo) {
            case "Gastos Totales":
                reporte = empresa.generarReporteGastos();
                break;

            case "Costos por Servicio":
                reporte = empresa.generarReporteCostosServicios();
                break;

            case "Dotación de Empleado":
                Empleado empleado = cboEmpleado.getValue();
                if (empleado == null) {
                    mostrarAlerta("Error", "Seleccione un empleado", Alert.AlertType.ERROR);
                    return;
                }
                reporte = empresa.generarInformeDotacion(empleado);
                break;

            case "Novedades":
                if (dpDesde.getValue() == null || dpHasta.getValue() == null) {
                    mostrarAlerta("Error", "Seleccione el rango de fechas", Alert.AlertType.ERROR);
                    return;
                }
                LocalDateTime desde = dpDesde.getValue().atStartOfDay();
                LocalDateTime hasta = dpHasta.getValue().atTime(23, 59, 59);
                reporte = empresa.generarReporteNovedades(desde, hasta);
                break;
        }

        txtAreaReporte.setText(reporte);
    }

    private void actualizarEstadisticas() {
        if (empresa == null) return;

        double gastoNomina = empresa.calcularGastoNomina();
        double gastoRecursos = empresa.calcularGastoRecursos();
        double gastoTotal = empresa.calcularGastoTotal();

        lblGastoNomina.setText("$" + String.format("%,.2f", gastoNomina));
        lblGastoRecursos.setText("$" + String.format("%,.2f", gastoRecursos));
        lblGastoTotal.setText("$" + String.format("%,.2f", gastoTotal));
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
