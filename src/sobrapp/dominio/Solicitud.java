package sobrapp.dominio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/** Solicitud de donacion registrada por un Receptor verificado. */
public class Solicitud {
    private final int idSolicitud;
    private final LocalDate fechaSolicitud;
    private EstadoSolicitud estado = EstadoSolicitud.PENDIENTE;
    private final Receptor receptor;                                       // Solicitud * -> 1 Receptor
    private final List<DetalleSolicitud> detalles = new ArrayList<>();     // Solicitud 1 -> 1..* DetalleSolicitud
    private OrdenRetiro ordenRetiro;                                       // Solicitud 1 <>-> 0..1 OrdenRetiro

    public Solicitud(int idSolicitud, Receptor receptor) {
        if (!receptor.isVerificado()) {
            throw new IllegalArgumentException("Solo un Receptor verificado puede solicitar donaciones");
        }
        this.idSolicitud = idSolicitud;
        this.receptor = receptor;
        this.fechaSolicitud = LocalDate.now();
    }

    public void agregarDetalle(Excedente excedente, int cantidadSolicitada) {
        detalles.add(new DetalleSolicitud(this, excedente, cantidadSolicitada));
    }

    public boolean estaAbierta() {
        return estado == EstadoSolicitud.PENDIENTE;
    }

    /** Ratifica la solicitud: todos los excedentes deben seguir disponibles (flujo 6a de CU1 si no). */
    public void aceptar() {
        if (!estaAbierta()) throw new IllegalStateException("La solicitud " + idSolicitud + " no esta abierta");
        if (detalles.isEmpty()) throw new IllegalStateException("La solicitud " + idSolicitud + " no tiene detalles");
        for (DetalleSolicitud d : detalles) {
            if (!d.esSatisfacible()) {
                throw new IllegalStateException("El excedente "
                        + d.getExcedente().getDescripcion() + " ya fue asignado o retirado");
            }
        }
        for (DetalleSolicitud d : detalles) d.reservar();
        estado = EstadoSolicitud.ACEPTADA;
    }

    public void rechazar() {
        if (!estaAbierta()) throw new IllegalStateException("La solicitud " + idSolicitud + " no esta abierta");
        estado = EstadoSolicitud.RECHAZADA;
    }

    /** Crea la orden de retiro con el horario propuesto por el Donante (CU Proponer horario recoleccion). */
    public OrdenRetiro crearOrdenRetiro(LocalDate fecha, LocalTime horaInicio, LocalTime horaFin) {
        if (estado != EstadoSolicitud.ACEPTADA) {
            throw new IllegalStateException("Solo una solicitud aceptada puede tener orden de retiro");
        }
        if (ordenRetiro != null) throw new IllegalStateException("La solicitud ya tiene orden de retiro");
        ordenRetiro = new OrdenRetiro(fecha, horaInicio, horaFin);
        return ordenRetiro;
    }

    /** Total de unidades pedidas, sumando todos los detalles. */
    public int calcularCantidadTotal() {
        int total = 0;
        for (DetalleSolicitud d : detalles) total += d.getCantidadSolicitada();
        return total;
    }

    /** Linea resumen que ve el Donante al consultar sus solicitudes abiertas. */
    public String getResumen() {
        return "#" + idSolicitud + " | " + receptor.getNombre() + " | " + fechaSolicitud
                + " | " + detalles.size() + " excedente(s), " + calcularCantidadTotal() + " unidades";
    }

    public int getIdSolicitud() { return idSolicitud; }
    public EstadoSolicitud getEstado() { return estado; }
    public OrdenRetiro getOrdenRetiro() { return ordenRetiro; }
}
