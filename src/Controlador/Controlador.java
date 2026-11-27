package Controlador;

import BBDDModelo.*;

import java.util.List;

// Hace de conexión entre la capa de modelo y las clases de vista.
// Define métodos que son invocados desde las vistas para operar con la base de datos.
// La vista NUNCA debe conocer ni llamar directamente al DAO.
public class Controlador {

    // Declara el DAO sin que la vista sepa qué tipo de base de datos hay detrás
    ConexionDAOAtletico daoAtletico = new ConexionDAOAtletico();
 
    /* ============================================================
       MÉTODOS DE JUGADORES
       ============================================================ */

    public List<Jugador> obtenerJugadores() {
        return daoAtletico.selectJugadores();
    }

    public int insertarJugador(Jugador jugador) {
        return daoAtletico.insertarJugador(jugador);
    }

    public int actualizarPosicionJugador(String dorsalJugador, String nuevaPosicion) {
        return daoAtletico.actualizarPosicionJugador(dorsalJugador, nuevaPosicion);
    }

    public int actualizarJugador(Jugador jugador) {
        return daoAtletico.actualizarJugador(jugador);
    }

    public int eliminarJugador(String dorsalJugador) {
        return daoAtletico.eliminarJugador(dorsalJugador);
    }

    public List<Jugador> obtenerJugadoresContratoProximo() {
        return daoAtletico.selectJugadoresContratoProximo();
    }
 
    /* ============================================================
       MÉTODOS DE PARTIDOS
       ============================================================ */

    public List<Partido> obtenerPartidos() {
        return daoAtletico.selectPartidos();
    }

    public int insertarPartido(Partido partido) {
        return daoAtletico.insertarPartido(partido);
    }

    public int eliminarPartido(String idPartido) {
        return daoAtletico.eliminarPartido(idPartido);
    }
 
    /* ============================================================
       MÉTODOS DE JUGADORES_PARTIDOS (estadísticas)
       ============================================================ */

    public int registrarEstadisticasPartido(JugadorPartido jugadorPartido) {
        return daoAtletico.insertarJugadorPartido(jugadorPartido);
    }

    public List<JugadorPartido> obtenerEstadisticasJugador(String dorsalJugador) {
        return ConexionDAOAtletico.selectEstadisticasJugador(dorsalJugador);
    }
    public boolean comprobarLogin(String nombre, String password) {
        return daoAtletico.comprobarLogin(nombre, password);
    }
    public List<JugadorPartido> obtenerTodasEstadisticas() {
        return daoAtletico.selectTodasEstadisticas();
    }
}