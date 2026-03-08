package com.practicaUD4.gui;

import com.github.lgooddatepicker.components.DatePicker;
import com.practicaUD4.base.Jugador;
import com.practicaUD4.base.Competicion;
import com.practicaUD4.base.Juego;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class Vista {
    public JTabbedPane tabbedPane1;
    public JPanel panel1;
    public JPanel JPanelJugadores;
    public JPanel JPanelCompeticiones;
    public JPanel JPanelJuegos;

    // -- Jugadores --
    public JList listJugadores;
    public JTextField txtNombreJugador;
    public JTextField txtApellidoJugador;
    public DatePicker dateFechaNacimiento;
    public JTextField txtAliasJugador;
    public JTextField txtTelefonoJugador;
    public JTextField txtCorreoJugador;
    public JComboBox<String> cmbCompeticionJugador;
    public JButton btnNuevoJugador;
    public JButton btnModificarJugador;
    public JButton btnEliminarJugador;

    // -- Competiciones --
    public JList listCompeticiones;
    public JTextField txtNombreCompeticion;
    public JTextField txtUbicacionCompeticion;
    public JTextField txtCodigoCompeticion;
    public JTextField txtCorreoCompeticion;
    public JTextField txtTelefonoCompeticion;
    public JTextField txtPremioCompeticion;
    public JButton btnNuevaCompeticion;
    public JButton btnModificarCompeticion;
    public JButton btnEliminarCompeticion;

    // -- Juegos --
    public JList listJuegos;
    public JTextField txtNombreJuego;
    public JTextField txtHoraInicioJuego;
    public JTextField txtDuracionJuego;
    public JTextField txtDescripcionJuego;
    public JComboBox<String> cmbCompeticionJuego;
    public JButton btnNuevoJuego;
    public JButton btnModificarJuego;
    public JButton btnEliminarJuego;

    DefaultListModel<Jugador>     dlmJugadores;
    DefaultListModel<Competicion> dlmCompeticiones;
    DefaultListModel<Juego>       dlmJuegos;

    private static final Color AZUL_FONDO      = new Color(220, 235, 250);
    private static final Color AZUL_PANEL      = new Color(200, 220, 245);
    private static final Color AZUL_BOTON      = new Color(100, 149, 210);
    private static final Color VERDE_BOTON     = new Color(80, 160, 80);
    private static final Color AMARILLO_BOTON  = new Color(210, 180, 0);
    private static final Color ROJO_BOTON      = new Color(190, 80, 80);

    public Vista() {
        JFrame frame = new JFrame("Juegos de Mesa - MongoDB");
        frame.setContentPane(panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(700, 520));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        inicializar();
        aplicarEstilos();
    }

    private void inicializar() {
        dlmJugadores = new DefaultListModel<>();
        listJugadores.setModel(dlmJugadores);

        dlmCompeticiones = new DefaultListModel<>();
        listCompeticiones.setModel(dlmCompeticiones);

        dlmJuegos = new DefaultListModel<>();
        listJuegos.setModel(dlmJuegos);

        btnNuevoJugador.setActionCommand("Nuevo Jugador");
        btnModificarJugador.setActionCommand("Modificar Jugador");
        btnEliminarJugador.setActionCommand("Eliminar Jugador");

        btnNuevaCompeticion.setActionCommand("Nueva Competicion");
        btnModificarCompeticion.setActionCommand("Modificar Competicion");
        btnEliminarCompeticion.setActionCommand("Eliminar Competicion");

        btnNuevoJuego.setActionCommand("Nuevo Juego");
        btnModificarJuego.setActionCommand("Modificar Juego");
        btnEliminarJuego.setActionCommand("Eliminar Juego");

        dateFechaNacimiento.getComponentToggleCalendarButton().setText("Calendario");
    }

    private void aplicarEstilos() {
        panel1.setBackground(AZUL_FONDO);

        tabbedPane1.setBackground(AZUL_FONDO);
        tabbedPane1.setFont(new Font("SansSerif", Font.PLAIN, 13));

        for (JPanel panel : new JPanel[]{JPanelJugadores, JPanelCompeticiones, JPanelJuegos}) {
            panel.setBackground(AZUL_PANEL);
            for (Component c : panel.getComponents()) {
                if (c instanceof JLabel) {
                    c.setBackground(AZUL_PANEL);
                }
            }
        }

        for (JTextField f : new JTextField[]{
                txtNombreJugador, txtApellidoJugador, txtAliasJugador,
                txtTelefonoJugador, txtCorreoJugador,
                txtNombreCompeticion, txtUbicacionCompeticion, txtCodigoCompeticion,
                txtCorreoCompeticion, txtTelefonoCompeticion, txtPremioCompeticion,
                txtNombreJuego, txtHoraInicioJuego, txtDuracionJuego, txtDescripcionJuego}) {
            f.setBackground(Color.WHITE);
        }

        for (JComboBox<String> c : new JComboBox[]{cmbCompeticionJugador, cmbCompeticionJuego}) {
            c.setBackground(Color.WHITE);
        }

        for (JList l : new JList[]{listJugadores, listCompeticiones, listJuegos}) {
            l.setBackground(Color.WHITE);
            l.setSelectionBackground(AZUL_BOTON);
            l.setSelectionForeground(Color.WHITE);
        }

        estilizarBoton(btnNuevoJugador,          VERDE_BOTON);
        estilizarBoton(btnModificarJugador,       AMARILLO_BOTON);
        estilizarBoton(btnEliminarJugador,        ROJO_BOTON);
        estilizarBoton(btnNuevaCompeticion,       VERDE_BOTON);
        estilizarBoton(btnModificarCompeticion,   AMARILLO_BOTON);
        estilizarBoton(btnEliminarCompeticion,    ROJO_BOTON);
        estilizarBoton(btnNuevoJuego,             VERDE_BOTON);
        estilizarBoton(btnModificarJuego,         AMARILLO_BOTON);
        estilizarBoton(btnEliminarJuego,          ROJO_BOTON);
    }

    private void estilizarBoton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 12));
    }

    public void limpiarCamposJugador() {
        txtNombreJugador.setText("");
        txtApellidoJugador.setText("");
        dateFechaNacimiento.setDate(null);
        txtAliasJugador.setText("");
        txtTelefonoJugador.setText("");
        txtCorreoJugador.setText("");
        if (cmbCompeticionJugador.getItemCount() > 0) cmbCompeticionJugador.setSelectedIndex(0);
    }

    public void limpiarCamposCompeticion() {
        txtNombreCompeticion.setText("");
        txtUbicacionCompeticion.setText("");
        txtCodigoCompeticion.setText("");
        txtCorreoCompeticion.setText("");
        txtTelefonoCompeticion.setText("");
        txtPremioCompeticion.setText("");
    }

    public void limpiarCamposJuego() {
        txtNombreJuego.setText("");
        txtHoraInicioJuego.setText("");
        txtDuracionJuego.setText("");
        txtDescripcionJuego.setText("");
        if (cmbCompeticionJuego.getItemCount() > 0) cmbCompeticionJuego.setSelectedIndex(0);
    }
}