package sobrapp.dominio;

/** Usuario registrado en SobrApp. Generaliza a Donante y Receptor. */
public abstract class Usuario {
    private final int idUsuario;
    private final String nombre;
    private final String telefono;
    private final String correo;
    private final String comuna;
    private final String direccion;

    protected Usuario(int idUsuario, String nombre, String telefono, String correo,
                      String comuna, String direccion) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.comuna = comuna;
        this.direccion = direccion;
    }

    public String getNombre() { return nombre; }
}
