package co.edu.uniquindio.poo.empresaseguridad.model;

import java.util.ArrayList;
import java.util.List;

public abstract class ServicioSeguridad implements IAgendable{
    protected String codigoContrato;
    protected String id;
    protected int tarifaMensual;
    protected  EstadoServicio estadoServicio;
    private List<Empleado> listaEmpleadosAsignados;

    public ServicioSeguridad(String codigoContrato, String id, int tarifaMensual, EstadoServicio estadoServicio) {

        this.codigoContrato = codigoContrato;
        this.id = id;
        this.tarifaMensual = tarifaMensual;
        this.estadoServicio = estadoServicio;
        this.listaEmpleadosAsignados = new ArrayList<Empleado>();

    }

    //----------------------------getters y setters------------------------------------------------------------


    public String getCodigoContrato() {
        return codigoContrato;
    }

    public void setCodigoContrato(String codigoContrato) {
        this.codigoContrato = codigoContrato;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getTarifaMensual() {
        return tarifaMensual;
    }

    public void setTarifaMensual(int tarifaMensual) {
        this.tarifaMensual = tarifaMensual;
    }

    public EstadoServicio getEstadoServicio() {
        return estadoServicio;
    }

    public void setEstadoServicio(EstadoServicio estadoServicio) {
        this.estadoServicio = estadoServicio;
    }

    public int calcularCostoMensual(){
        return 0;
    }

    public List<Empleado> getListaEmpleadosAsignados() {
        return listaEmpleadosAsignados;
    }

    public void setListaEmpleadosAsignados(List<Empleado> listaEmpleadosAsignados) {
        this.listaEmpleadosAsignados = listaEmpleadosAsignados;
    }
}
