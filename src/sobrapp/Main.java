package sobrapp;

import sobrapp.dominio.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * Demostracion por consola del CU "Aceptar solicitud" con sus inclusiones.
 * Cada paso se verifica con check(); si algo falla el programa termina con codigo 1.
 */
public class Main {
    public static void main(String[] args) {
        LocalDate manana = LocalDate.now().plusDays(1);

        Donante panaderia = new Donante(1, "Panaderia La Espiga", "+56911111111",
                "espiga@correo.cl", "Concepcion", "Barros Arana 123", "Panaderia");
        Receptor olla = new Receptor(2, "Olla Comun Villa Futuro", "+56922222222",
                "olla@correo.cl", "Chiguayante", "Pasaje 4 #56", "Olla comun", true);
        Receptor comedor = new Receptor(3, "Comedor San Jose", "+56933333333",
                "comedor@correo.cl", "Concepcion", "Lincoyan 890", "Comedor", true);

        Excedente pan = new Excedente(10, "Pan amasado del dia", "Panaderia", 30, "unidades", manana);
        Excedente queques = new Excedente(11, "Queques", "Pasteleria", 5, "unidades", manana);
        panaderia.publicarExcedente(pan);
        panaderia.publicarExcedente(queques);

        Solicitud s1 = new Solicitud(100, olla);
        s1.agregarDetalle(pan, 20);
        s1.agregarDetalle(queques, 5);
        Solicitud s2 = new Solicitud(101, comedor);
        s2.agregarDetalle(queques, 3);

        // 1. Consultar solicitudes abiertas (CU incluido)
        List<String> abiertas = panaderia.consultarSolicitudesAbiertas();
        System.out.println("Solicitudes abiertas:");
        abiertas.forEach(r -> System.out.println("  " + r));
        check(abiertas.size() == 2, "deben listarse 2 solicitudes abiertas");
        check(s1.calcularCantidadTotal() == 25, "s1 pide 25 unidades en total");

        // 2-3. Seleccionar y ratificar la aceptacion
        System.out.println("Seleccionada: " + panaderia.seleccionarSolicitud(100));
        panaderia.aceptarSolicitud(100);
        check(s1.getEstado() == EstadoSolicitud.ACEPTADA, "s1 queda aceptada");
        check(pan.getCantidad() == 10, "quedan 10 panes");
        check(queques.getEstado() == EstadoExcedente.RESERVADO, "queques quedan reservados");

        // 4. Proponer horario (CU3 incluido), primero con horarios invalidos (flujo 2a)
        try {
            panaderia.proponerHorario(100, manana, LocalTime.of(18, 0), LocalTime.of(17, 0));
            check(false, "un horario invertido debe rechazarse");
        } catch (IllegalArgumentException e) {
            System.out.println("Horario rechazado: " + e.getMessage());
        }
        try {
            panaderia.proponerHorario(100, LocalDate.now(), LocalTime.of(17, 0), LocalTime.of(19, 0));
            check(false, "la fecha de hoy debe rechazarse");
        } catch (IllegalArgumentException e) {
            System.out.println("Fecha rechazada: " + e.getMessage());
        }
        OrdenRetiro orden = panaderia.proponerHorario(100, manana, LocalTime.of(17, 0), LocalTime.of(19, 0));
        System.out.println("Orden de retiro: " + orden);
        check(s1.getOrdenRetiro() == orden, "la orden queda asociada a s1");

        // Flujo alternativo: s2 ya no se puede aceptar porque los queques se reservaron
        check(panaderia.consultarSolicitudesAbiertas().size() == 1, "solo queda s2 abierta");
        try {
            panaderia.aceptarSolicitud(101);
            check(false, "s2 no debe poder aceptarse");
        } catch (IllegalStateException e) {
            System.out.println("Aceptacion rechazada: " + e.getMessage());
        }
        check(s2.estaAbierta(), "s2 sigue abierta tras el fallo");
        panaderia.rechazarSolicitud(101);
        check(s2.getEstado() == EstadoSolicitud.RECHAZADA, "s2 queda rechazada");
        check(panaderia.consultarSolicitudesAbiertas().isEmpty(), "no quedan solicitudes abiertas");

        System.out.println("OK: todas las verificaciones pasaron.");
    }

    private static void check(boolean condicion, String mensaje) {
        if (!condicion) {
            System.err.println("FALLO: " + mensaje);
            System.exit(1);
        }
    }
}
