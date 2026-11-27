package Layouts;

import BBDDModelo.Jugador;
import Controlador.Controlador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Date;

// Misma ventana para AGREGAR y para MODIFICAR un jugador:
//  - new VentanaAgregarJugador()          -> agregar
//  - new VentanaAgregarJugador(jugador)   -> modificar (rellena los datos del jugador recibido)
public class VentanaAgregarJugador extends JFrame {

    Controlador controlador = new Controlador();

    // Indica si la ventana se usa para modificar (true) o para agregar (false)
    boolean modificar;
    Jugador jugadorAModificar;

    Color colorFondo = Recursos.FONDO_CLARO;
    Color colorAceptar = Recursos.AZUL_ATLETI;
    Color colorCancelar = Recursos.ROJO_ATLETI;

    Font fuente = new Font("SansSerif", Font.PLAIN, 14);
    JLabel lblDorsal = new JLabel("Dorsal: ");
    JLabel lblNombre = new JLabel("Nombre: ");
    JLabel lblApellido = new JLabel("Apellido: ");
    JLabel lblPosicion = new JLabel("Posicion: ");
    JLabel lblFecha = new JLabel("Vencimiento contrato (YYYY-MM-DD): ");
    JCheckBox cbLesionado = new JCheckBox("¿Esta lesionado?");
    JTextField txtDorsal = new JTextField();
    JTextField txtNombre = new JTextField();
    JTextField txtApellido = new JTextField();
    String[] posiciones = {"Portero", "Defensa", "Centrocampista", "Delantero"};
    JComboBox<String> comboBox = new JComboBox<>(posiciones);
    JTextField txtFecha = new JTextField();
    JButton btnAceptar = new JButton("Aceptar");
    JButton btnCancelar = new JButton("Cancelar");
    JPanel pnSur = new JPanel();

    JPanel pnCentro = new JPanel();

    // Constructor para AGREGAR
    public VentanaAgregarJugador() {
        this(null);
    }

    // Constructor para MODIFICAR (si recibe null se comporta como agregar)
    public VentanaAgregarJugador(Jugador jugadorAModificar) {
        this.jugadorAModificar = jugadorAModificar;
        this.modificar = (jugadorAModificar != null);

        if (modificar) {
            this.setTitle("Modificar Jugador");
        } else {
            this.setTitle("Agregar Jugador");
        }
        // DISPOSE_ON_CLOSE: cierra solo esta ventana, no toda la aplicación
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initUI();
        initEventos();

        if (modificar) {
            rellenarCampos();
        }
    }

    public void initUI() {
        pnCentro.setLayout(new GridLayout(6, 2, 10, 15));
        pnCentro.setBorder(BorderFactory.createEmptyBorder(20, 25, 10, 25));
        pnCentro.setBackground(colorFondo);
        pnCentro.setPreferredSize(new Dimension(520, 300));

        lblDorsal.setFont(fuente);
        lblDorsal.setForeground(Recursos.AZUL_ATLETI);
        lblNombre.setFont(fuente);
        lblNombre.setForeground(Recursos.AZUL_ATLETI);
        lblApellido.setFont(fuente);
        lblApellido.setForeground(Recursos.AZUL_ATLETI);
        lblPosicion.setFont(fuente);
        lblPosicion.setForeground(Recursos.AZUL_ATLETI);
        lblFecha.setFont(fuente);
        lblFecha.setForeground(Recursos.AZUL_ATLETI);
        txtDorsal.setFont(fuente);
        txtNombre.setFont(fuente);
        txtApellido.setFont(fuente);
        txtFecha.setFont(fuente);
        comboBox.setFont(fuente);
        cbLesionado.setFont(fuente);
        cbLesionado.setForeground(Recursos.AZUL_ATLETI);
        cbLesionado.setBackground(colorFondo);

        pnCentro.add(lblDorsal);
        pnCentro.add(txtDorsal);

        pnCentro.add(lblNombre);
        pnCentro.add(txtNombre);

        pnCentro.add(lblApellido);
        pnCentro.add(txtApellido);

        pnCentro.add(lblPosicion);
        pnCentro.add(comboBox);

        pnCentro.add(lblFecha);
        pnCentro.add(txtFecha);

        pnCentro.add(cbLesionado);
        pnCentro.add(new JLabel(""));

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

    // Al modificar, se muestran los datos actuales del jugador
    private void rellenarCampos() {
        txtDorsal.setText(jugadorAModificar.getDorsalJugador());
        // El dorsal identifica al jugador en la BBDD, por eso no se puede cambiar
        txtDorsal.setEditable(false);
        txtNombre.setText(jugadorAModificar.getNombre());
        txtApellido.setText(jugadorAModificar.getApellido());
        comboBox.setSelectedItem(jugadorAModificar.getPosicion());
        txtFecha.setText(String.valueOf(jugadorAModificar.getFechaVencimiento()));
        cbLesionado.setSelected(jugadorAModificar.isLesionado());
    }

    private void initEventos() {
        btnAceptar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String dorsal = txtDorsal.getText();
                String nombre = txtNombre.getText();
                String apellido = txtApellido.getText();

                if (dorsal.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || txtFecha.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(VentanaAgregarJugador.this, "Rellena todos los campos",
                            "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Date fechaVencimiento;
                try {
                    fechaVencimiento = Date.valueOf(txtFecha.getText());
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(VentanaAgregarJugador.this, "La fecha debe tener el formato YYYY-MM-DD",
                            "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String posicion = (String) comboBox.getSelectedItem();
                Jugador jugador = new Jugador(dorsal, nombre, apellido, posicion, fechaVencimiento,
                        cbLesionado.isSelected());

                // Segun el parametro recibido, se actualiza el jugador o se inserta uno nuevo
                if (modificar) {
                    int resultado = controlador.actualizarJugador(jugador);
                    if (resultado > 0) {
                        JOptionPane.showMessageDialog(VentanaAgregarJugador.this, "El jugador se ha actualizado correctamente.");
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(VentanaAgregarJugador.this,
                                "No se ha podido actualizar el jugador.",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    int resultado = controlador.insertarJugador(jugador);
                    if (resultado > 0) {
                        JOptionPane.showMessageDialog(VentanaAgregarJugador.this, "El jugador se ha añadido correctamente.");
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(VentanaAgregarJugador.this,
                                "No se ha podido añadir el jugador. Comprueba que el dorsal no existe ya.",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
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
        VentanaAgregarJugador ventana = new VentanaAgregarJugador();
        ventana.setExtendedState(JFrame.MAXIMIZED_BOTH);
        ventana.setVisible(true);
    }
}
