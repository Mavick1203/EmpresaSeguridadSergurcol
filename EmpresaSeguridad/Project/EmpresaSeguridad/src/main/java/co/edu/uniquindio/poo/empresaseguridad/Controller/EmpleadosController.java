package co.edu.uniquindio.poo.empresaseguridad.Controller;

import co.edu.uniquindio.poo.empresaseguridad.model.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller de Empleados - Solo lógica de negocio
 */
public class EmpleadosController {

    private Empresa empresa;

    public EmpleadosController(Empresa empresa) {
        this.empresa = empresa;
    }

    // ============= CONSULTAS =============

    public List<Empleado> obtenerTodosEmpleados() {
        return empresa.listarTodosEmpleados();
    }

    public List<Vigilante> obtenerVigilantes() {
        return empresa.listarVigilantes();
    }

    public List<Supervisor> obtenerSupervisores() {
        return empresa.listarSupervisores();
    }

    public List<OperadorMonitoreo> obtenerOperadores() {
        return empresa.listarOperadores();
    }

    public List<Empleado> filtrarEmpleadosPorTipo(String tipo) {
        if (tipo == null || tipo.equals("TODOS")) {
            return empresa.listarTodosEmpleados();
        } else if (tipo.equals("VIGILANTE")) {
            return new ArrayList<>(empresa.listarVigilantes());
        } else if (tipo.equals("SUPERVISOR")) {
            return new ArrayList<>(empresa.listarSupervisores());
        } else if (tipo.equals("OPERADOR")) {
            return new ArrayList<>(empresa.listarOperadores());
        }
        return empresa.listarTodosEmpleados();
    }

    // ============= OPERACIONES CRUD =============

    public boolean registrarVigilante(Vigilante vigilante) {
        return empresa.registrarVigilante(vigilante);
    }

    public boolean registrarSupervisor(Supervisor supervisor) {
        return empresa.registrarSupervisor(supervisor);
    }

    public boolean registrarOperador(OperadorMonitoreo operador) {
        return empresa.registrarOperador(operador);
    }

    // ============= UTILIDADES =============

    public String obtenerTipoEmpleado(Empleado empleado) {
        if (empleado instanceof Vigilante) return "Vigilante";
        if (empleado instanceof Supervisor) return "Supervisor";
        if (empleado instanceof OperadorMonitoreo) return "Operador";
        return "Desconocido";
    }

    public String obtenerTurnoEmpleado(Empleado empleado) {
        return empleado.isDia() ? "Día" : "Noche";
    }

    public int contarEquiposAsignados(Empleado empleado) {
        return empleado.getListEquipos().size();
    }

    // ============= ESTADÍSTICAS =============

    public int contarTotalEmpleados() {
        return empresa.listarTodosEmpleados().size();
    }

    public int contarVigilantes() {
        return empresa.listarVigilantes().size();
    }

    public int contarSupervisores() {
        return empresa.listarSupervisores().size();
    }

    public int contarOperadores() {
        return empresa.listarOperadores().size();
    }

    // ============= VALIDACIONES =============

    public String validarEmpleado(String id, String nombre) {
        if (id == null || id.trim().isEmpty()) {
            return "El ID no puede estar vacío";
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            return "El nombre no puede estar vacío";
        }
        if (empresa.verificarVigilante(id) || empresa.verificarSupervisor(id) || empresa.verificarOperador(id)) {
            return "Ya existe un empleado con ese ID";
        }
        return null; // null = válido
    }
}