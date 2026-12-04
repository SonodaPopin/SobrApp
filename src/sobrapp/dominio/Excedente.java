package sobrapp.dominio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Excedente de alimentos publicado por un Donante. */
public class Excedente {
    private final int idExcedente;
    private final String descripcion;
    private final String tipoAlimento;
    private int cantidad;
    private final String unidadMedida;
    private final LocalDate fechaVencimiento;
    private EstadoExcedente estado = EstadoExcedente.DISPONIBLE;
    private final List<DetalleSolicitud> detalles = new ArrayList<>(); // Excedente 1 -> 0..* DetalleSolicitud

    public Excedente(int idExcedente, String descripcion, String tipoAlimento, int cantidad,
                     String unidadMedida, LocalDate fechaVencimiento) {
        if (cantidad <= 0) throw new IllegalArgumentException("La cantidad debe ser positiva");
        this.idExcedente = idExcedente;
        this.descripcion = descripcion;
        this.tipoAlimento = tipoAlimento;
        this.cantidad = cantidad;
        this.unidadMedida = unidadMedida;
        this.fechaVencimiento = fechaVencimiento;
    }

    /** Hay al menos {@code cantidadPedida} unidades disponibles y el excedente no esta vencido. */
    public boolean hayDisponible(int cantidadPedida) {
        return estado == EstadoExcedente.DISPONIBLE
                && !fechaVencimiento.isBefore(LocalDate.now())
                && cantidad >= cantidadPedida;
    }

    /** Descuenta lo comprometido en una solicitud aceptada. */
    public void reservar(int cantidadReservada) {
        if (!hayDisponible(cantidadReservada)) {
            throw new IllegalStateException("El excedente " + descripcion + " ya no esta disponible");
        }
        cantidad -= cantidadReservada;
        if (cantidad == 0) estado = EstadoExcedente.RESERVADO;
    }

    void agregarDetalle(DetalleSolicitud detalle) {
        detalles.add(detalle);
    }

    public List<Solicitud> getSolicitudesAbiertas() {
        List<Solicitud> abiertas = new ArrayList<>();
        for (DetalleSolicitud d : detalles) {
            Solicitud s = d.getSolicitud();
            if (s.estaAbierta()) abiertas.add(s);
        }
        return abiertas;
    }

    /** Solicitud con ese id que pide este excedente, en cualquier estado; null si no hay. */
    public Solicitud buscarSolicitud(int idSolicitud) {
        for (DetalleSolicitud d : detalles) {
            Solicitud s = d.getSolicitud();
            if (s.getIdSolicitud() == idSolicitud) return s;
        }
        return null;
    }

    public String getDescripcion() { return descripcion; }
    public int getCantidad() { return cantidad; }
    public EstadoExcedente getEstado() { return estado; }
}
