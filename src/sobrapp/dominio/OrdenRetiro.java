package sobrapp.dominio;

import java.time.LocalDate;
import java.time.LocalTime;

/** Fecha y franja horaria acordadas para retirar una donacion en el local del Donante. */
public class OrdenRetiro {
    private final LocalDate fechaRetiro;
    private final LocalTime horaInicio;
    private final LocalTime horaFin;
    private EstadoOrdenRetiro estado = EstadoOrdenRetiro.PROGRAMADA;

    OrdenRetiro(LocalDate fechaRetiro, LocalTime horaInicio, LocalTime horaFin) {
        // Flujo alternativo 2a de CU3 Proponer horario recoleccion
        if (!fechaRetiro.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de retiro debe ser posterior a la actual");
        }
        if (!horaInicio.isBefore(horaFin)) {
            throw new IllegalArgumentException("La hora de inicio debe ser anterior a la hora de fin");
        }
        this.fechaRetiro = fechaRetiro;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
    }

    public EstadoOrdenRetiro getEstado() { return estado; }

    @Override
    public String toString() {
        return fechaRetiro + " entre " + horaInicio + " y " + horaFin + " (" + estado + ")";
    }
}
