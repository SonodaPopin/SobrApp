package sobrapp.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Local que publica excedentes (feria, panaderia, restaurante, almacen).
 * Recibe directamente las operaciones de sistema de "Aceptar solicitud" y sus casos incluidos;
 * la solicitud sobre la que se opera llega como parametro (idSolicitud).
 */
public class Donante extends Usuario {
    private final String tipo;
    private final List<Excedente> excedentes = new ArrayList<>(); // Donante 1 -> 0..* Excedente

    public Donante(int idUsuario, String nombre, String telefono, String correo,
                   String comuna, String direccion, String tipo) {
        super(idUsuario, nombre, telefono, correo, comuna, direccion);
        this.tipo = tipo;
    }

    public void publicarExcedente(Excedente excedente) {
        excedentes.add(excedente);
    }

    /** CU2 Consultar solicitudes abiertas: un resumen por solicitud pendiente. */
    public List<String> consultarSolicitudesAbiertas() {
        List<String> resumenes = new ArrayList<>();
        for (Solicitud s : getSolicitudesAbiertas()) resumenes.add(s.getResumen());
        return resumenes;
    }

    /** Solicitudes abiertas sobre cualquiera de sus excedentes, sin repetir. */
    public List<Solicitud> getSolicitudesAbiertas() {
        List<Solicitud> abiertas = new ArrayList<>();
        for (Excedente e : excedentes) {
            for (Solicitud s : e.getSolicitudesAbiertas()) {
                if (!abiertas.contains(s)) abiertas.add(s);
            }
        }
        return abiertas;
    }

    public String seleccionarSolicitud(int idSolicitud) {
        return buscarSolicitud(idSolicitud).getResumen();
    }

    public void aceptarSolicitud(int idSolicitud) {
        buscarSolicitud(idSolicitud).aceptar();
    }

    public void rechazarSolicitud(int idSolicitud) {
        buscarSolicitud(idSolicitud).rechazar();
    }

    /** CU3 Proponer horario recoleccion. */
    public OrdenRetiro proponerHorario(int idSolicitud, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin) {
        return buscarSolicitud(idSolicitud).crearOrdenRetiro(fecha, horaInicio, horaFin);
    }

    /** Busca entre las solicitudes de sus excedentes; el estado lo valida la propia Solicitud. */
    public Solicitud buscarSolicitud(int idSolicitud) {
        for (Excedente e : excedentes) {
            Solicitud s = e.buscarSolicitud(idSolicitud);
            if (s != null) return s;
        }
        throw new IllegalArgumentException("No existe una solicitud con id " + idSolicitud
                + " sobre los excedentes del Donante");
    }
}
