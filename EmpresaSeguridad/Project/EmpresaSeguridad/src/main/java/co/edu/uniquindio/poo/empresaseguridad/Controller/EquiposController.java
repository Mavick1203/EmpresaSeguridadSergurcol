package co.edu.uniquindio.poo.empresaseguridad.Controller;

import co.edu.uniquindio.poo.empresaseguridad.model.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller de Equipos - Solo lógica de negocio
 */
public class EquiposController {

    private Empresa empresa;

    public EquiposController(Empresa empresa) {
        this.empresa = empresa;
    }

    // ============= CONSULTAS =============

    public List<Equipo> obtenerTodosEquipos() {
        return empresa.getListEquipos();
    }

    public List<Equipo> filtrarEquiposPorEstado(EstadoEquipo estado) {
        List<Equipo> equiposFiltrados = new ArrayList<>();

        for (Equipo equipo : empresa.getListEquipos()) {
            if (equipo.getEstadoEquipo() == estado) {
                equiposFiltrados.add(equipo);
            }
        }

        return equiposFiltrados;
    }

    public List<Equipo> filtrarEquiposPorTipo(TipoEquipo tipo) {
        List<Equipo> equiposFiltrados = new ArrayList<>();

        for (Equipo equipo : empresa.getListEquipos()) {
            if (equipo.getTipoEquipo() == tipo) {
                equiposFiltrados.add(equipo);
            }
        }

        return equiposFiltrados;
    }

    // ============= OPERACIONES CRUD =============

    public boolean agregarEquipo(Equipo equipo) {
        return empresa.agregarEquipo(equipo);
    }

    public boolean eliminarEquipo(String id) {
        return empresa.eliminarEquipo(id);
    }

    // ============= ASIGNACIÓN =============

    public boolean asignarEquipoAEmpleado(Equipo equipo, Empleado empleado) {
        if (equipo == null || empleado == null) {
            return false;
        }

        if (!empleado.getListEquipos().contains(equipo)) {
            empleado.getListEquipos().add(equipo);
            return true;
        }

        return false;
    }

    public boolean retirarEquipoDeEmpleado(Equipo equipo, Empleado empleado) {
        if (equipo == null || empleado == null) {
            return false;
        }

        return empleado.getListEquipos().remove(equipo);
    }

    // ============= CÁLCULOS =============

    public double calcularValorTotalEquipos() {
        double total = 0;

        for (Equipo equipo : empresa.getListEquipos()) {
            try {
                total += Double.parseDouble(equipo.getValorReposicion());
            } catch (NumberFormatException e) {
                // Ignorar si no es numérico
            }
        }

        return total;
    }

    public double calcularValorEquiposPorEstado(EstadoEquipo estado) {
        double total = 0;

        for (Equipo equipo : empresa.getListEquipos()) {
            if (equipo.getEstadoEquipo() == estado) {
                try {
                    total += Double.parseDouble(equipo.getValorReposicion());
                } catch (NumberFormatException e) {
                    // Ignorar
                }
            }
        }

        return total;
    }

    // ============= ESTADÍSTICAS =============

    public int contarTotalEquipos() {
        return empresa.getListEquipos().size();
    }

    public int contarEquiposPorEstado(EstadoEquipo estado) {
        int contador = 0;

        for (Equipo equipo : empresa.getListEquipos()) {
            if (equipo.getEstadoEquipo() == estado) {
                contador++;
            }
        }

        return contador;
    }

    public int contarEquiposPorTipo(TipoEquipo tipo) {
        int contador = 0;

        for (Equipo equipo : empresa.getListEquipos()) {
            if (equipo.getTipoEquipo() == tipo) {
                contador++;
            }
        }

        return contador;
    }

    // ============= VALIDACIONES =============

    public String validarEquipo(String id, String valorReposicion) {
        if (id == null || id.trim().isEmpty()) {
            return "El ID no puede estar vacío";
        }

        if (empresa.verificarEquipo(id)) {
            return "Ya existe un equipo con ese ID";
        }

        if (valorReposicion == null || valorReposicion.trim().isEmpty()) {
            return "El valor de reposición no puede estar vacío";
        }

        try {
            double valor = Double.parseDouble(valorReposicion);
            if (valor <= 0) {
                return "El valor debe ser mayor a 0";
            }
        } catch (NumberFormatException e) {
            return "El valor de reposición debe ser numérico";
        }

        return null; // null = válido
    }
}