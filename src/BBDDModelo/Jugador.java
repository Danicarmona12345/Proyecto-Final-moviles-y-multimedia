package BBDDModelo;

import java.sql.Date;

public class Jugador {
    private String dorsalJugador;
    private String nombre;
    private String apellido;
    private String posicion;
    private Date fechaVencimiento;
    private boolean lesionado;

    // Constructor completo
    public Jugador(String dorsalJugador, String nombre, String apellido, String posicion, Date fechaVencimiento) {
        this.dorsalJugador = dorsalJugador;
        this.nombre = nombre;
        this.apellido = apellido;
        this.posicion = posicion;
        this.fechaVencimiento = fechaVencimiento;
    }

    // Constructor completo con el campo boolean (lesionado)
    public Jugador(String dorsalJugador, String nombre, String apellido, String posicion,
                   Date fechaVencimiento, boolean lesionado) {
        this.dorsalJugador = dorsalJugador;
        this.nombre = nombre;
        this.apellido = apellido;
        this.posicion = posicion;
        this.fechaVencimiento = fechaVencimiento;
        this.lesionado = lesionado;
    }

    // Constructor sin fecha
    public Jugador(String dorsalJugador, String nombre, String apellido, String posicion) {
        this.dorsalJugador = dorsalJugador;
        this.nombre = nombre;
        this.apellido = apellido;
        this.posicion = posicion;
    }

    // Constructor solo dorsal y nombre
    public Jugador(String dorsalJugador, String nombre) {
        this.dorsalJugador = dorsalJugador;
        this.nombre = nombre;
    }

    // Constructor sin dorsal
    public Jugador(String nombre, String apellido, String posicion, Date fechaVencimiento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.posicion = posicion;
        this.fechaVencimiento = fechaVencimiento;
    }

    // Getters
    public String getDorsalJugador() {
        return dorsalJugador;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getPosicion() {
        return posicion;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public boolean isLesionado() {
        return lesionado;
    }

    // Setters
    public void setDorsalJugador(String dorsalJugador) {
        this.dorsalJugador = dorsalJugador;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public void setLesionado(boolean lesionado) {
        this.lesionado = lesionado;
    }

    @Override
    public String toString() {
        return "Dorsal: " + dorsalJugador + ", Nombre: " + nombre + " " + apellido +
                ", Posicion: " + posicion + ", Contrato hasta: " + fechaVencimiento + "\n";
    }
}
