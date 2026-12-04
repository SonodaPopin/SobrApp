package sobrapp.dominio;

/** Organizacion receptora (comedor, olla comun, hogar de acogida). */
public class Receptor extends Usuario {
    private final String tipo;
    private boolean verificado;

    public Receptor(int idUsuario, String nombre, String telefono, String correo,
                    String comuna, String direccion, String tipo, boolean verificado) {
        super(idUsuario, nombre, telefono, correo, comuna, direccion);
        this.tipo = tipo;
        this.verificado = verificado;
    }

    public boolean isVerificado() { return verificado; }
}
