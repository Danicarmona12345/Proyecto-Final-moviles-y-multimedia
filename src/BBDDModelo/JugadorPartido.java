package BBDDModelo;

public class JugadorPartido {
    // PK compuesta en BD: (dorsal_jugador, id_partido) — sin columna 'id' propia
    private String dorsalJugador;   // VARCHAR(10), FK -> jugadores
    private String idPartido;       // VARCHAR(20), FK -> partidos
    private int golesMarcados;
    private int tarjetasAmarillas;

    // Campos extra que se rellenan con JOIN (no existen como columnas en la tabla)
    private String nombreJugador;
    private String rivalPartido;

    // Constructor para SELECT con JOIN (incluye nombres enriquecidos)
    public JugadorPartido(String dorsalJugador, String idPartido,
                          String nombreJugador, String rivalPartido,
                          int golesMarcados, int tarjetasAmarillas) {
        this.dorsalJugador = dorsalJugador;
        this.idPartido = idPartido;
        this.nombreJugador = nombreJugador;
        this.rivalPartido = rivalPartido;
        this.golesMarcados = golesMarcados;
        this.tarjetasAmarillas = tarjetasAmarillas;
    }

    // Constructor para INSERT (solo los campos de la tabla)
    public JugadorPartido(String dorsalJugador, String idPartido,
                          int golesMarcados, int tarjetasAmarillas) {
        this.dorsalJugador = dorsalJugador;
        this.idPartido = idPartido;
        this.golesMarcados = golesMarcados;
        this.tarjetasAmarillas = tarjetasAmarillas;
    }

    // Getters
    public String getDorsalJugador() {
        return dorsalJugador;
    }

    public String getIdPartido() {
        return idPartido;
    }

    public int getGolesMarcados() {
        return golesMarcados;
    }

    public int getTarjetasAmarillas() {
        return tarjetasAmarillas;
    }

    public String getNombreJugador() {
        return nombreJugador;
    }

    public String getRivalPartido() {
        return rivalPartido;
    }

    // Setters
    public void setDorsalJugador(String dorsalJugador) {
        this.dorsalJugador = dorsalJugador;
    }

    public void setIdPartido(String idPartido) {
        this.idPartido = idPartido;
    }

    public void setGolesMarcados(int golesMarcados) {
        this.golesMarcados = golesMarcados;
    }

    public void setTarjetasAmarillas(int tarjetasAmarillas) {
        this.tarjetasAmarillas = tarjetasAmarillas;
    }

    @Override
    public String toString() {
        return "Dorsal: " + dorsalJugador + " - " + nombreJugador +
                ", Partido vs " + rivalPartido + " (ID: " + idPartido + ")" +
                ", Goles: " + golesMarcados +
                ", Tarjetas Amarillas: " + tarjetasAmarillas + "\n";
    }
}
