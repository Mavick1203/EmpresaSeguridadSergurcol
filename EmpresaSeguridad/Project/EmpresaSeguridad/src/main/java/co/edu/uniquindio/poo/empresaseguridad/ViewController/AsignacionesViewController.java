package co.edu.uniquindio.poo.empresaseguridad.ViewController;

import co.edu.uniquindio.poo.empresaseguridad.model.*;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class AsignacionesViewController {

    @FXML private ComboBox<ServicioSeguridad> cboServicio;
    @FXML private ComboBox<Empleado> cboEmpleado;
    @FXML private Button btnAsignar;
    @FXML private TableView<Empleado> tablePersonalAsignado;
    @FXML private TableColumn<Empleado, String> colNombre;
    @FXML private TableColumn<Empleado, String> colId;
    @FXML private TableColumn<Empleado, String> colTipo;
    @FXML private TextArea txtDetalles;

    private Empresa empresa;

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
        if (empresa != null) {
            cargarDatos();
        }
    }

    @FXML
    public void initialize() {
        configurarTabla();
        configurarComboBoxes();
        configurarEventos();
    }

    private void configurarTabla() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        colTipo.setCellValueFactory(cellData -> {
            Empleado emp = cellData.getValue();
            String tipo = "";
            if (emp instanceof Vigilante) tipo = "Vigilante";
            else if (emp instanceof Supervisor) tipo = "Supervisor";
            else if (emp instanceof OperadorMonitoreo) tipo = "Operador";
            return new javafx.beans.property.SimpleStringProperty(tipo);
        });
    }

    private void configurarComboBoxes() {
        // Configurar cómo se muestran los servicios
        cboServicio.setButtonCell(new ListCell<ServicioSeguridad>() {
            @Override
            protected void updateItem(ServicioSeguridad item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" :
                        item.getCodigoContrato() + " - " + item.getId());
            }
        });

        cboServicio.setCellFactory(param -> new ListCell<ServicioSeguridad>() {
            @Override
            protected void updateItem(ServicioSeguridad item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" :
                        item.getCodigoContrato() + " - " + item.getId());
            }
        });

        // Configurar cómo se muestran los empleados
        cboEmpleado.setButtonCell(new ListCell<Empleado>() {
            @Override
            protected void updateItem(Empleado item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" :
                        item.getNombre() + " (" + item.getId() + ")");
            }
        });

        cboEmpleado.setCellFactory(param -> new ListCell<Empleado>() {
            @Override
            protected void updateItem(Empleado item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" :
                        item.getNombre() + " (" + item.getId() + ")");
            }
        });
    }

    private void configurarEventos() {
        cboServicio.setOnAction(e -> mostrarDetallesServicio());
    }

    private void cargarDatos() {
        if (empresa == null) return;

        cboServicio.setItems(FXCollections.observableArrayList(
                empresa.obtenerServiciosPorEstado(EstadoServicio.ACTIVO)));

        cboEmpleado.setItems(FXCollections.observableArrayList(
                empresa.listarTodosEmpleados()));
    }

    private void mostrarDetallesServicio() {
        ServicioSeguridad servicio = cboServicio.getValue();
        if (servicio == null) return;

        StringBuilder detalles = new StringBuilder();
        detalles.append("SERVICIO: ").append(servicio.getCodigoContrato()).append("\n");
        detalles.append("Cliente: ").append(servicio.getId()).append("\n");
        detalles.append("Estado: ").append(servicio.getEstadoServicio()).append("\n");
        detalles.append("\nPERSONAL ASIGNADO:\n");

        if (servicio.getListaEmpleadosAsignados().isEmpty()) {
            detalles.append("  - Sin personal asignado\n");
        } else {
            for (Empleado emp : servicio.getListaEmpleadosAsignados()) {
                detalles.append("  - ").append(emp.getNombre())
                        .append(" (").append(emp.getId()).append(")\n");
            }
        }

        txtDetalles.setText(detalles.toString());
        tablePersonalAsignado.setItems(FXCollections.observableArrayList(
                servicio.getListaEmpleadosAsignados()));
    }

    @FXML
    public void onAsignarClick() {
        if (empresa == null) {
            mostrarAlerta("Error", "No hay datos de empresa cargados", Alert.AlertType.ERROR);
            return;
        }

        ServicioSeguridad servicio = cboServicio.getValue();
        Empleado empleado = cboEmpleado.getValue();

        if (servicio == null || empleado == null) {
            mostrarAlerta("Error", "Seleccione servicio y empleado", Alert.AlertType.ERROR);
            return;
        }

        // Validar antes de asignar
        if (servicio.getEstadoServicio() != EstadoServicio.ACTIVO) {
            mostrarAlerta("Error", "El servicio no está activo", Alert.AlertType.ERROR);
            return;
        }

        if (servicio.getListaEmpleadosAsignados().contains(empleado)) {
            mostrarAlerta("Error", "El empleado ya está asignado a este servicio", Alert.AlertType.ERROR);
            return;
        }

        // Realizar asignación
        boolean exito = empresa.asignarPersonalAServicio(servicio, empleado);

        if (exito) {
            mostrarAlerta("Éxito",
                    "Empleado " + empleado.getNombre() + " asignado correctamente",
                    Alert.AlertType.INFORMATION);
            mostrarDetallesServicio();
        } else {
            mostrarAlerta("Error", "No se pudo realizar la asignación", Alert.AlertType.ERROR);
        }
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
