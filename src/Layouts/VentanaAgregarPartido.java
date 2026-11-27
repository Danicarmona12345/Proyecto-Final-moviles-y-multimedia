package Layouts;

import BBDDModelo.Partido;
import Controlador.Controlador;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Date;

public class VentanaAgregarPartido extends JFrame {

    Controlador controlador = new Controlador();

    Color colorFondo = Recursos.FONDO_CLARO;
    Color colorAceptar = Recursos.AZUL_ATLETI;
    Color colorCancelar = Recursos.ROJO_ATLETI;

    Font fuente = new Font("SansSerif", Font.PLAIN, 14);
    JLabel lblIdPartido = new JLabel("ID partido (ej: P009): ");
    JLabel lblRival = new JLabel("Rival: ");
    JLabel lblCompeticion = new JLabel("Competicion: ");
    JLabel lblFecha = new JLabel("Fecha (YYYY-MM-DD): ");
    JTextField txtIdPartido = new JTextField();
    JTextField txtRival = new JTextField();
    String[] competiciones = {"LaLiga", "Copa del Rey", "Champions", "Europa League"};
    JComboBox<String> comboBox = new JComboBox<>(competiciones);
    JTextField txtFecha = new JTextField();
    JButton btnAceptar = new JButton("Aceptar");
    JButton btnCancelar = new JButton("Cancelar");
    JPanel pnSur = new JPanel();

    JPanel pnCentro = new JPanel();

    public VentanaAgregarPartido() {
        this.setTitle("Agregar Partido");
        // DISPOSE_ON_CLOSE: cierra solo esta ventana, no toda la aplicación
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initUI();
        initEventos();
    }

    public void initUI() {
        pnCentro.setLayout(new GridLayout(4, 2, 10, 15));
        pnCentro.setBorder(BorderFactory.createEmptyBorder(20, 25, 10, 25));
        pnCentro.setBackground(colorFondo);
        pnCentro.setPreferredSize(new Dimension(460, 220));

        lblIdPartido.setFont(fuente);

        lblIdPartido.setForeground(Recursos.AZUL_ATLETI);
        lblRival.setFont(fuente);
        lblRival.setForeground(Recursos.AZUL_ATLETI);
        lblCompeticion.setFont(fuente);
        lblCompeticion.setForeground(Recursos.AZUL_ATLETI);
        lblFecha.setFont(fuente);
        lblFecha.setForeground(Recursos.AZUL_ATLETI);
        txtIdPartido.setFont(fuente);
        txtRival.setFont(fuente);
        comboBox.setFont(fuente);
        txtFecha.setFont(fuente);

        pnCentro.add(lblIdPartido);
        pnCentro.add(txtIdPartido);

        pnCentro.add(lblRival);
        pnCentro.add(txtRival);

        pnCentro.add(lblCompeticion);
        pnCentro.add(comboBox);

        pnCentro.add(lblFecha);
        pnCentro.add(txtFecha);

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
                String idPartido = txtIdPartido.getText();
                String rival = txtRival.getText();

                if (idPartido.isEmpty() || rival.isEmpty() || txtFecha.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(VentanaAgregarPartido.this, "Rellena todos los campos",
                            "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Date fechaPartido;
                try {
                    fechaPartido = Date.valueOf(txtFecha.getText());
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(VentanaAgregarPartido.this, "La fecha debe tener el formato YYYY-MM-DD",
                            "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String competicion = (String) comboBox.getSelectedItem();
                Partido partido = new Partido(idPartido, rival, competicion, fechaPartido);
                int resultado = controlador.insertarPartido(partido);

                if (resultado > 0) {
                    JOptionPane.showMessageDialog(VentanaAgregarPartido.this, "El partido se ha añadido correctamente.");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(VentanaAgregarPartido.this,
                            "No se ha podido añadir el partido. Comprueba que el ID no existe ya.",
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
        VentanaAgregarPartido ventana = new VentanaAgregarPartido();
        ventana.setExtendedState(JFrame.MAXIMIZED_BOTH);
        ventana.setVisible(true);
    }
}
