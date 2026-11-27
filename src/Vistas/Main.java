package Vistas;

import BBDDModelo.Jugador;
import BBDDModelo.JugadorPartido;
import BBDDModelo.Partido;
import Controlador.Controlador;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Esta clase implementa la vista de la aplicación (interfaz de consola).
// PROHIBIDO mencionar aquí al DAO. La vista solo habla con el Controlador.
public class Main {

    public static void main(String[] args) {
        Controlador controlador = new Controlador();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n**** MENÚ ATLÉTICO DE MADRID ****");
            System.out.println("1. Listar jugadores por número de dorsal");
            System.out.println("2. Añadir un jugador nuevo");
            System.out.println("3. Eliminar un jugador");
            System.out.println("4. Jugador/es con contrato más próximo a vencer");
            System.out.println("5. Listar partidos");
            System.out.println("6. Añadir un partido");
            System.out.println("7. Eliminar un partido");
            System.out.println("8. Registrar estadísticas de un jugador en un partido");
            System.out.println("9. Ver estadísticas de un jugador");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    obtenerJugadores(controlador);
                    break;
                case 2:
                    pedirDatosJugador(controlador, sc);
                    break;
                case 3:
                    eliminarJugador(controlador, sc);
                    break;
                case 4:
                    obtenerJugadoresContratoProximo(controlador);
                    break;
                case 5:
                    obtenerPartidos(controlador);
                    break;
                case 6:
                    pedirDatosPartido(controlador, sc);
                    break;
                case 7:
                    eliminarPartido(controlador, sc);
                    break;
                case 8:
                    registrarEstadisticasPartido(controlador, sc);
                    break;
                case 9:
                    obtenerEstadisticasJugador(controlador, sc);
                    break;
                case 0:
                    System.out.println("¡Hasta la próxima y Aupa Atleti!");
                    break;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }
        } while (opcion != 0);

        sc.close();
    }

    // ---- MÉTODOS DE JUGADORES ----

    private static void obtenerJugadores(Controlador controlador) {
        /*
           PROHIBIDISIMO: mencionar aquí al DAO.
           Nunca se conecta una vista con el DAO directamente.
        */
        List<Jugador> jugadores = controlador.obtenerJugadores();
        System.out.println("\n--- Lista de Jugadores (por número de dorsal) ---");
        System.out.println(jugadores);
    }

    private static void pedirDatosJugador(Controlador controlador, Scanner sc) {
        System.out.print("Introduce el dorsal del jugador (ej: 7, 19): ");
        String dorsalJugador = sc.nextLine();
        System.out.print("Introduce el nombre del jugador: ");
        String nombre = sc.nextLine();
        System.out.print("Introduce el apellido del jugador: ");
        String apellido = sc.nextLine();
        System.out.print("Introduce la posición (Portero/Defensa/Centrocampista/Delantero): ");
        String posicion = sc.nextLine();
        System.out.print("Introduce la fecha de vencimiento del contrato (YYYY-MM-DD): ");
        String fechaStr = sc.nextLine();
        Date fechaVencimiento = Date.valueOf(fechaStr);

        Jugador jugador = new Jugador(dorsalJugador, nombre, apellido, posicion, fechaVencimiento);
        int resultado = controlador.insertarJugador(jugador);
        if (resultado > 0) {
            System.out.println("El jugador se ha añadido correctamente.");
        } else {
            System.out.println("No se ha podido añadir el jugador.");
        }
    }

    private static void eliminarJugador(Controlador controlador, Scanner sc) {
        System.out.print("Introduce el dorsal del jugador a eliminar: ");
        String dorsalJugador = sc.nextLine();

        int resultado = controlador.eliminarJugador(dorsalJugador);
        if (resultado > 0) {
            System.out.println("Jugador eliminado correctamente.");
        } else {
            System.out.println("No se ha encontrado el jugador.");
        }
    }

    private static void obtenerJugadoresContratoProximo(Controlador controlador) {
        List<Jugador> jugadores = controlador.obtenerJugadoresContratoProximo();
        System.out.println("\n--- Jugador/es con contrato más próximo a vencer ---");
        System.out.println(jugadores);
    }

    // ---- MÉTODOS DE PARTIDOS ----

    private static void obtenerPartidos(Controlador controlador) {
        List<Partido> partidos = controlador.obtenerPartidos();
        System.out.println("\n--- Lista de Partidos  ---");
        System.out.println(partidos);
    }

    private static void pedirDatosPartido(Controlador controlador, Scanner sc) {
        System.out.print("Introduce el ID del partido (ej: P009): ");
        String idPartido = sc.nextLine();
        System.out.print("Introduce el rival: ");
        String rival = sc.nextLine();
        System.out.print("Introduce la competición (LaLiga/Copa del Rey/Champions/Europa League): ");
        String competicion = sc.nextLine();
        System.out.print("Introduce la fecha del partido (YYYY-MM-DD): ");
        String fechaStr = sc.nextLine();
        Date fechaPartido = Date.valueOf(fechaStr);

        Partido partido = new Partido(idPartido, rival, competicion, fechaPartido);
        int resultado = controlador.insertarPartido(partido);
        if (resultado > 0) {
            System.out.println("Partido añadido correctamente.");
        } else {
            System.out.println("No se ha podido añadir el partido.");
        }
    }

    private static void eliminarPartido(Controlador controlador, Scanner sc) {
        System.out.print("Introduce el ID del partido a eliminar: ");
        String idPartido = sc.nextLine();

        int resultado = controlador.eliminarPartido(idPartido);
        if (resultado > 0) {
            System.out.println("Partido eliminado correctamente.");
        } else {
            System.out.println("No se ha encontrado el partido.");
        }
    }

    // ---- MÉTODOS DE ESTADÍSTICAS ----

    private static void registrarEstadisticasPartido(Controlador controlador, Scanner sc) {
        obtenerJugadores(controlador);
        System.out.print("Introduce el dorsal del jugador: ");
        String dorsalJugador = sc.nextLine();

        obtenerPartidos(controlador);
        System.out.print("Introduce el ID del partido: ");
        String idPartido = sc.nextLine();

        System.out.print("¿Cuántos goles marcó en ese partido?: ");
        int goles = sc.nextInt();
        System.out.print("¿Cuántas tarjetas amarillas recibió?: ");
        int amarillas = sc.nextInt();
        sc.nextLine();

        JugadorPartido jp = new JugadorPartido(dorsalJugador, idPartido, goles, amarillas);
        int resultado = controlador.registrarEstadisticasPartido(jp);
        if (resultado > 0) {
            System.out.println("Estadísticas registradas correctamente.");
        } else {
            System.out.println("No se han podido registrar las estadísticas." +
                    " Comprueba que el dorsal y el ID de partido existen.");
        }
    }

    private static void obtenerEstadisticasJugador(Controlador controlador, Scanner sc) {
        obtenerJugadores(controlador);
        System.out.print("Introduce el dorsal del jugador del que quieres ver las estadísticas: ");
        String dorsalJugador = sc.nextLine();

        ArrayList<JugadorPartido> estadisticas =
                (ArrayList<JugadorPartido>) controlador.obtenerEstadisticasJugador(dorsalJugador);
        System.out.println("\n--- Estadísticas del jugador ---");
        System.out.println(estadisticas);
    }
}