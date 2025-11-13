package co.edu.uniquindio.poo.empresaseguridad.Controller;

import co.edu.uniquindio.poo.empresaseguridad.model.*;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Controller de Reportes - Solo lógica de negocio
 */
public class ReportesController {

    private Empresa empresa;

    public ReportesController(Empresa empresa) {
        this.empresa = empresa;
    }

    // ============= REPORTES PRINCIPALES =============

    public String generarReporteGastosTotales() {
        return empresa.generarReporteGastos();
    }

    public String generarReporteCostosPorServicio() {
        return empresa.generarReporteCostosServicios();
    }

    public String generarInformeDotacion(Empleado empleado) {
        return empresa.generarInformeDotacion(empleado);
    }

    public String generarReporteNovedades(LocalDateTime desde, LocalDateTime hasta) {
        return empresa.generarReporteNovedades(desde, hasta);
    }

    // ============= CÁLCULOS FINANCIEROS =============

    public double calcularGastoNomina() {
        return empresa.calcularGastoNomina();
    }

    public double calcularGastoRecursos() {
        return empresa.calcularGastoRecursos();
    }

    public double calcularGastoTotal() {
        return empresa.calcularGastoTotal();
    }

    public double calcularCostoTotalServicios() {
        return empresa.calcularCostoTotalServicios();
    }

    // ============= DATOS PARA REPORTES =============

    public List<Empleado> obtenerTodosEmpleados() {
        return empresa.listarTodosEmpleados();
    }

    public List<ServicioSeguridad> obtenerServiciosActivos() {
        return empresa.obtenerServiciosPorEstado(EstadoServicio.ACTIVO);
    }

    public List<RegistroNovedad> obtenerNovedades(LocalDateTime desde, LocalDateTime hasta) {
        return empresa.obtenerNovedades(desde, hasta);
    }

    // ============= ESTADÍSTICAS PARA DASHBOARD =============

    public int contarTotalEmpleados() {
        return empresa.listarTodosEmpleados().size();
    }

    public int contarServiciosActivos() {
        return empresa.contarServiciosPorEstado(EstadoServicio.ACTIVO);
    }

    public int contarEquiposEnUso() {
        int contador = 0;

        for (Equipo equipo : empresa.getListEquipos()) {
            if (equipo.getEstadoEquipo() == EstadoEquipo.EXCELENTE ||
                    equipo.getEstadoEquipo() == EstadoEquipo.INTERMEDIO) {
                contador++;
            }
        }

        return contador;
    }

    // ============= VALIDACIONES =============

    public String validarRangoFechas(LocalDateTime desde, LocalDateTime hasta) {
        if (desde == null) {
            return "Debe seleccionar la fecha inicial";
        }

        if (hasta == null) {
            return "Debe seleccionar la fecha final";
        }

        if (desde.isAfter(hasta)) {
            return "La fecha inicial no puede ser posterior a la fecha final";
        }

        return null; // null = válido
    }
}