package co.edu.uniquindio.poo.empresaseguridad.Controller;

import co.edu.uniquindio.poo.empresaseguridad.model.*;
import java.util.List;

/**
 * Controller de Asignaciones - Solo lógica de negocio
 */
public class AsignacionesController {

    private Empresa empresa;

    public AsignacionesController(Empresa empresa) {
        this.empresa = empresa;
    }

    // ============= ASIGNACIÓN DE PERSONAL =============

    public boolean asignarPersonalAServicio(ServicioSeguridad servicio, Empleado empleado) {
        return empresa.asignarPersonalAServicio(servicio, empleado);
    }

    public boolean desasignarPersonalDeServicio(ServicioSeguridad servicio, Empleado empleado) {
        if (servicio == null || empleado == null) {
            return false;
        }

        return servicio.getListaEmpleadosAsignados().remove(empleado);
    }

    // ============= CONSULTAS =============

    public List<ServicioSeguridad> obtenerServiciosActivos() {
        return empresa.obtenerServiciosPorEstado(EstadoServicio.ACTIVO);
    }

    public List<Empleado> obtenerEmpleadosDisponibles() {
        return empresa.listarTodosEmpleados();
    }

    public List<Empleado> obtenerPersonalAsignado(ServicioSeguridad servicio) {
        return servicio.getListaEmpleadosAsignados();
    }

    // ============= VALIDACIONES =============

    public String validarAsignacion(ServicioSeguridad servicio, Empleado empleado) {
        if (servicio == null) {
            return "Debe seleccionar un servicio";
        }

        if (empleado == null) {
            return "Debe seleccionar un empleado";
        }

        if (servicio.getEstadoServicio() != EstadoServicio.ACTIVO) {
            return "El servicio no está activo";
        }

        if (servicio.getListaEmpleadosAsignados().contains(empleado)) {
            return "El empleado ya está asignado a este servicio";
        }

        return null; // null = válido
    }

    // ============= INFORMACIÓN =============

    public String obtenerDetallesAsignacion(ServicioSeguridad servicio) {
        StringBuilder detalles = new StringBuilder();

        detalles.append("SERVICIO: ").append(servicio.getCodigoContrato()).append("\n");
        detalles.append("Cliente: ").append(servicio.getId()).append("\n");
        detalles.append("Estado: ").append(servicio.getEstadoServicio()).append("\n");
        detalles.append("\nPERSONAL ASIGNADO (").append(servicio.getListaEmpleadosAsignados().size()).append("):\n");

        if (servicio.getListaEmpleadosAsignados().isEmpty()) {
            detalles.append("  - Sin personal asignado\n");
        } else {
            for (Empleado emp : servicio.getListaEmpleadosAsignados()) {
                String tipo = "";
                if (emp instanceof Vigilante) tipo = "Vigilante";
                else if (emp instanceof Supervisor) tipo = "Supervisor";
                else if (emp instanceof OperadorMonitoreo) tipo = "Operador";

                detalles.append("  - ").append(emp.getNombre())
                        .append(" (").append(emp.getId()).append(")")
                        .append(" - ").append(tipo).append("\n");
            }
        }

        return detalles.toString();
    }

    // ============= ESTADÍSTICAS =============

    public int contarPersonalAsignadoTotal() {
        int total = 0;

        for (ServicioSeguridad servicio : empresa.getListServiciosSeguridad()) {
            if (servicio.getEstadoServicio() == EstadoServicio.ACTIVO) {
                total += servicio.getListaEmpleadosAsignados().size();
            }
        }

        return total;
    }

    public int contarServiciosSinPersonal() {
        int contador = 0;

        for (ServicioSeguridad servicio : empresa.getListServiciosSeguridad()) {
            if (servicio.getEstadoServicio() == EstadoServicio.ACTIVO &&
                    servicio.getListaEmpleadosAsignados().isEmpty()) {
                contador++;
            }
        }

        return contador;
    }
}