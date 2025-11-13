package co.edu.uniquindio.poo.empresaseguridad.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Empresa {

    private String nombre, nit;
    private List<AgendaItem> listItems;
    private List<Empleado> listEmpleados;
    private List<ServicioSeguridad> listServiciosSeguridad;
    private List<Equipo> listEquipos;
    private List<RegistroNovedad> listNovedades;

    public Empresa(String nombre, String nit) {
        this.nombre = nombre;
        this.nit = nit;
        this.listItems = new ArrayList<>();
        this.listEmpleados = new ArrayList<>();
        this.listServiciosSeguridad = new ArrayList<>();
        this.listEquipos = new ArrayList<>();
        this.listNovedades = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public List<AgendaItem> getListItems() {
        return listItems;
    }

    public void setListItems(List<AgendaItem> listItems) {
        this.listItems = listItems;
    }

    public List<Empleado> getListEmpleados() {
        return listEmpleados;
    }

    public void setListEmpleados(List<Empleado> listEmpleados) {
        this.listEmpleados = listEmpleados;
    }

    public List<ServicioSeguridad> getListServiciosSeguridad() {
        return listServiciosSeguridad;
    }

    public void setListServiciosSeguridad(List<ServicioSeguridad> listServiciosSeguridad) {
        this.listServiciosSeguridad = listServiciosSeguridad;
    }

    public List<Equipo> getListEquipos() {
        return listEquipos;
    }

    public void setListEquipos(List<Equipo> listEquipos) {
        this.listEquipos = listEquipos;
    }
    //--------------------------------------------- SERVICIO --------------------------------------------------------

    public boolean agregarServicio(ServicioSeguridad servicio) {
        boolean centinela = false;
        if (!verificarServicio(servicio.getCodigoContrato())) {
            listServiciosSeguridad.add(servicio);
            centinela = true;
        }
        return centinela;
    }

    public boolean verificarServicio(String codigoContrato) {
        boolean centinela = false;
        for (ServicioSeguridad servicio : listServiciosSeguridad) {
            if (servicio.getCodigoContrato().equals(codigoContrato)) {
                centinela = true;
                break;
            }
        }
        return centinela;
    }

    public boolean eliminarServicio(String codigoContrato) {
        boolean centinela = false;
        for (ServicioSeguridad servicio : listServiciosSeguridad) {
            if (servicio.getCodigoContrato().equals(codigoContrato)) {
                listServiciosSeguridad.remove(servicio);
                centinela = true;
                break;
            }
        }
        return centinela;
    }

    //--------------------------------------------- EQUIPO --------------------------------------------------------

    public boolean agregarEquipo(Equipo equipo) {
        boolean centinela = false;
        if (!verificarEquipo(equipo.getId())) {
            listEquipos.add(equipo);
            centinela = true;
        }
        return centinela;
    }

    public boolean verificarEquipo(String id) {
        boolean centinela = false;
        for (Equipo equipo : listEquipos) {
            if (equipo.getId().equals(id)) {
                centinela = true;
            }
        }
        return centinela;
    }


    public boolean eliminarEquipo(String id){
        boolean centinela = false;
        for (Equipo equipo: listEquipos) {
            if (equipo.getId().equals(id)) {
                // CORREGIDO: debe eliminar de listConsultas, NO de listMascotas
                listEquipos.remove(equipo);
                centinela = true;
                break;
            }
        }
        return centinela;
    }

    public void calcularValorTotalEquipos(){

    }

    //---------------------------------------------------------- REGISTRO DE EMPLEADOS -------------------------------------------------------



    public boolean registrarVigilante(Empleado vigilante) {
        boolean centinela = false;
        if (!verificarVigilante(vigilante.getId())) {
            listEmpleados.add(vigilante);
            centinela = true;
        }
        return centinela;
    }

    public boolean verificarVigilante(String id) {
        boolean centinela = false;
        for (Empleado vigilante : listEmpleados) {
            if (vigilante.getId().equals(id)) {
                centinela = true;
            }
        }
        return centinela;
    }

    public boolean registrarSupervisor(Empleado supervisor) {
        boolean centinela = false;
        if (!verificarSupervisor(supervisor.getId())) {
            listEmpleados.add(supervisor);
            centinela = true;
        }
        return centinela;
    }

    public boolean verificarSupervisor(String id) {
        boolean centinela = false;
        for (Empleado supervisor : listEmpleados) {
            if (supervisor.getId().equals(id)) {
                centinela = true;
            }
        }
        return centinela;
    }

    public boolean registrarOperador (Empleado operador) {
        boolean centinela = false;
        if (!verificarOperador(operador.getId())) {
            listEmpleados.add(operador);
            centinela = true;
        }
        return centinela;
    }

    public boolean verificarOperador(String id) {
        boolean centinela = false;
        for (Empleado operador : listEmpleados) {
            if (operador.getId().equals(id)) {
                centinela = true;
            }
        }
        return centinela;
    }

    //-----------------------------------------------------------------------------------------------------------------

    public List<Vigilante> listarVigilantes() {
        List<Vigilante> vigilantes = new ArrayList<>();

        for (Empleado empleado : listEmpleados) {
            if (empleado instanceof Vigilante) {
                vigilantes.add((Vigilante) empleado);
            }
        }

        return vigilantes;
    }

    public List<OperadorMonitoreo> listarOperadores() {
        List<OperadorMonitoreo> operadores = new ArrayList<>();

        for (Empleado empleado : listEmpleados) {
            if (empleado instanceof OperadorMonitoreo) {
                operadores.add((OperadorMonitoreo) empleado);
            }
        }

        return operadores;
    }

    public List<Supervisor> listarSupervisores() {
        List<Supervisor> supervisores = new ArrayList<>();

        for (Empleado empleado : listEmpleados) {
            if (empleado instanceof Supervisor) {
                supervisores.add((Supervisor) empleado);
            }
        }

        return supervisores;
    }

    public List<Empleado> listarTodosEmpleados() {
        return new ArrayList<>(listEmpleados);
    }

    public boolean eliminarEmpleado(String id) {
        boolean centinela = false;
        for (Empleado empleado : listEmpleados) {
            if (empleado.getId().equals(id)) {
                listEmpleados.remove(empleado);
                centinela = true;
                break;
            }
        }
        return centinela;
    }

    //------------------------------------------------------------------------------------------------------------------------------

    public boolean asignarPersonalAServicio(ServicioSeguridad servicio, Empleado empleado) {
        // Validar que el servicio esté activo
        if (servicio.getEstadoServicio() != EstadoServicio.ACTIVO) {
            return false;
        }

        // Validar que el empleado no esté ya asignado a este servicio
        if (servicio.getListaEmpleadosAsignados().contains(empleado)) {
            return false;
        }

        // Asignar empleado al servicio
        servicio.getListaEmpleadosAsignados().add(empleado);

        // Registrar la novedad de asignación
        RegistroNovedad novedad = new RegistroNovedad(
                LocalDateTime.now(),
                "ASIGNACION_PERSONAL",
                "Empleado " + empleado.getNombre() + " asignado al servicio " + servicio.getCodigoContrato(),
                empleado.getId(),
                servicio.getCodigoContrato()
        );
        registrarNovedad(novedad);

        return true;
    }
    public double calcularCostoTotalServicios() {
        double costoTotal = 0;

        for (ServicioSeguridad servicio : listServiciosSeguridad) {
            if (servicio.getEstadoServicio() == EstadoServicio.ACTIVO) {
                costoTotal += servicio.calcularCostoMensual();
            }
        }

        return costoTotal;
    }
    public double calcularGastoNomina() {
        double gastoNomina = 0;

        for (Empleado empleado : listEmpleados) {
            gastoNomina += empleado.calcularSalarioTotal();
        }

        return gastoNomina;
    }
    public double calcularGastoRecursos() {
        double gastoRecursos = 0;

        for (Equipo equipo : listEquipos) {
            if (equipo.getEstadoEquipo() == EstadoEquipo.EXCELENTE ||
                    equipo.getEstadoEquipo() == EstadoEquipo.INTERMEDIO) {
                try {
                    gastoRecursos += Double.parseDouble(equipo.getValorReposicion());
                } catch (NumberFormatException e) {
                    // Manejar error si valorReposicion no es numérico
                }
            }
        }

        return gastoRecursos;
    }

    public String generarInformeDotacion(Empleado empleado) {
        StringBuilder informe = new StringBuilder();

        informe.append("═══════════════════════════════════════════════\n");
        informe.append("       INFORME DE DOTACIÓN DE EMPLEADO\n");
        informe.append("═══════════════════════════════════════════════\n\n");

        // Datos del empleado
        informe.append("EMPLEADO: ").append(empleado.getNombre()).append("\n");
        informe.append("ID: ").append(empleado.getId()).append("\n");
        informe.append("CARGO: ");

        if (empleado instanceof Vigilante) {
            informe.append("Vigilante\n");
        } else if (empleado instanceof Supervisor) {
            informe.append("Supervisor\n");
            informe.append("BONO COORDINACIÓN: $").append(
                    String.format("%,d", ((Supervisor) empleado).getBonoCoordinacion())).append("\n");
        } else if (empleado instanceof OperadorMonitoreo) {
            informe.append("Operador de Monitoreo\n");
            informe.append("ZONAS MONITOREADAS: ").append(
                    ((OperadorMonitoreo) empleado).getNumZonas()).append("\n");
        }

        informe.append("TURNO: ").append(empleado.isDia() ? "Día" : "Noche").append("\n");
        informe.append("SALARIO BASE: $").append(String.format("%,d", empleado.getSalarioBase())).append("\n");

        informe.append("\n───────────────────────────────────────────────\n");
        informe.append("EQUIPOS ASIGNADOS:\n");
        informe.append("───────────────────────────────────────────────\n");

        if (empleado.getListEquipos().isEmpty()) {
            informe.append("No tiene equipos asignados\n");
        } else {
            double valorTotal = 0;
            int contador = 1;

            for (Equipo equipo : empleado.getListEquipos()) {
                informe.append("\n").append(contador).append(". ").append(equipo.getTipoEquipo()).append("\n");
                informe.append("   Código: ").append(equipo.getId()).append("\n");
                informe.append("   Estado: ").append(equipo.getEstadoEquipo()).append("\n");
                informe.append("   Valor: $").append(equipo.getValorReposicion()).append("\n");

                try {
                    valorTotal += Double.parseDouble(equipo.getValorReposicion());
                } catch (NumberFormatException e) {
                    // Ignorar si no es numérico
                }
                contador++;
            }

            informe.append("\n───────────────────────────────────────────────\n");
            informe.append("TOTAL EQUIPOS: ").append(empleado.getListEquipos().size()).append("\n");
            informe.append("VALOR TOTAL EN DOTACIÓN: $").append(String.format("%,.2f", valorTotal)).append("\n");
        }

        informe.append("\n───────────────────────────────────────────────\n");
        informe.append("Fecha: ").append(java.time.LocalDateTime.now().format(
                java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))).append("\n");

        return informe.toString();
    }

    public String generarReporteGastos() {
        StringBuilder reporte = new StringBuilder();

        reporte.append("═══════════════════════════════════════════════\n");
        reporte.append("          REPORTE DE GASTOS TOTALES\n");
        reporte.append("═══════════════════════════════════════════════\n\n");

        // Nómina
        double gastoNomina = 0;
        reporte.append("NÓMINA DE EMPLEADOS:\n");
        reporte.append("───────────────────────────────────────────────\n");

        for (Empleado empleado : listEmpleados) {
            int salario = empleado.calcularSalarioTotal();
            gastoNomina += salario;

            String cargo = "";
            if (empleado instanceof Vigilante) cargo = "Vigilante";
            else if (empleado instanceof Supervisor) cargo = "Supervisor";
            else if (empleado instanceof OperadorMonitoreo) cargo = "Operador";

            reporte.append(String.format("%-25s %-15s $%,15d\n",
                    empleado.getNombre(),
                    cargo,
                    salario));
        }

        reporte.append("───────────────────────────────────────────────\n");
        reporte.append(String.format("SUBTOTAL NÓMINA: $%,.2f\n\n", gastoNomina));

        // Recursos
        double gastoRecursos = calcularGastoRecursos();
        reporte.append("RECURSOS EN USO:\n");
        reporte.append("───────────────────────────────────────────────\n");
        reporte.append(String.format("Valor total en equipos: $%,.2f\n", gastoRecursos));

        // Total
        double gastoTotal = gastoNomina + gastoRecursos;
        reporte.append("\n═══════════════════════════════════════════════\n");
        reporte.append(String.format("GASTO TOTAL EMPRESA: $%,.2f\n", gastoTotal));
        reporte.append("═══════════════════════════════════════════════\n");

        return reporte.toString();
    }
    public String generarReporteCostosServicios() {
        StringBuilder reporte = new StringBuilder();

        reporte.append("═══════════════════════════════════════════════\n");
        reporte.append("      REPORTE DE COSTOS POR SERVICIO\n");
        reporte.append("═══════════════════════════════════════════════\n\n");

        double costoTotal = 0;
        int serviciosActivos = 0;

        for (ServicioSeguridad servicio : listServiciosSeguridad) {
            if (servicio.getEstadoServicio() == EstadoServicio.ACTIVO) {
                serviciosActivos++;
                int costo = servicio.calcularCostoMensual();
                costoTotal += costo;

                String tipoServicio = "";
                if (servicio instanceof CustodiaFija) {
                    tipoServicio = "Custodia Fija";
                } else if (servicio instanceof PatrullajeMovil) {
                    tipoServicio = "Patrullaje Móvil";
                } else if (servicio instanceof MonitoreoRemoto) {
                    tipoServicio = "Monitoreo Remoto";
                }

                reporte.append("Código: ").append(servicio.getCodigoContrato()).append("\n");
                reporte.append("Cliente: ").append(servicio.getId()).append("\n");
                reporte.append("Tipo: ").append(tipoServicio).append("\n");
                reporte.append("Estado: ").append(servicio.getEstadoServicio()).append("\n");
                reporte.append("Personal asignado: ").append(servicio.getListaEmpleadosAsignados().size()).append("\n");
                reporte.append("Costo mensual: $").append(String.format("%,d", costo)).append("\n");
                reporte.append("───────────────────────────────────────────────\n");
            }
        }

        reporte.append("\nServicios activos: ").append(serviciosActivos).append("\n");
        reporte.append("COSTO TOTAL MENSUAL: $").append(String.format("%,.2f", costoTotal)).append("\n");

        return reporte.toString();
    }



    public double calcularGastoTotal() {
        return calcularGastoNomina() + calcularGastoRecursos();
    }
    public void registrarNovedad(RegistroNovedad registroNovedad) {
        if (registroNovedad != null && listNovedades != null) {
            listNovedades.add(registroNovedad);
        }
    }

    public List<RegistroNovedad> obtenerNovedades(LocalDateTime desde, LocalDateTime hasta) {
        List<RegistroNovedad> novedadesFiltradas = new ArrayList<>();

        if (listNovedades == null) {
            return novedadesFiltradas;
        }

        for (RegistroNovedad novedad : listNovedades) {
            if (novedad.fechaHora() != null) {
                if ((novedad.fechaHora().isAfter(desde) || novedad.fechaHora().isEqual(desde)) &&
                    (novedad.fechaHora().isBefore(hasta) || novedad.fechaHora().isEqual(hasta))) {
                    novedadesFiltradas.add(novedad);
                }
            }
        }

        return novedadesFiltradas;
    }
    public String generarReporteNovedades(LocalDateTime desde, LocalDateTime hasta) {
        StringBuilder reporte = new StringBuilder();

        reporte.append("═══════════════════════════════════════════════\n");
        reporte.append("            REPORTE DE NOVEDADES\n");
        reporte.append("═══════════════════════════════════════════════\n\n");

        reporte.append("Período: ").append(desde.format(
                        java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")))
                .append(" - ").append(hasta.format(
                        java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")))
                .append("\n\n");

        List<RegistroNovedad> novedades = obtenerNovedades(desde, hasta);
        reporte.append("Total de novedades: ").append(novedades.size()).append("\n\n");
        reporte.append("───────────────────────────────────────────────\n");

        if (novedades.isEmpty()) {
            reporte.append("No hay novedades registradas en este período\n");
        } else {
            for (RegistroNovedad novedad : novedades) {
                reporte.append("\nFecha: ").append(novedad.fechaHora().format(
                        java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))).append("\n");
                reporte.append("Tipo: ").append(novedad.tipo()).append("\n");
                reporte.append("Descripción: ").append(novedad.descripcion()).append("\n");
                reporte.append("Responsable: ").append(novedad.responsable()).append("\n");
                reporte.append("Entidad: ").append(novedad.entidadAfectada()).append("\n");
                reporte.append("───────────────────────────────────────────────\n");
            }
        }

        return reporte.toString();
    }
    public List<ServicioSeguridad> obtenerServiciosPorEstado(EstadoServicio estado) {
        List<ServicioSeguridad> serviciosFiltrados = new ArrayList<>();

        for (ServicioSeguridad servicio : listServiciosSeguridad) {
            if (servicio.getEstadoServicio() == estado) {
                serviciosFiltrados.add(servicio);
            }
        }

        return serviciosFiltrados;
    }
    public int contarServiciosPorEstado(EstadoServicio estado) {
        int contador = 0;

        for (ServicioSeguridad servicio : listServiciosSeguridad) {
            if (servicio.getEstadoServicio() == estado) {
                contador++;
            }
        }

        return contador;
    }


}
