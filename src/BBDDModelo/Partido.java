package BBDDModelo;

import java.sql.Date;

public class Partido {
    private String idPartido;
    private String rival;
    private String competicion;
    private Date fechaPartido;

    // Constructor completo (para SELECT)
    public Partido(String idPartido, String rival, String competicion, Date fechaPartido) {
        this.idPartido = idPartido;
        this.rival = rival;
        this.competicion = competicion;
        this.fechaPartido = fechaPartido;
    }

    // Constructor sin idPartido (para INSERT, el id lo introduce el usuario)
    public Partido(String rival, String competicion, Date fechaPartido) {
        this.rival = rival;
        this.competicion = competicion;
        this.fechaPartido = fechaPartido;
    }

    // Getters
    public String getIdPartido() {
        return idPartido;
    }

    public String getRival() {
        return rival;
    }

    public String getCompeticion() {
        return competicion;
    }

    public Date getFechaPartido() {
        return fechaPartido;
    }

    // Setters
    public void setIdPartido(String idPartido) {
        this.idPartido = idPartido;
    }

    public void setRival(String rival) {
        this.rival = rival;
    }

    public void setCompeticion(String competicion) {
        this.competicion = competicion;
    }

    public void setFechaPartido(Date fechaPartido) {
        this.fechaPartido = fechaPartido;
    }

    @Override
    public String toString() {
        return "ID: " + idPartido + ", Rival: " + rival +
                ", Competicion: " + competicion + ", Fecha: " + fechaPartido + "\n";
    }
}
