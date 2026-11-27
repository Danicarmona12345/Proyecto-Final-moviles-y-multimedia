package Layouts;

import Controlador.Controlador;

import javax.swing.*;
import java.awt.*;

public class VentanaLogin extends JFrame {
    Controlador controlador = new Controlador();

    JPanel pnOeste = new JPanel();
    JPanel pnCentro = new JPanel(new BorderLayout());
    JPanel pnEste = new JPanel();

    JPanel pnFormulario = new JPanel(new GridLayout(3, 2, 10, 25));
    JPanel pnBotones = new JPanel(new BorderLayout());

    JLabel lblTitulo = new JLabel("Inicio de sesion", SwingConstants.CENTER);
    JLabel lblUsuario = new JLabel("Usuario:");
    JLabel lblContrasena = new JLabel("Contraseña:");
    JTextField txtUsuario = new JTextField();
    JPasswordField txtContrasena = new JPasswordField();

    JButton btnSalir = new JButton("Salir");
    JButton btnEntrar = new JButton("Entrar");

    public VentanaLogin() {
        this.setTitle("Inicio de sesion");
        initUI();
    }

    public void initUI() {


        // Panel central
        pnCentro.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Recursos.AZUL_ATLETI, 3),
                BorderFactory.createEmptyBorder(20, 15, 15, 15)));

        // Titulo
        lblTitulo.setFont(Recursos.FUENTE_VERDANA_PEQUENA);
        lblTitulo.setForeground(Recursos.ROJO_ATLETI);

        // Franjas laterales rojas
        pnOeste.setBackground(Recursos.ROJO_ATLETI);
        pnEste.setBackground(Recursos.ROJO_ATLETI);
        pnOeste.setPreferredSize(new Dimension(30, 0));
        pnEste.setPreferredSize(new Dimension(30, 0));

        // Formulario: usuario y contraseña
        lblUsuario.setFont(Recursos.FUENTE_VERDANA_PEQUENA);
        lblContrasena.setFont(Recursos.FUENTE_VERDANA_PEQUENA);

        pnFormulario.add(new JLabel(""));
        pnFormulario.add(new JLabel(""));
        pnFormulario.add(lblUsuario);
        pnFormulario.add(txtUsuario);
        pnFormulario.add(lblContrasena);
        pnFormulario.add(txtContrasena);

        JPanel pnArriba = new JPanel(new BorderLayout(0, 15));
        pnArriba.add(lblTitulo, BorderLayout.NORTH);
        pnArriba.add(pnFormulario, BorderLayout.CENTER);

        // Botones: Salir a la izquierda, Entrar a la derecha
        btnSalir.setFocusPainted(false);
        btnSalir.setBackground(Recursos.AZUL_ATLETI);
        btnSalir.setForeground(Recursos.BLANCO);
        btnEntrar.setBackground(Recursos.ROJO_ATLETI);
        btnEntrar.setForeground(Recursos.BLANCO);
        btnEntrar.setFocusPainted(false);
        btnSalir.setPreferredSize(new Dimension(100, 30));
        btnEntrar.setPreferredSize(new Dimension(100, 30));
        pnBotones.add(btnSalir, BorderLayout.WEST);
        pnBotones.add(btnEntrar, BorderLayout.EAST);

        pnCentro.add(pnArriba, BorderLayout.NORTH);
        pnCentro.add(pnBotones, BorderLayout.SOUTH);

        // Eventos

        btnEntrar.addActionListener(e -> {
            String usuario = txtUsuario.getText();
            String contrasena = new String(txtContrasena.getPassword());

            if (usuario.isEmpty() || contrasena.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Rellena usuario y contraseña",
                        "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (controlador.comprobarLogin(usuario, contrasena)) {
                new VentanaPrincipal(usuario).setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos",
                        "Error", JOptionPane.ERROR_MESSAGE);
                txtContrasena.setText("");
            }
        });

        // Ventana
        this.add(pnOeste, BorderLayout.WEST);
        this.add(pnCentro, BorderLayout.CENTER);
        this.add(pnEste, BorderLayout.EAST);

        this.setSize(640, 340);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        VentanaLogin ventana = new VentanaLogin();
        ventana.setVisible(true);
    }
}