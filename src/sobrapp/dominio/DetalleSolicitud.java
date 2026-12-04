package sobrapp.dominio;

/** Clase de asociacion Solicitud-Excedente: cuanto se pide de cada excedente. */
public class DetalleSolicitud {
    private final int cantidadSolicitada;
    private final Solicitud solicitud;
    private final Excedente excedente;

    DetalleSolicitud(Solicitud solicitud, Excedente excedente, int cantidadSolicitada) {
        if (cantidadSolicitada <= 0) throw new IllegalArgumentException("La cantidad solicitada debe ser positiva");
        this.solicitud = solicitud;
        this.excedente = excedente;
        this.cantidadSolicitada = cantidadSolicitada;
        excedente.agregarDetalle(this);
    }

    public boolean esSatisfacible() {
        return excedente.hayDisponible(cantidadSolicitada);
    }

    public void reservar() {
        excedente.reservar(cantidadSolicitada);
    }

    public int getCantidadSolicitada() { return cantidadSolicitada; }
    public Solicitud getSolicitud() { return solicitud; }
    public Excedente getExcedente() { return excedente; }
}
