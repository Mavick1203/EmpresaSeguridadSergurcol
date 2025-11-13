package co.edu.uniquindio.poo.empresaseguridad.ViewController;

import co.edu.uniquindio.poo.empresaseguridad.model.*;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class EmpleadosViewController {

    @FXML private ComboBox<String> cboTipoEmpleado;
    @FXML private TableView<Empleado> tableEmpleados;
    @FXML private TableColumn<Empleado, String> colNombre;
    @FXML private TableColumn<Empleado, String> colId;
    @FXML private TableColumn<Empleado, String> colTipo;
    @FXML private TableColumn<Empleado, String> colTurno;
    @FXML private TableColumn<Empleado, Integer> colSalario;
    @FXML private TableColumn<Empleado, Integer> colEquipos;
    @FXML private Label lblTotalEmpleados;
    @FXML private Label lblTotalVigilantes;
    @FXML private Label lblTotalSupervisores;
    @FXML private Label lblTotalOperadores;

    private Empresa empresa;

    @FXML
    public void initialize() {
        configurarTabla();
        configurarFiltro();
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
        if (empresa != null) {
            cargarEmpleados();
            actualizarEstadisticas();
        }
    }

    private void configurarTabla() {
        colNombre.setCellValueFactory(cellData -> {
            String nombre = cellData.getValue().getNombre();
            return new SimpleStringProperty(nombre != null ? nombre : "");
        });
        colId.setCellValueFactory(cellData -> {
            String id = cellData.getValue().getId();
            return new SimpleStringProperty(id != null ? id : "");
        });
        colSalario.setCellValueFactory(cellData -> {
            int salario = cellData.getValue().getSalarioBase();
            return new SimpleIntegerProperty(salario).asObject();
        });

        // Columna personalizada para tipo
        colTipo.setCellValueFactory(cellData -> {
            Empleado emp = cellData.getValue();
            String tipo = "";
            if (emp instanceof Vigilante) tipo = "Vigilante";
            else if (emp instanceof Supervisor) tipo = "Supervisor";
            else if (emp instanceof OperadorMonitoreo) tipo = "Operador";
            return new SimpleStringProperty(tipo);
        });

        // Columna personalizada para turno
        colTurno.setCellValueFactory(cellData -> {
            String turno = cellData.getValue().isDia() ? "Día" : "Noche";
            return new SimpleStringProperty(turno);
        });

        // Columna personalizada para equipos
        colEquipos.setCellValueFactory(cellData -> {
            int cant = cellData.getValue().getListEquipos().size();
            return new SimpleIntegerProperty(cant).asObject();
        });
    }

    private void configurarFiltro() {
        cboTipoEmpleado.setOnAction(e -> filtrarEmpleados());
    }

    private void cargarEmpleados() {
        if (empresa == null) return;
        tableEmpleados.getItems().clear();
        tableEmpleados.setItems(FXCollections.observableArrayList(empresa.listarTodosEmpleados()));
    }

    private void filtrarEmpleados() {
        if (empresa == null) return;

        String filtro = cboTipoEmpleado.getValue();
        tableEmpleados.getItems().clear();
        if (filtro == null || filtro.equals("TODOS")) {
            cargarEmpleados();
        } else if (filtro.equals("VIGILANTE")) {
            tableEmpleados.setItems(FXCollections.observableArrayList(empresa.listarVigilantes()));
        } else if (filtro.equals("SUPERVISOR")) {
            tableEmpleados.setItems(FXCollections.observableArrayList(empresa.listarSupervisores()));
        } else if (filtro.equals("OPERADOR")) {
            tableEmpleados.setItems(FXCollections.observableArrayList(empresa.listarOperadores()));
        }
        actualizarEstadisticas();
    }

    private void actualizarEstadisticas() {
        if (empresa == null) return;

        lblTotalEmpleados.setText(String.valueOf(empresa.listarTodosEmpleados().size()));
        lblTotalVigilantes.setText(String.valueOf(empresa.listarVigilantes().size()));
        lblTotalSupervisores.setText(String.valueOf(empresa.listarSupervisores().size()));
        lblTotalOperadores.setText(String.valueOf(empresa.listarOperadores().size()));
    }

    @FXML
    public void onNuevoEmpleadoClick() {
        if (empresa == null) {
            mostrarAlerta("Error", "No hay datos de empresa cargados", Alert.AlertType.ERROR);
            return;
        }

        // Diálogo para crear nuevo empleado
        Dialog<Empleado> dialog = new Dialog<>();
        dialog.setTitle("Nuevo Empleado");
        dialog.setHeaderText("Ingrese los datos del empleado");

        // Crear campos del formulario
        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Nombre completo");
        TextField txtId = new TextField();
        txtId.setPromptText("ID del empleado");
        TextField txtSalario = new TextField();
        txtSalario.setPromptText("Salario base");
        ComboBox<String> cboTipoEmpleado = new ComboBox<>();
        cboTipoEmpleado.getItems().addAll("Vigilante", "Supervisor", "Operador");
        cboTipoEmpleado.setPromptText("Tipo de empleado");
        ComboBox<String> cboTurno = new ComboBox<>();
        cboTurno.getItems().addAll("Día", "Noche");
        cboTurno.setValue("Día");

        // Campos adicionales según el tipo
        TextField txtBono = new TextField();
        txtBono.setPromptText("Bono coordinación (solo Supervisor)");
        TextField txtZonas = new TextField();
        txtZonas.setPromptText("Número de zonas (solo Operador)");

        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(
            new Label("Nombre:"), txtNombre,
            new Label("ID:"), txtId,
            new Label("Salario Base:"), txtSalario,
            new Label("Tipo Empleado:"), cboTipoEmpleado,
            new Label("Turno:"), cboTurno,
            new Label("Bono Coordinación (Supervisor):"), txtBono,
            new Label("Número de Zonas (Operador):"), txtZonas
        );
        vbox.setPadding(new Insets(20));

        dialog.getDialogPane().setContent(vbox);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(buttonType -> {
            if (buttonType == ButtonType.OK) {
                try {
                    String nombre = txtNombre.getText().trim();
                    String id = txtId.getText().trim();
                    int salario = Integer.parseInt(txtSalario.getText().trim());
                    String tipo = cboTipoEmpleado.getValue();
                    boolean isDia = cboTurno.getValue().equals("Día");

                    if (nombre.isEmpty() || id.isEmpty() || tipo == null) {
                        mostrarAlerta("Error", "Complete todos los campos requeridos", Alert.AlertType.ERROR);
                        return null;
                    }

                    Empleado empleado = null;
                    switch (tipo) {
                        case "Vigilante":
                            empleado = new Vigilante(nombre, id, isDia, salario);
                            break;
                        case "Supervisor":
                            int bono = txtBono.getText().isEmpty() ? 0 : Integer.parseInt(txtBono.getText().trim());
                            empleado = new Supervisor(nombre, id, isDia, salario, bono);
                            break;
                        case "Operador":
                            int zonas = txtZonas.getText().isEmpty() ? 0 : Integer.parseInt(txtZonas.getText().trim());
                            empleado = new OperadorMonitoreo(nombre, id, isDia, salario, zonas);
                            break;
                    }
                    return empleado;
                } catch (NumberFormatException e) {
                    mostrarAlerta("Error", "Valores numéricos inválidos", Alert.AlertType.ERROR);
                    return null;
                }
            }
            return null;
        });

        dialog.showAndWait().ifPresent(empleado -> {
            if (empleado != null) {
                boolean agregado = false;
                if (empleado instanceof Vigilante) {
                    agregado = empresa.registrarVigilante(empleado);
                } else if (empleado instanceof Supervisor) {
                    agregado = empresa.registrarSupervisor(empleado);
                } else if (empleado instanceof OperadorMonitoreo) {
                    agregado = empresa.registrarOperador(empleado);
                }

                if (agregado) {
                    cargarEmpleados();
                    actualizarEstadisticas();
                    mostrarAlerta("Éxito", "Empleado agregado correctamente", Alert.AlertType.INFORMATION);
                } else {
                    mostrarAlerta("Error", "Ya existe un empleado con ese ID", Alert.AlertType.ERROR);
                }
            }
        });
    }

    @FXML
    public void onEliminarEmpleadoClick() {
        if (empresa == null) {
            mostrarAlerta("Error", "No hay datos de empresa cargados", Alert.AlertType.ERROR);
            return;
        }

        if (tableEmpleados == null || tableEmpleados.getItems().isEmpty()) {
            mostrarAlerta("Información", "No hay empleados para eliminar", Alert.AlertType.INFORMATION);
            return;
        }

        Empleado seleccionado = tableEmpleados.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta("Error", "Por favor, seleccione un empleado de la tabla para eliminar", Alert.AlertType.WARNING);
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar Eliminación");
        confirmacion.setHeaderText("¿Está seguro de eliminar este empleado?");
        confirmacion.setContentText("Empleado: " + seleccionado.getNombre() + " (ID: " + seleccionado.getId() + ")\n\nEsta acción no se puede deshacer.");

        confirmacion.showAndWait().ifPresent(buttonType -> {
            if (buttonType == ButtonType.OK) {
                String idEmpleado = seleccionado.getId();
                if (empresa.eliminarEmpleado(idEmpleado)) {
                    cargarEmpleados();
                    actualizarEstadisticas();
                    mostrarAlerta("Éxito", "Empleado eliminado correctamente", Alert.AlertType.INFORMATION);
                } else {
                    mostrarAlerta("Error", "No se pudo eliminar el empleado. Verifique que exista en el sistema.", Alert.AlertType.ERROR);
                }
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
