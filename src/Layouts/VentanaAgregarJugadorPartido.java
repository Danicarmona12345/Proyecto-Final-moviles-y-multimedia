package Layouts;

import BBDDModelo.Jugador;
import BBDDModelo.JugadorPartido;
import BBDDModelo.Partido;
import Controlador.Controlador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class VentanaAgregarJugadorPartido extends JFrame {

    Controlador controlador = new Controlador();
    // Listas con los datos de la BBDD (los combos muestran nombres, pero para insertar necesitamos dorsal e id)
    ArrayList<Jugador> listaJugadores = new ArrayList<>(controlador.obtenerJugadores());
    ArrayList<Partido> listaPartidos = new ArrayList<>(controlador.obtenerPartidos());

    Color colorFondo = Recursos.FONDO_CLARO;
    Color colorAceptar = Recursos.AZUL_ATLETI;
    Color colorCancelar = Recursos.ROJO_ATLETI;

    Font fuente = new Font("SansSerif", Font.PLAIN, 14);
    JLabel lblJugador = new JLabel("Jugador: ");
    JLabel lblPartido = new JLabel("Partido: ");
    JLabel lblGoles = new JLabel("Goles marcados: ");
    JLabel lblAmarillas = new JLabel("Tarjetas amarillas: ");
    JComboBox<String> comboJugador = new JComboBox<>();
    JComboBox<String> comboPartido = new JComboBox<>();
    JTextField txtGoles = new JTextField();
    JTextField txtAmarillas = new JTextField();
    JButton btnAceptar = new JButton("Aceptar");
    JButton btnCancelar = new JButton("Cancelar");
    JPanel pnSur = new JPanel();

    JPanel pnCentro = new JPanel();

    public VentanaAgregarJugadorPartido() {
        this.setTitle("Agregar Jugador Partido");
        // DISPOSE_ON_CLOSE: cierra solo esta ventana, no toda la aplicación
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        cargarCombos();
        initUI();
        initEventos();
    }

    // Rellena los combos con los nombres que vienen de la BBDD
    private void cargarCombos() {
        for (int i = 0; i < listaJugadores.size(); i++) {
            Jugador j = listaJugadores.get(i);
            comboJugador.addItem(j.getNombre() + " " + j.getApellido());
        }
        for (int i = 0; i < listaPartidos.size(); i++) {
            Partido p = listaPartidos.get(i);
            comboPartido.addItem(p.getRival() + " (" + p.getFechaPartido() + ")");
        }
    }

    public void initUI() {
        pnCentro.setLayout(new GridLayout(4, 2, 10, 15));
        pnCentro.setBorder(BorderFactory.createEmptyBorder(20, 25, 10, 25));
        pnCentro.setBackground(colorFondo);
        pnCentro.setPreferredSize(new Dimension(460, 220));

        lblJugador.setFont(fuente);

        lblJugador.setForeground(Recursos.AZUL_ATLETI);
        lblPartido.setFont(fuente);
        lblPartido.setForeground(Recursos.AZUL_ATLETI);
        lblGoles.setFont(fuente);
        lblGoles.setForeground(Recursos.AZUL_ATLETI);
        lblAmarillas.setFont(fuente);
        lblAmarillas.setForeground(Recursos.AZUL_ATLETI);
        comboJugador.setFont(fuente);
        comboPartido.setFont(fuente);
        txtGoles.setFont(fuente);
        txtAmarillas.setFont(fuente);

        pnCentro.add(lblJugador);
        pnCentro.add(comboJugador);

        pnCentro.add(lblPartido);
        pnCentro.add(comboPartido);

        pnCentro.add(lblGoles);
        pnCentro.add(txtGoles);

        pnCentro.add(lblAmarillas);
        pnCentro.add(txtAmarillas);

        btnAceptar.setBackground(colorAceptar);
        btnAceptar.setForeground(Color.WHITE);
        btnAceptar.setFocusPainted(false);
        btnCancelar.setFocusPainted(false);
        btnCancelar.setBackground(colorCancelar);
        btnCancelar.setForeground(Color.WHITE);

        pnSur.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        pnSur.setBackground(colorFondo);
        pnSur.add(btnAceptar);
        pnSur.add(btnCancelar);

        this.add(pnCentro, BorderLayout.CENTER);
        this.add(pnSur, BorderLayout.SOUTH);
    }

    private void initEventos() {
        btnAceptar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int indiceJugador = comboJugador.getSelectedIndex();
                int indicePartido = comboPartido.getSelectedIndex();

                if (indiceJugador == -1 || indicePartido == -1
                        || txtGoles.getText().isEmpty() || txtAmarillas.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(VentanaAgregarJugadorPartido.this,
                            "Selecciona jugador y partido, e indica goles y amarillas",
                            "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int goles;
                int amarillas;
                try {
                    goles = Integer.parseInt(txtGoles.getText());
                    amarillas = Integer.parseInt(txtAmarillas.getText());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(VentanaAgregarJugadorPartido.this,
                            "Goles y amarillas deben ser numeros enteros",
                            "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // El indice seleccionado en el combo coincide con la posicion en la lista
                String dorsal = listaJugadores.get(indiceJugador).getDorsalJugador();
                String idPartido = listaPartidos.get(indicePartido).getIdPartido();

                JugadorPartido jp = new JugadorPartido(dorsal, idPartido, goles, amarillas);
                int resultado = controlador.registrarEstadisticasPartido(jp);

                if (resultado > 0) {
                    JOptionPane.showMessageDialog(VentanaAgregarJugadorPartido.this, "Las estadisticas se han registrado correctamente.");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(VentanaAgregarJugadorPartido.this,
                            "No se han podido registrar. Puede que ese jugador ya tenga estadisticas en ese partido.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    public static void main(String[] args) {
        VentanaAgregarJugadorPartido ventana = new VentanaAgregarJugadorPartido();
        ventana.setExtendedState(JFrame.MAXIMIZED_BOTH);
        ventana.setVisible(true);
    }
}
