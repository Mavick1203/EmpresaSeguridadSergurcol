package co.edu.uniquindio.poo.empresaseguridad.ViewController;

import co.edu.uniquindio.poo.empresaseguridad.model.*;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.beans.property.SimpleStringProperty;

public class EquiposViewController {

    @FXML private ComboBox<String> cboEstadoEquipo;
    @FXML private ComboBox<String> cboTipoEquipo;
    @FXML private TableView<Equipo> tableEquipos;
    @FXML private TableColumn<Equipo, String> colId;
    @FXML private TableColumn<Equipo, String> colTipo;
    @FXML private TableColumn<Equipo, String> colEstado;
    @FXML private TableColumn<Equipo, String> colValor;
    @FXML private Label lblTotalEquipos;
    @FXML private Label lblEquiposDisponibles;

    private Empresa empresa;

    @FXML
    public void initialize() {
        configurarTabla();
        configurarFiltros();
    }

    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
        if (empresa != null) {
            cargarEquipos();
            actualizarEstadisticas();
        }
    }

    private void configurarTabla() {
        colId.setCellValueFactory(cellData -> {
            String id = cellData.getValue().getId();
            return new SimpleStringProperty(id != null ? id : "");
        });
        colTipo.setCellValueFactory(cellData -> {
            TipoEquipo tipo = cellData.getValue().getTipoEquipo();
            return new SimpleStringProperty(tipo != null ? tipo.toString() : "");
        });
        colEstado.setCellValueFactory(cellData -> {
            EstadoEquipo estado = cellData.getValue().getEstadoEquipo();
            return new SimpleStringProperty(estado != null ? estado.toString() : "");
        });
        colValor.setCellValueFactory(cellData -> {
            String valor = cellData.getValue().getValorReposicion();
            return new SimpleStringProperty(valor != null ? valor : "");
        });
    }

    private void configurarFiltros() {
        cboEstadoEquipo.setOnAction(e -> filtrarEquipos());
        cboTipoEquipo.setOnAction(e -> filtrarEquipos());
    }

    private void cargarEquipos() {
        if (empresa == null) return;
        tableEquipos.getItems().clear();
        tableEquipos.setItems(FXCollections.observableArrayList(empresa.getListEquipos()));
    }

    private void filtrarEquipos() {
        if (empresa == null) return;

        String estadoFiltro = cboEstadoEquipo.getValue();
        String tipoFiltro = cboTipoEquipo.getValue();

        tableEquipos.getItems().clear();
        if ((estadoFiltro == null || estadoFiltro.equals("TODOS")) &&
            (tipoFiltro == null || tipoFiltro.equals("TODOS"))) {
            cargarEquipos();
        } else {
            // Filtrar equipos
            java.util.List<Equipo> equiposFiltrados = new java.util.ArrayList<>();
            for (Equipo eq : empresa.getListEquipos()) {
                boolean matchEstado = estadoFiltro == null || estadoFiltro.equals("TODOS") ||
                    (eq.getEstadoEquipo() != null && eq.getEstadoEquipo().toString().equals(estadoFiltro));
                boolean matchTipo = tipoFiltro == null || tipoFiltro.equals("TODOS") ||
                    (eq.getTipoEquipo() != null && eq.getTipoEquipo().toString().equals(tipoFiltro));
                if (matchEstado && matchTipo) {
                    equiposFiltrados.add(eq);
                }
            }
            tableEquipos.setItems(FXCollections.observableArrayList(equiposFiltrados));
        }
        actualizarEstadisticas();
    }

    private void actualizarEstadisticas() {
        if (empresa == null) return;

        int total = empresa.getListEquipos().size();
        int disponibles = 0;
        for (Equipo eq : empresa.getListEquipos()) {
            if (eq.getEstadoEquipo() == EstadoEquipo.EXCELENTE ||
                eq.getEstadoEquipo() == EstadoEquipo.INTERMEDIO) {
                disponibles++;
            }
        }

        lblTotalEquipos.setText(String.valueOf(total));
        lblEquiposDisponibles.setText(String.valueOf(disponibles));
    }

    @FXML
    public void onNuevoEquipoClick() {
        if (empresa == null) {
            mostrarAlerta("Error", "No hay datos de empresa cargados", Alert.AlertType.ERROR);
            return;
        }

        // Diálogo para crear nuevo equipo
        Dialog<Equipo> dialog = new Dialog<>();
        dialog.setTitle("Nuevo Equipo");
        dialog.setHeaderText("Ingrese los datos del equipo");

        // Crear campos del formulario
        TextField txtId = new TextField();
        txtId.setPromptText("ID del equipo");
        TextField txtValor = new TextField();
        txtValor.setPromptText("Valor de reposición");
        ComboBox<TipoEquipo> cboTipo = new ComboBox<>();
        cboTipo.getItems().addAll(TipoEquipo.values());
        cboTipo.setPromptText("Tipo de equipo");
        ComboBox<EstadoEquipo> cboEstado = new ComboBox<>();
        cboEstado.getItems().addAll(EstadoEquipo.values());
        cboEstado.setValue(EstadoEquipo.EXCELENTE);

        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(
            new Label("ID Equipo:"), txtId,
            new Label("Valor Reposición:"), txtValor,
            new Label("Tipo Equipo:"), cboTipo,
            new Label("Estado:"), cboEstado
        );
        vbox.setPadding(new Insets(20));

        dialog.getDialogPane().setContent(vbox);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(buttonType -> {
            if (buttonType == ButtonType.OK) {
                String id = txtId.getText().trim();
                String valor = txtValor.getText().trim();
                TipoEquipo tipo = cboTipo.getValue();
                EstadoEquipo estado = cboEstado.getValue();

                if (id.isEmpty() || valor.isEmpty() || tipo == null || estado == null) {
                    mostrarAlerta("Error", "Complete todos los campos requeridos", Alert.AlertType.ERROR);
                    return null;
                }

                Equipo equipo = new Equipo();
                equipo.setId(id);
                equipo.setValorReposicion(valor);
                equipo.setTipoEquipo(tipo);
                equipo.setEstadoEquipo(estado);
                return equipo;
            }
            return null;
        });

        dialog.showAndWait().ifPresent(equipo -> {
            if (equipo != null) {
                if (empresa.agregarEquipo(equipo)) {
                    cargarEquipos();
                    actualizarEstadisticas();
                    mostrarAlerta("Éxito", "Equipo agregado correctamente", Alert.AlertType.INFORMATION);
                } else {
                    mostrarAlerta("Error", "Ya existe un equipo con ese ID", Alert.AlertType.ERROR);
                }
            }
        });
    }

    @FXML
    public void onEliminarEquipoClick() {
        if (empresa == null) {
            mostrarAlerta("Error", "No hay datos de empresa cargados", Alert.AlertType.ERROR);
            return;
        }

        if (tableEquipos == null || tableEquipos.getItems().isEmpty()) {
            mostrarAlerta("Información", "No hay equipos para eliminar", Alert.AlertType.INFORMATION);
            return;
        }

        Equipo seleccionado = tableEquipos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta("Error", "Por favor, seleccione un equipo de la tabla para eliminar", Alert.AlertType.WARNING);
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar Eliminación");
        confirmacion.setHeaderText("¿Está seguro de eliminar este equipo?");
        confirmacion.setContentText("ID: " + seleccionado.getId() + "\nTipo: " +
            (seleccionado.getTipoEquipo() != null ? seleccionado.getTipoEquipo() : "N/A") +
            "\n\nEsta acción no se puede deshacer.");

        confirmacion.showAndWait().ifPresent(buttonType -> {
            if (buttonType == ButtonType.OK) {
                String idEquipo = seleccionado.getId();
                if (empresa.eliminarEquipo(idEquipo)) {
                    cargarEquipos();
                    actualizarEstadisticas();
                    mostrarAlerta("Éxito", "Equipo eliminado correctamente", Alert.AlertType.INFORMATION);
                } else {
                    mostrarAlerta("Error", "No se pudo eliminar el equipo. Verifique que exista en el sistema.", Alert.AlertType.ERROR);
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
