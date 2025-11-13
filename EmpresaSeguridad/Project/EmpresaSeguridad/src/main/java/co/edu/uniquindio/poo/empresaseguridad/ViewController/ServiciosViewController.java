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
import javafx.beans.property.SimpleObjectProperty;

public class ServiciosViewController {

    @FXML private ComboBox<String> cboEstadoServicio;
    @FXML private TableView<ServicioSeguridad> tableServicios;
    @FXML private TableColumn<ServicioSeguridad, String> colCodigo;
    @FXML private TableColumn<ServicioSeguridad, String> colCliente;
    @FXML private TableColumn<ServicioSeguridad, String> colTipo;
    @FXML private TableColumn<ServicioSeguridad, EstadoServicio> colEstado;
    @FXML private TableColumn<ServicioSeguridad, Integer> colTarifa;
    @FXML private TableColumn<ServicioSeguridad, Integer> colPersonal;
    @FXML private Label lblServiciosActivos;
    @FXML private Label lblCostoTotal;

    private Empresa empresa;

    @FXML
    public void initialize() {
        configurarTabla();
        configurarFiltro();
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
        if (empresa != null) {
            cargarServicios();
            actualizarEstadisticas();
        }
    }

    private void configurarTabla() {
        colCodigo.setCellValueFactory(cellData -> {
            String codigo = cellData.getValue().getCodigoContrato();
            return new SimpleStringProperty(codigo != null ? codigo : "");
        });
        colCliente.setCellValueFactory(cellData -> {
            String cliente = cellData.getValue().getId();
            return new SimpleStringProperty(cliente != null ? cliente : "");
        });
        colEstado.setCellValueFactory(cellData -> {
            EstadoServicio estado = cellData.getValue().getEstadoServicio();
            return new SimpleObjectProperty<>(estado);
        });
        colTarifa.setCellValueFactory(cellData -> {
            int tarifa = cellData.getValue().getTarifaMensual();
            return new SimpleIntegerProperty(tarifa).asObject();
        });

        // Columna tipo
        colTipo.setCellValueFactory(cellData -> {
            ServicioSeguridad serv = cellData.getValue();
            String tipo = "";
            if (serv instanceof CustodiaFija) tipo = "Custodia Fija";
            else if (serv instanceof PatrullajeMovil) tipo = "Patrullaje Móvil";
            else if (serv instanceof MonitoreoRemoto) tipo = "Monitoreo Remoto";
            return new SimpleStringProperty(tipo);
        });

        // Columna personal
        colPersonal.setCellValueFactory(cellData -> {
            int cant = cellData.getValue().getListaEmpleadosAsignados().size();
            return new SimpleIntegerProperty(cant).asObject();
        });
    }

    private void configurarFiltro() {
        cboEstadoServicio.setOnAction(e -> filtrarServicios());
    }

    private void cargarServicios() {
        if (empresa == null) return;
        tableServicios.getItems().clear();
        tableServicios.setItems(FXCollections.observableArrayList(
                empresa.getListServiciosSeguridad()));
    }

    private void filtrarServicios() {
        if (empresa == null) return;

        String filtro = cboEstadoServicio.getValue();
        tableServicios.getItems().clear();
        if (filtro == null || filtro.equals("TODOS")) {
            cargarServicios();
        } else {
            EstadoServicio estado = EstadoServicio.valueOf(filtro);
            tableServicios.setItems(FXCollections.observableArrayList(
                    empresa.obtenerServiciosPorEstado(estado)));
        }
        actualizarEstadisticas();
    }

    private void actualizarEstadisticas() {
        if (empresa == null) return;

        int activos = empresa.contarServiciosPorEstado(EstadoServicio.ACTIVO);
        double costoTotal = empresa.calcularCostoTotalServicios();

        lblServiciosActivos.setText(String.valueOf(activos));
        lblCostoTotal.setText("$" + String.format("%,.2f", costoTotal));
    }

    @FXML
    public void onNuevoServicioClick() {
        if (empresa == null) {
            mostrarAlerta("Error", "No hay datos de empresa cargados", Alert.AlertType.ERROR);
            return;
        }

        // Diálogo para crear nuevo servicio
        Dialog<ServicioSeguridad> dialog = new Dialog<>();
        dialog.setTitle("Nuevo Servicio");
        dialog.setHeaderText("Ingrese los datos del servicio");

        // Crear campos del formulario
        TextField txtCodigo = new TextField();
        txtCodigo.setPromptText("Código del contrato");
        TextField txtCliente = new TextField();
        txtCliente.setPromptText("ID del cliente");
        TextField txtTarifa = new TextField();
        txtTarifa.setPromptText("Tarifa mensual");
        ComboBox<String> cboTipoServicio = new ComboBox<>();
        cboTipoServicio.getItems().addAll("Custodia Fija", "Patrullaje Móvil", "Monitoreo Remoto");
        cboTipoServicio.setPromptText("Tipo de servicio");
        ComboBox<EstadoServicio> cboEstado = new ComboBox<>();
        cboEstado.getItems().addAll(EstadoServicio.values());
        cboEstado.setValue(EstadoServicio.ACTIVO);

        // Campos adicionales según el tipo
        TextField txtRuta = new TextField();
        txtRuta.setPromptText("Ruta (solo Patrullaje Móvil)");
        TextField txtKm = new TextField();
        txtKm.setPromptText("Km recorridos (solo Patrullaje Móvil)");
        TextField txtDispositivos = new TextField();
        txtDispositivos.setPromptText("Dispositivos (solo Monitoreo Remoto)");

        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(
            new Label("Código Contrato:"), txtCodigo,
            new Label("ID Cliente:"), txtCliente,
            new Label("Tarifa Mensual:"), txtTarifa,
            new Label("Tipo Servicio:"), cboTipoServicio,
            new Label("Estado:"), cboEstado,
            new Label("Ruta (Patrullaje):"), txtRuta,
            new Label("Km Recorridos (Patrullaje):"), txtKm,
            new Label("Dispositivos (Monitoreo):"), txtDispositivos
        );
        vbox.setPadding(new Insets(20));

        dialog.getDialogPane().setContent(vbox);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(buttonType -> {
            if (buttonType == ButtonType.OK) {
                try {
                    String codigo = txtCodigo.getText().trim();
                    String cliente = txtCliente.getText().trim();
                    int tarifa = Integer.parseInt(txtTarifa.getText().trim());
                    String tipo = cboTipoServicio.getValue();
                    EstadoServicio estado = cboEstado.getValue();

                    if (codigo.isEmpty() || cliente.isEmpty() || tipo == null) {
                        mostrarAlerta("Error", "Complete todos los campos requeridos", Alert.AlertType.ERROR);
                        return null;
                    }

                    ServicioSeguridad servicio = null;
                    switch (tipo) {
                        case "Custodia Fija":
                            servicio = new CustodiaFija(codigo, cliente, tarifa, estado);
                            break;
                        case "Patrullaje Móvil":
                            String ruta = txtRuta.getText().trim();
                            int km = txtKm.getText().isEmpty() ? 0 : Integer.parseInt(txtKm.getText().trim());
                            servicio = new PatrullajeMovil(codigo, cliente, tarifa, estado, ruta, km);
                            break;
                        case "Monitoreo Remoto":
                            int dispositivos = txtDispositivos.getText().isEmpty() ? 0 : Integer.parseInt(txtDispositivos.getText().trim());
                            servicio = new MonitoreoRemoto(codigo, cliente, tarifa, estado, dispositivos);
                            break;
                    }
                    return servicio;
                } catch (NumberFormatException e) {
                    mostrarAlerta("Error", "Valores numéricos inválidos", Alert.AlertType.ERROR);
                    return null;
                }
            }
            return null;
        });

        dialog.showAndWait().ifPresent(servicio -> {
            if (servicio != null) {
                if (empresa.agregarServicio(servicio)) {
                    cargarServicios();
                    actualizarEstadisticas();
                    mostrarAlerta("Éxito", "Servicio agregado correctamente", Alert.AlertType.INFORMATION);
                } else {
                    mostrarAlerta("Error", "Ya existe un servicio con ese código de contrato", Alert.AlertType.ERROR);
                }
            }
        });
    }

    @FXML
    public void onVerDetallesClick() {
        if (tableServicios == null) return;

        ServicioSeguridad seleccionado = tableServicios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta("Error", "Seleccione un servicio", Alert.AlertType.ERROR);
            return;
        }

        StringBuilder detalles = new StringBuilder();
        detalles.append("DETALLES DEL SERVICIO\n");
        detalles.append("═══════════════════════════\n\n");
        detalles.append("Código: ").append(seleccionado.getCodigoContrato()).append("\n");
        detalles.append("Cliente: ").append(seleccionado.getId()).append("\n");
        detalles.append("Estado: ").append(seleccionado.getEstadoServicio()).append("\n");
        detalles.append("Tarifa: $").append(String.format("%,d", seleccionado.getTarifaMensual())).append("\n");
        detalles.append("Personal asignado: ").append(seleccionado.getListaEmpleadosAsignados().size()).append("\n\n");

        if (!seleccionado.getListaEmpleadosAsignados().isEmpty()) {
            detalles.append("PERSONAL:\n");
            for (Empleado emp : seleccionado.getListaEmpleadosAsignados()) {
                detalles.append("  - ").append(emp.getNombre()).append(" (").append(emp.getId()).append(")\n");
            }
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Detalles del Servicio");
        alert.setHeaderText(null);
        alert.setContentText(detalles.toString());
        alert.showAndWait();
    }

    @FXML
    public void onEliminarServicioClick() {
        if (empresa == null) {
            mostrarAlerta("Error", "No hay datos de empresa cargados", Alert.AlertType.ERROR);
            return;
        }

        if (tableServicios == null || tableServicios.getItems().isEmpty()) {
            mostrarAlerta("Información", "No hay servicios para eliminar", Alert.AlertType.INFORMATION);
            return;
        }

        ServicioSeguridad seleccionado = tableServicios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta("Error", "Por favor, seleccione un servicio de la tabla para eliminar", Alert.AlertType.WARNING);
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar Eliminación");
        confirmacion.setHeaderText("¿Está seguro de eliminar este servicio?");
        confirmacion.setContentText("Código: " + seleccionado.getCodigoContrato() + "\nCliente: " + seleccionado.getId() + "\n\nEsta acción no se puede deshacer.");

        confirmacion.showAndWait().ifPresent(buttonType -> {
            if (buttonType == ButtonType.OK) {
                String codigoContrato = seleccionado.getCodigoContrato();
                if (empresa.eliminarServicio(codigoContrato)) {
                    cargarServicios();
                    actualizarEstadisticas();
                    mostrarAlerta("Éxito", "Servicio eliminado correctamente", Alert.AlertType.INFORMATION);
                } else {
                    mostrarAlerta("Error", "No se pudo eliminar el servicio. Verifique que exista en el sistema.", Alert.AlertType.ERROR);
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
