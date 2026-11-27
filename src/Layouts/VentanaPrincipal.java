package Layouts;

import BBDDModelo.Jugador;
import BBDDModelo.JugadorPartido;
import BBDDModelo.Partido;
import Controlador.Controlador;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

public class VentanaPrincipal extends JFrame {

    // Para saber que tabla se esta mostrando en cada momento
    static final String VISTA_JUGADORES = "jugadores";
    static final String VISTA_PARTIDOS = "partidos";
    static final String VISTA_JUGADORES_PARTIDOS = "jugadoresPartidos";
    String vistaActual = "";

    Controlador controlador = new Controlador();

    JLabel lblBienvenida = new JLabel("", SwingConstants.CENTER);
    JButton btnJugadores = new JButton("Jugadores");
    JButton btnPartidos = new JButton("Partidos");
    JButton btnJugadoresPartidos = new JButton("Jugadores Partidos");

    JMenuBar barraMenu = new JMenuBar();
    JMenu menuJugadores = new JMenu("Jugadores");
    JMenuItem menuAgregarJugador = new JMenuItem("Agregar Jugador");
    JMenu menuPartidos = new JMenu("Partidos");
    JMenuItem menuAgregarPartido = new JMenuItem("Agregar Partido");
    JMenu menuJugadoresPartidos = new JMenu("Jugadores Partidos");
    JMenuItem menuAgregarJugadorPartido = new JMenuItem("Agregar Jugador Partido");

    // Menu contextual (click derecho) sobre un jugador de la tabla
    JPopupMenu menuContextual = new JPopupMenu();
    JMenuItem itemActualizarJugador = new JMenuItem("Actualizar jugador");
    JMenuItem itemEliminarJugador = new JMenuItem("Eliminar jugador");

    JPanel pnNorte = new JPanel(new BorderLayout(0, 10));
    JPanel pnBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));

    // Las celdas de la tabla no son editables
    DefaultTableModel modeloTabla = new DefaultTableModel() {
        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }

        // Cada columna devuelve la clase de su contenido (asi el orden numerico/fechas funciona bien)
        @Override
        public Class<?> getColumnClass(int columna) {
            if (getRowCount() > 0 && getValueAt(0, columna) != null) {
                return getValueAt(0, columna).getClass();
            }
            return Object.class;
        }
    };
    JTable tabla = new JTable(modeloTabla);
    JScrollPane scroll = new JScrollPane(tabla);

    public VentanaPrincipal(String usuario) {
        this.setTitle("Atlético de Madrid");
        lblBienvenida.setText("Bienvenido, " + usuario);
        initUI();
        initMenu();
    }

    public void initUI() {
        lblBienvenida.setFont(Recursos.FUENTE_ARIAL);
        btnJugadores.setFont(Recursos.FUENTE_VERDANA_PEQUENA);
        btnPartidos.setFont(Recursos.FUENTE_VERDANA_PEQUENA);
        btnJugadoresPartidos.setFont(Recursos.FUENTE_VERDANA_PEQUENA);

        // Colores del Atleti: cabecera roja y botones azules
        pnNorte.setBackground(Recursos.ROJO_ATLETI);
        pnBotones.setBackground(Recursos.ROJO_ATLETI);
        lblBienvenida.setForeground(Recursos.BLANCO);
        estilizarBoton(btnJugadores);
        estilizarBoton(btnPartidos);
        estilizarBoton(btnJugadoresPartidos);

        pnBotones.add(btnJugadores);
        pnBotones.add(btnPartidos);
        pnBotones.add(btnJugadoresPartidos);

        pnNorte.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        pnNorte.add(lblBienvenida, BorderLayout.NORTH);
        pnNorte.add(pnBotones, BorderLayout.CENTER);

        // Tabla: se puede seleccionar una fila (para actualizar/eliminar) pero no editarla
        tabla.setRowHeight(24);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setSelectionBackground(Recursos.ROJO_ATLETI);
        tabla.setSelectionForeground(Recursos.BLANCO);
        // Al hacer click en una cabecera se ordena la columna de forma ascendente/descendente
        tabla.setAutoCreateRowSorter(true);
        // Cabeceras pintadas con los colores del Atleti
        tabla.getTableHeader().setDefaultRenderer(new RenderCabecera(tabla.getTableHeader().getDefaultRenderer()));
        scroll.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));

        this.add(pnNorte, BorderLayout.NORTH);
        this.add(scroll, BorderLayout.CENTER);

        // Menu contextual
        menuContextual.add(itemActualizarJugador);
        menuContextual.add(itemEliminarJugador);

        // Eventos
        btnJugadores.addActionListener(e -> mostrarJugadores());
        btnPartidos.addActionListener(e -> mostrarPartidos());
        btnJugadoresPartidos.addActionListener(e -> mostrarJugadoresPartidos());

        // Click derecho sobre una fila de la tabla de jugadores -> menu contextual
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON3 && vistaActual.equals(VISTA_JUGADORES)) {
                    int fila = tabla.rowAtPoint(e.getPoint());
                    if (fila != -1) {
                        tabla.setRowSelectionInterval(fila, fila);
                        menuContextual.show(tabla, e.getX(), e.getY());
                    }
                }
            }
        });

        itemActualizarJugador.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarJugadorSeleccionado();
            }
        });

        itemEliminarJugador.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarJugadorSeleccionado();
            }
        });


        this.setSize(900, 550);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // Estilo comun de los botones de la cabecera
    private void estilizarBoton(JButton boton) {
        boton.setBackground(Recursos.AZUL_ATLETI);
        boton.setForeground(Recursos.BLANCO);
        boton.setFocusPainted(false);
    }

    public void initMenu() {
        menuAgregarJugador.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirAgregarJugador();
            }
        });

        menuAgregarPartido.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirAgregarPartido();
            }
        });

        menuAgregarJugadorPartido.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirAgregarJugadorPartido();
            }
        });

        barraMenu.add(menuJugadores);
        menuJugadores.add(menuAgregarJugador);
        //
        barraMenu.add(menuPartidos);
        menuPartidos.add(menuAgregarPartido);
        //
        barraMenu.add(menuJugadoresPartidos);
        menuJugadoresPartidos.add(menuAgregarJugadorPartido);
        // Barra de menu azul con letra blanca
        barraMenu.setBackground(Recursos.AZUL_ATLETI);
        menuJugadores.setForeground(Recursos.BLANCO);
        menuPartidos.setForeground(Recursos.BLANCO);
        menuJugadoresPartidos.setForeground(Recursos.BLANCO);
        // Por último, establezco esta barra de menu como JMenuBar
        this.setJMenuBar(barraMenu);
    }

    /* ============================================================
       VENTANAS DE AGREGAR / MODIFICAR
       Al cerrarse, la tabla que se esta viendo se vuelve a cargar desde la BBDD.
       ============================================================ */

    private void abrirAgregarJugador() {
        VentanaAgregarJugador ventana = new VentanaAgregarJugador();
        ventana.setSize(550, 450);
        ventana.setLocationRelativeTo(null);
        ventana.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                refrescarVistaActual();
            }
        });
        ventana.setVisible(true);
    }

    private void abrirAgregarPartido() {
        VentanaAgregarPartido ventana = new VentanaAgregarPartido();
        ventana.setSize(500, 380);
        ventana.setLocationRelativeTo(null);
        ventana.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                refrescarVistaActual();
            }
        });
        ventana.setVisible(true);
    }

    private void abrirAgregarJugadorPartido() {
        VentanaAgregarJugadorPartido ventana = new VentanaAgregarJugadorPartido();
        ventana.setSize(500, 380);
        ventana.setLocationRelativeTo(null);
        ventana.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                refrescarVistaActual();
            }
        });
        ventana.setVisible(true);
    }

    /* ============================================================
       ACCIONES DEL MENU CONTEXTUAL (sobre el jugador seleccionado)
       ============================================================ */

    // Construye un Jugador a partir de la fila seleccionada de la tabla (null si no hay ninguna)
    private Jugador obtenerJugadorSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona primero un jugador de la tabla",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        // getValueAt trabaja con la fila tal y como se ve (aunque la tabla este ordenada)
        String dorsal = (String) tabla.getValueAt(fila, 0);
        String nombre = (String) tabla.getValueAt(fila, 1);
        String apellido = (String) tabla.getValueAt(fila, 2);
        String posicion = (String) tabla.getValueAt(fila, 3);
        Date fechaVencimiento = (Date) tabla.getValueAt(fila, 4);
        boolean lesionado = (Boolean) tabla.getValueAt(fila, 5);
        return new Jugador(dorsal, nombre, apellido, posicion, fechaVencimiento, lesionado);
    }

    private void actualizarJugadorSeleccionado() {
        Jugador jugador = obtenerJugadorSeleccionado();
        if (jugador == null) {
            return;
        }
        // La misma ventana de agregar, pero pasandole el jugador para que sea de modificar
        VentanaAgregarJugador ventana = new VentanaAgregarJugador(jugador);
        ventana.setSize(550, 450);
        ventana.setLocationRelativeTo(null);
        ventana.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                refrescarVistaActual();
            }
        });
        ventana.setVisible(true);
    }

    private void eliminarJugadorSeleccionado() {
        Jugador jugador = obtenerJugadorSeleccionado();
        if (jugador == null) {
            return;
        }
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Seguro que quieres eliminar a " + jugador.getNombre() + " " + jugador.getApellido() + "?",
                "Confirmar eliminacion", JOptionPane.YES_NO_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            int resultado = controlador.eliminarJugador(jugador.getDorsalJugador());
            if (resultado > 0) {
                // Se ha borrado de la BBDD: se vuelve a cargar la tabla de la vista
                mostrarJugadores();
            } else {
                JOptionPane.showMessageDialog(this,
                        "No se ha podido eliminar el jugador. Puede que tenga estadisticas registradas en algun partido.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }


    /* ============================================================
       CARGA DE TABLAS
       ============================================================ */

    // Vuelve a cargar la tabla que se esta mostrando
    private void refrescarVistaActual() {
        if (vistaActual.equals(VISTA_JUGADORES)) {
            mostrarJugadores();
        } else if (vistaActual.equals(VISTA_PARTIDOS)) {
            mostrarPartidos();
        } else if (vistaActual.equals(VISTA_JUGADORES_PARTIDOS)) {
            mostrarJugadoresPartidos();
        }
    }

    private void mostrarJugadores() {
        vistaActual = VISTA_JUGADORES;
        modeloTabla.setDataVector(new Object[0][0],
                new String[]{"Dorsal", "Nombre", "Apellido", "Posición", "Vencimiento contrato", "Lesionado"});
        List<Jugador> jugadores = controlador.obtenerJugadores();
        for (Jugador j : jugadores) {
            modeloTabla.addRow(new Object[]{
                    j.getDorsalJugador(), j.getNombre(), j.getApellido(),
                    j.getPosicion(), j.getFechaVencimiento(), j.isLesionado()});
        }
        // La columna boolean se pinta como un JCheckBox marcado/desmarcado
        // (hay que ponerlo despues de cargar los datos porque setDataVector recrea las columnas)
        tabla.getColumnModel().getColumn(5).setCellRenderer(new RenderCheckBox());
    }

    private void mostrarPartidos() {
        vistaActual = VISTA_PARTIDOS;
        modeloTabla.setDataVector(new Object[0][0],
                new String[]{"ID", "Rival", "Competición", "Fecha"});
        List<Partido> partidos = controlador.obtenerPartidos();
        for (Partido p : partidos) {
            modeloTabla.addRow(new Object[]{
                    p.getIdPartido(), p.getRival(), p.getCompeticion(), p.getFechaPartido()});
        }
    }

    // Esta tabla muestra nombres (jugador y rival), no ids
    private void mostrarJugadoresPartidos() {
        vistaActual = VISTA_JUGADORES_PARTIDOS;
        modeloTabla.setDataVector(new Object[0][0],
                new String[]{"Jugador", "Rival", "Goles", "Amarillas"});
        List<JugadorPartido> lista = controlador.obtenerTodasEstadisticas();
        for (JugadorPartido jp : lista) {
            modeloTabla.addRow(new Object[]{
                    jp.getNombreJugador(), jp.getRivalPartido(),
                    jp.getGolesMarcados(), jp.getTarjetasAmarillas()});
        }
    }

    public static void main(String[] args) {
        new VentanaPrincipal("Prueba").setVisible(true);
    }
}
