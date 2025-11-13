package co.edu.uniquindio.poo.empresaseguridad.Controller;

import co.edu.uniquindio.poo.empresaseguridad.model.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller de Novedades - Solo lógica de negocio
 */
public class NovedadesController {

    private Empresa empresa;

    public NovedadesController(Empresa empresa) {
        this.empresa = empresa;
    }

    // ============= REGISTRO =============

    public void registrarNovedad(RegistroNovedad novedad) {
        empresa.registrarNovedad(novedad);
    }

    public RegistroNovedad crearNovedad(String tipo, String descripcion,
                                        String responsable, String entidadAfectada) {
        return new RegistroNovedad(
                LocalDateTime.now(),
                tipo,
                descripcion,
                responsable,
                entidadAfectada
        );
    }

    // ============= CONSULTAS =============

    public List<RegistroNovedad> obtenerTodasNovedades() {
        return empresa.obtenerNovedades(
                LocalDateTime.now().minusYears(1),
                LocalDateTime.now()
        );
    }

    public List<RegistroNovedad> obtenerNovedadesPorRango(LocalDateTime desde, LocalDateTime hasta) {
        return empresa.obtenerNovedades(desde, hasta);
    }

    public List<RegistroNovedad> filtrarNovedadesPorTipo(String tipo) {
        List<RegistroNovedad> todasNovedades = obtenerTodasNovedades();
        List<RegistroNovedad> filtradas = new ArrayList<>();

        for (RegistroNovedad novedad : todasNovedades) {
            if (novedad.tipo().equalsIgnoreCase(tipo)) {
                filtradas.add(novedad);
            }
        }

        return filtradas;
    }

    // ============= ESTADÍSTICAS =============

    public int contarNovedadesPorTipo(String tipo) {
        return filtrarNovedadesPorTipo(tipo).size();
    }

    public int contarNovedadesPorRango(LocalDateTime desde, LocalDateTime hasta) {
        return obtenerNovedadesPorRango(desde, hasta).size();
    }

    // ============= VALIDACIONES =============

    public String validarNovedad(String tipo, String descripcion, String responsable) {
        if (tipo == null || tipo.trim().isEmpty()) {
            return "El tipo de novedad no puede estar vacío";
        }

        if (descripcion == null || descripcion.trim().isEmpty()) {
            return "La descripción no puede estar vacía";
        }

        if (responsable == null || responsable.trim().isEmpty()) {
            return "El responsable no puede estar vacío";
        }

        return null; // null = válido
    }
}
