package BBDDModelo;

import java.sql.*;
import java.util.ArrayList;

public class ConexionDAOAtletico {

    // Nombre de BD: proyectoatletico
    private static final String URL = "jdbc:mysql://localhost:3306/proyectoatletico";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    private static Connection conectarseABBDD() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /* ============================================================
       OPERACIONES SOBRE JUGADORES
       Tabla: jugadores
       Columnas: dorsal_jugador (VARCHAR PK), nombre, apellido,
                 posicion, fecha_vencimiento
       ============================================================ */

    // Insertar un jugador nuevo en la base de datos
    public int insertarJugador(Jugador j) {
        int resultado = 0;
        try (Connection conn = conectarseABBDD()) {
            String query = "INSERT INTO jugadores (dorsal_jugador, nombre, apellido, posicion, fecha_vencimiento, lesionado) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, j.getDorsalJugador());
            stmt.setString(2, j.getNombre());
            stmt.setString(3, j.getApellido());
            stmt.setString(4, j.getPosicion());
            stmt.setDate(5, j.getFechaVencimiento());
            stmt.setBoolean(6, j.isLesionado());
            // executeUpdate devuelve el número de filas afectadas
            resultado = stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    // Listar todos los jugadores ordenados alfabéticamente por apellido
    public ArrayList<Jugador> selectJugadores() {
        ArrayList<Jugador> jugadores = new ArrayList<>();
        try (Connection conn = conectarseABBDD()) {
            String query = "SELECT dorsal_jugador, nombre, apellido, posicion, fecha_vencimiento, lesionado " +
                    "FROM jugadores ORDER BY CAST(dorsal_jugador AS UNSIGNED) ASC";
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            // Iteramos el ResultSet y construimos un objeto Jugador por cada fila
            while (rs.next()) {
                String dorsalJugador = rs.getString("dorsal_jugador");
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                String posicion = rs.getString("posicion");
                Date fechaVencimiento = rs.getDate("fecha_vencimiento");
                boolean lesionado = rs.getBoolean("lesionado");
                Jugador jugador = new Jugador(dorsalJugador, nombre, apellido, posicion, fechaVencimiento, lesionado);
                jugadores.add(jugador);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return jugadores;
    }

    // Actualizar la posición de un jugador dado su dorsal
    public int actualizarPosicionJugador(String dorsalJugador, String nuevaPosicion) {
        int resultado = 0;
        try (Connection conn = conectarseABBDD()) {
            String query = "UPDATE jugadores SET posicion = ? WHERE dorsal_jugador = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, nuevaPosicion);
            stmt.setString(2, dorsalJugador);
            resultado = stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    // Actualizar todos los datos de un jugador dado su dorsal (el dorsal no cambia)
    public int actualizarJugador(Jugador j) {
        int resultado = 0;
        try (Connection conn = conectarseABBDD()) {
            String query = "UPDATE jugadores SET nombre = ?, apellido = ?, posicion = ?, " +
                    "fecha_vencimiento = ?, lesionado = ? WHERE dorsal_jugador = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, j.getNombre());
            stmt.setString(2, j.getApellido());
            stmt.setString(3, j.getPosicion());
            stmt.setDate(4, j.getFechaVencimiento());
            stmt.setBoolean(5, j.isLesionado());
            stmt.setString(6, j.getDorsalJugador());
            resultado = stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    // Eliminar un jugador dado su dorsal
    public int eliminarJugador(String dorsalJugador) {
        int resultado = 0;
        try (Connection conn = conectarseABBDD()) {
            String query = "DELETE FROM jugadores WHERE dorsal_jugador = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, dorsalJugador);
            resultado = stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    /* ============================================================
       OPERACIONES SOBRE PARTIDOS
       Tabla: partidos
       Columnas: id_partido (VARCHAR PK), rival, competicion, fecha_partido
       ============================================================ */

    // Insertar un partido nuevo en la base de datos
    public int insertarPartido(Partido p) {
        int resultado = 0;
        try (Connection conn = conectarseABBDD()) {
            String query = "INSERT INTO partidos (id_partido, rival, competicion, fecha_partido) " +
                    "VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, p.getIdPartido());
            stmt.setString(2, p.getRival());
            stmt.setString(3, p.getCompeticion());
            stmt.setDate(4, p.getFechaPartido());
            resultado = stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    // Listar todos los partidos ordenados por fecha
    public ArrayList<Partido> selectPartidos() {
        ArrayList<Partido> partidos = new ArrayList<>();
        try (Connection conn = conectarseABBDD()) {
            String query = "SELECT id_partido, rival, competicion, fecha_partido " +
                    "FROM partidos ORDER BY fecha_partido ASC";
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String idPartido = rs.getString("id_partido");
                String rival = rs.getString("rival");
                String competicion = rs.getString("competicion");
                Date fechaPartido = rs.getDate("fecha_partido");
                Partido partido = new Partido(idPartido, rival, competicion, fechaPartido);
                partidos.add(partido);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return partidos;
    }

    // Eliminar un partido dado su id
    public int eliminarPartido(String idPartido) {
        int resultado = 0;
        try (Connection conn = conectarseABBDD()) {
            String query = "DELETE FROM partidos WHERE id_partido = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, idPartido);
            resultado = stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    /* ============================================================
       OPERACIONES SOBRE JUGADORES_PARTIDOS
       Tabla: jugadores_partidos
       PK compuesta: (dorsal_jugador, id_partido)
       Columnas: dorsal_jugador, id_partido, goles_marcados, tarjetas_amarillas
       ============================================================ */

    // Registrar la participación y estadísticas de un jugador en un partido
    public int insertarJugadorPartido(JugadorPartido jp) {
        int resultado = 0;
        try (Connection conn = conectarseABBDD()) {
            String query = "INSERT INTO jugadores_partidos " +
                    "(dorsal_jugador, id_partido, goles_marcados, tarjetas_amarillas) " +
                    "VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, jp.getDorsalJugador());
            stmt.setString(2, jp.getIdPartido());
            stmt.setInt(3, jp.getGolesMarcados());
            stmt.setInt(4, jp.getTarjetasAmarillas());
            resultado = stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    // Obtener todas las estadísticas de un jugador en sus partidos
    public static ArrayList<JugadorPartido> selectEstadisticasJugador(String dorsalJugador) {
        ArrayList<JugadorPartido> estadisticas = new ArrayList<>();
        try (Connection conn = conectarseABBDD()) {
            // JOIN con jugadores y partidos para mostrar nombre y rival legibles
            String query = "SELECT jp.dorsal_jugador, jp.id_partido, " +
                    "CONCAT(j.nombre, ' ', j.apellido) AS nombreJugador, " +
                    "p.rival AS rivalPartido, " +
                    "jp.goles_marcados, jp.tarjetas_amarillas " +
                    "FROM jugadores_partidos jp " +
                    "INNER JOIN jugadores j ON jp.dorsal_jugador = j.dorsal_jugador " +
                    "INNER JOIN partidos p ON jp.id_partido = p.id_partido " +
                    "WHERE jp.dorsal_jugador = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, dorsalJugador);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String dorsal = rs.getString("dorsal_jugador");
                String idPartido = rs.getString("id_partido");
                String nombreJugador = rs.getString("nombreJugador");
                String rivalPartido = rs.getString("rivalPartido");
                int goles = rs.getInt("goles_marcados");
                int amarillas = rs.getInt("tarjetas_amarillas");
                // Usamos el constructor enriquecido (con JOIN)
                JugadorPartido jp = new JugadorPartido(dorsal, idPartido,
                        nombreJugador, rivalPartido, goles, amarillas);
                estadisticas.add(jp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return estadisticas;
    }

    /* ============================================================
       CONSULTAS DE ESTADÍSTICAS
       ============================================================ */

    // Jugador/es con la fecha de vencimiento de contrato más próxima
    public ArrayList<Jugador> selectJugadoresContratoProximo() {
        ArrayList<Jugador> jugadores = new ArrayList<>();
        try (Connection conn = conectarseABBDD()) {
            // Primero obtenemos la fecha mínima, luego traemos todos los que la tienen
            // (puede haber varios jugadores con la misma fecha más próxima)
            String query = "SELECT dorsal_jugador, nombre, apellido, posicion, fecha_vencimiento " +
                    "FROM jugadores " +
                    "WHERE fecha_vencimiento = (SELECT MIN(fecha_vencimiento) FROM jugadores)";
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String dorsalJugador = rs.getString("dorsal_jugador");
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                String posicion = rs.getString("posicion");
                Date fechaVencimiento = rs.getDate("fecha_vencimiento");
                jugadores.add(new Jugador(dorsalJugador, nombre, apellido, posicion, fechaVencimiento));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return jugadores;
    }

    // Total de goles marcados por un jugador en toda la temporada
    private static int obtenerTotalGolesJugador(String dorsalJugador) {
        int totalGoles = 0;
        try (Connection conn = conectarseABBDD()) {
            String query = "SELECT SUM(goles_marcados) AS totalGoles " +
                    "FROM jugadores_partidos WHERE dorsal_jugador = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, dorsalJugador);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                totalGoles = rs.getInt("totalGoles");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return totalGoles;
    }

    // Total de tarjetas amarillas de un jugador en toda la temporada
    private static int obtenerTotalAmarillasJugador(String dorsalJugador) {
        int totalAmarillas = 0;
        try (Connection conn = conectarseABBDD()) {
            String query = "SELECT SUM(tarjetas_amarillas) AS totalAmarillas " +
                    "FROM jugadores_partidos WHERE dorsal_jugador = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, dorsalJugador);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                totalAmarillas = rs.getInt("totalAmarillas");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return totalAmarillas;
    }

    private static int selecionarUsuarios(String dorsalJugador) {
        int totalAmarillas = 0;
        try (Connection conn = conectarseABBDD()) {
            String query = "SELECT nombre, password FROM usuarios ";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, dorsalJugador);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                totalAmarillas = rs.getInt("totalAmarillas");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return totalAmarillas;
    }

    // Comprueba si existe un usuario con ese nombre y contraseña
    public boolean comprobarLogin(String nombre, String password) {
        boolean existe = false;
        try (Connection conn = conectarseABBDD()) {
            String query = "SELECT nombre FROM usuarios WHERE nombre = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, nombre);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            existe = rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return existe;
    }
    // Todas las estadisticas de todos los jugadores en todos los partidos
    public ArrayList<JugadorPartido> selectTodasEstadisticas() {
        ArrayList<JugadorPartido> estadisticas = new ArrayList<>();
        try (Connection conn = conectarseABBDD()) {
            String query = "SELECT jp.dorsal_jugador, jp.id_partido, " +
                    "CONCAT(j.nombre, ' ', j.apellido) AS nombreJugador, " +
                    "p.rival AS rivalPartido, " +
                    "jp.goles_marcados, jp.tarjetas_amarillas " +
                    "FROM jugadores_partidos jp " +
                    "INNER JOIN jugadores j ON jp.dorsal_jugador = j.dorsal_jugador " +
                    "INNER JOIN partidos p ON jp.id_partido = p.id_partido " +
                    "ORDER BY CAST(jp.dorsal_jugador AS UNSIGNED) ASC";
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                JugadorPartido jp = new JugadorPartido(
                        rs.getString("dorsal_jugador"),
                        rs.getString("id_partido"),
                        rs.getString("nombreJugador"),
                        rs.getString("rivalPartido"),
                        rs.getInt("goles_marcados"),
                        rs.getInt("tarjetas_amarillas"));
                estadisticas.add(jp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return estadisticas;
    }
}