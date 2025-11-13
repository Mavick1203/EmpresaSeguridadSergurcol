package co.edu.uniquindio.poo.empresaseguridad.ViewController;

import co.edu.uniquindio.poo.empresaseguridad.model.*;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class NovedadesViewController {

    @FXML private ComboBox<String> cboTipoNovedad;
    @FXML private DatePicker dpDesde;
    @FXML private DatePicker dpHasta;
    @FXML private TableView<RegistroNovedad> tableNovedades;
    @FXML private TableColumn<RegistroNovedad, String> colFecha;
    @FXML private TableColumn<RegistroNovedad, String> colTipo;
    @FXML private TableColumn<RegistroNovedad, String> colDescripcion;
    @FXML private TableColumn<RegistroNovedad, String> colResponsable;
    @FXML private Button btnFiltrar;
    @FXML private Label lblTotalNovedades;

    private Empresa empresa;

    @FXML
    public void initialize() {
        configurarTabla();
        configurarFiltros();
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
        if (empresa != null) {
            cargarNovedades();
            actualizarEstadisticas();
        }
    }

    private void configurarTabla() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        colFecha.setCellValueFactory(cellData -> {
            LocalDateTime fecha = cellData.getValue().fechaHora();
            return new javafx.beans.property.SimpleStringProperty(
                fecha != null ? fecha.format(formatter) : "");
        });
        colTipo.setCellValueFactory(cellData -> {
            String tipo = cellData.getValue().tipo();
            return new javafx.beans.property.SimpleStringProperty(tipo != null ? tipo : "");
        });
        colDescripcion.setCellValueFactory(cellData -> {
            String desc = cellData.getValue().descripcion();
            return new javafx.beans.property.SimpleStringProperty(desc != null ? desc : "");
        });
        colResponsable.setCellValueFactory(cellData -> {
            String resp = cellData.getValue().responsable();
            return new javafx.beans.property.SimpleStringProperty(resp != null ? resp : "");
        });
    }

    private void configurarFiltros() {
        btnFiltrar.setOnAction(e -> filtrarNovedades());
    }

    private void cargarNovedades() {
        if (empresa == null) return;

        LocalDateTime desde = LocalDateTime.now().minusYears(1);
        LocalDateTime hasta = LocalDateTime.now();
        tableNovedades.getItems().clear();
        tableNovedades.setItems(FXCollections.observableArrayList(
            empresa.obtenerNovedades(desde, hasta)));
    }

    @FXML
    public void filtrarNovedades() {
        if (empresa == null) return;

        LocalDateTime desde = dpDesde.getValue() != null ?
            dpDesde.getValue().atStartOfDay() : LocalDateTime.now().minusYears(1);
        LocalDateTime hasta = dpHasta.getValue() != null ?
            dpHasta.getValue().atTime(23, 59, 59) : LocalDateTime.now();

        java.util.List<RegistroNovedad> novedades = empresa.obtenerNovedades(desde, hasta);

        String tipoFiltro = cboTipoNovedad.getValue();
        if (tipoFiltro != null && !tipoFiltro.equals("TODOS")) {
            java.util.List<RegistroNovedad> novedadesFiltradas = new java.util.ArrayList<>();
            for (RegistroNovedad n : novedades) {
                if (n.tipo() != null && n.tipo().equalsIgnoreCase(tipoFiltro)) {
                    novedadesFiltradas.add(n);
                }
            }
            novedades = novedadesFiltradas;
        }

        tableNovedades.getItems().clear();
        tableNovedades.setItems(FXCollections.observableArrayList(novedades));
        actualizarEstadisticas();
    }

    private void actualizarEstadisticas() {
        if (empresa == null) return;

        int total = tableNovedades.getItems().size();
        lblTotalNovedades.setText(String.valueOf(total));
    }

    @FXML
    public void onNuevaNovedadClick() {
        if (empresa == null) {
            mostrarAlerta("Error", "No hay datos de empresa cargados", Alert.AlertType.ERROR);
            return;
        }

        // Diálogo para crear nueva novedad
        Dialog<RegistroNovedad> dialog = new Dialog<>();
        dialog.setTitle("Nueva Novedad");
        dialog.setHeaderText("Ingrese los datos de la novedad");

        // Crear campos del formulario
        ComboBox<String> cboTipo = new ComboBox<>();
        cboTipo.getItems().addAll("ASIGNACION_PERSONAL", "DESASIGNACION_PERSONAL",
                                  "CAMBIO_ESTADO_SERVICIO", "OTRO");
        cboTipo.setPromptText("Tipo de novedad");

        TextArea txtDescripcion = new TextArea();
        txtDescripcion.setPromptText("Descripción de la novedad");
        txtDescripcion.setPrefRowCount(3);
        txtDescripcion.setWrapText(true);

        TextField txtResponsable = new TextField();
        txtResponsable.setPromptText("ID del responsable");

        TextField txtEntidad = new TextField();
        txtEntidad.setPromptText("ID de la entidad afectada (opcional)");

        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(
            new Label("Tipo de Novedad:"), cboTipo,
            new Label("Descripción:"), txtDescripcion,
            new Label("Responsable (ID):"), txtResponsable,
            new Label("Entidad Afectada (ID - opcional):"), txtEntidad
        );
        vbox.setPadding(new Insets(20));

        dialog.getDialogPane().setContent(vbox);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(buttonType -> {
            if (buttonType == ButtonType.OK) {
                String tipo = cboTipo.getValue();
                String descripcion = txtDescripcion.getText().trim();
                String responsable = txtResponsable.getText().trim();
                String entidad = txtEntidad.getText().trim();

                if (tipo == null || descripcion.isEmpty() || responsable.isEmpty()) {
                    mostrarAlerta("Error", "Complete todos los campos requeridos", Alert.AlertType.ERROR);
                    return null;
                }

                RegistroNovedad novedad = new RegistroNovedad(
                    LocalDateTime.now(),
                    tipo,
                    descripcion,
                    responsable,
                    entidad.isEmpty() ? null : entidad
                );
                return novedad;
            }
            return null;
        });

        dialog.showAndWait().ifPresent(novedad -> {
            if (novedad != null) {
                empresa.registrarNovedad(novedad);
                cargarNovedades();
                actualizarEstadisticas();
                mostrarAlerta("Éxito", "Novedad registrada correctamente", Alert.AlertType.INFORMATION);
            }
        });
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
