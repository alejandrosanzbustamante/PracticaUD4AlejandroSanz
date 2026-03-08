package com.practicaUD4.gui;

import com.practicaUD4.base.Jugador;
import com.practicaUD4.base.Competicion;
import com.practicaUD4.base.Juego;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Clase Controlador
 *
 * @author
 * @see java.awt.event.ActionListener
 * @see javax.swing.event.ListSelectionListener
 */
public class Controlador implements ActionListener, ListSelectionListener {

    // Campos
    Vista vista;
    Modelo modelo;

    /**
     * Constructor de Controlador
     *
     * @param vista  de tipo Vista
     * @param modelo de tipo Modelo
     */
    public Controlador(Vista vista, Modelo modelo) {
        this.vista = vista;
        this.modelo = modelo;
        inicializar();
    }

    /**
     * Método inicializar listeners y cargar datos iniciales
     */
    private void inicializar() {
        addActionListeners(this);
        addListSelectionListeners(this);
        modelo.conectar();
        listarJugadores(modelo.getJugadores());
        listarCompeticiones(modelo.getCompeticiones());
        listarJuegos(modelo.getJuegos());
        refrescarComboCompeticionesJugador();
        refrescarComboCompeticionesJuego();
    }

    /**
     * Método addActionListeners()
     *
     * @param listener de tipo ActionListener
     */
    private void addActionListeners(ActionListener listener) {
        vista.btnNuevoJugador.addActionListener(listener);
        vista.btnModificarJugador.addActionListener(listener);
        vista.btnEliminarJugador.addActionListener(listener);
        vista.btnNuevaCompeticion.addActionListener(listener);
        vista.btnModificarCompeticion.addActionListener(listener);
        vista.btnEliminarCompeticion.addActionListener(listener);
        vista.btnNuevoJuego.addActionListener(listener);
        vista.btnModificarJuego.addActionListener(listener);
        vista.btnEliminarJuego.addActionListener(listener);
    }

    /**
     * Método addListSelectionListeners()
     *
     * @param listener de ListSelectionListener
     */
    private void addListSelectionListeners(ListSelectionListener listener) {
        vista.listJugadores.addListSelectionListener(listener);
        vista.listCompeticiones.addListSelectionListener(listener);
        vista.listJuegos.addListSelectionListener(listener);
    }

    /**
     * Rellena el JComboBox de competiciones en la pestaña Jugadores
     */
    private void refrescarComboCompeticionesJugador() {
        vista.cmbCompeticionJugador.removeAllItems();
        for (Competicion c : modelo.getCompeticiones()) {
            vista.cmbCompeticionJugador.addItem(c.getNombre());
        }
    }

    /**
     * Rellena el JComboBox de competiciones en la pestaña Juegos
     */
    private void refrescarComboCompeticionesJuego() {
        vista.cmbCompeticionJuego.removeAllItems();
        for (Competicion c : modelo.getCompeticiones()) {
            vista.cmbCompeticionJuego.addItem(c.getNombre());
        }
    }

    /**
     * Método actionPerformed()
     *
     * @param e de ActionEvent
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();
        Jugador unJugador;
        Competicion unaCompeticion;
        Juego unJuego;

        switch (comando) {

            // ──────────── JUGADORES ────────────
            case "Nuevo Jugador":
                unJugador = new Jugador();
                modificarJugadorFromCampos(unJugador);
                modelo.guardarJugador(unJugador);
                listarJugadores(modelo.getJugadores());
                refrescarComboCompeticionesJugador();
                vista.limpiarCamposJugador();
                break;

            case "Modificar Jugador":
                unJugador = (Jugador) vista.listJugadores.getSelectedValue();
                if (unJugador == null) break;
                modificarJugadorFromCampos(unJugador);
                modelo.modificarJugador(unJugador);
                listarJugadores(modelo.getJugadores());
                refrescarComboCompeticionesJugador();
                break;

            case "Eliminar Jugador":
                unJugador = (Jugador) vista.listJugadores.getSelectedValue();
                if (unJugador == null) break;
                modelo.borrarJugador(unJugador);
                listarJugadores(modelo.getJugadores());
                refrescarComboCompeticionesJugador();
                vista.limpiarCamposJugador();
                break;

            // ──────────── COMPETICIONES ────────────
            case "Nueva Competicion":
                unaCompeticion = new Competicion();
                modificarCompeticionFromCampos(unaCompeticion);
                modelo.guardarCompeticion(unaCompeticion);
                listarCompeticiones(modelo.getCompeticiones());
                refrescarComboCompeticionesJugador();
                refrescarComboCompeticionesJuego();
                vista.limpiarCamposCompeticion();
                break;

            case "Modificar Competicion":
                unaCompeticion = (Competicion) vista.listCompeticiones.getSelectedValue();
                if (unaCompeticion == null) break;
                modificarCompeticionFromCampos(unaCompeticion);
                modelo.modificarCompeticion(unaCompeticion);
                listarCompeticiones(modelo.getCompeticiones());
                refrescarComboCompeticionesJugador();
                refrescarComboCompeticionesJuego();
                break;

            case "Eliminar Competicion":
                unaCompeticion = (Competicion) vista.listCompeticiones.getSelectedValue();
                if (unaCompeticion == null) break;
                modelo.borrarCompeticion(unaCompeticion);
                listarCompeticiones(modelo.getCompeticiones());
                refrescarComboCompeticionesJugador();
                refrescarComboCompeticionesJuego();
                vista.limpiarCamposCompeticion();
                break;

            // ──────────── JUEGOS ────────────
            case "Nuevo Juego":
                unJuego = new Juego();
                modificarJuegoFromCampos(unJuego);
                modelo.guardarJuego(unJuego);
                listarJuegos(modelo.getJuegos());
                vista.limpiarCamposJuego();
                break;

            case "Modificar Juego":
                unJuego = (Juego) vista.listJuegos.getSelectedValue();
                if (unJuego == null) break;
                modificarJuegoFromCampos(unJuego);
                modelo.modificarJuego(unJuego);
                listarJuegos(modelo.getJuegos());
                break;

            case "Eliminar Juego":
                unJuego = (Juego) vista.listJuegos.getSelectedValue();
                if (unJuego == null) break;
                modelo.borrarJuego(unJuego);
                listarJuegos(modelo.getJuegos());
                vista.limpiarCamposJuego();
                break;
        }
    }

    // ─── Listar ───

    /**
     * Método listarJugadores()
     *
     * @param lista de List<Jugador>
     */
    private void listarJugadores(List<Jugador> lista) {
        vista.dlmJugadores.clear();
        for (Jugador j : lista) vista.dlmJugadores.addElement(j);
    }

    /**
     * Método listarCompeticiones()
     *
     * @param lista de List<Competicion>
     */
    private void listarCompeticiones(List<Competicion> lista) {
        vista.dlmCompeticiones.clear();
        for (Competicion c : lista) vista.dlmCompeticiones.addElement(c);
    }

    /**
     * Método listarJuegos()
     *
     * @param lista de List<Juego>
     */
    private void listarJuegos(List<Juego> lista) {
        vista.dlmJuegos.clear();
        for (Juego j : lista) vista.dlmJuegos.addElement(j);
    }

    // ─── Cargar desde campos del formulario al objeto ───

    /**
     * Método modificarJugadorFromCampos()
     *
     * @param j de tipo Jugador
     */
    private void modificarJugadorFromCampos(Jugador j) {
        j.setNombre(vista.txtNombreJugador.getText());
        j.setApellido(vista.txtApellidoJugador.getText());
        j.setFechaNacimiento(vista.dateFechaNacimiento.getDate());
        j.setAlias(vista.txtAliasJugador.getText());
        j.setTelefono(vista.txtTelefonoJugador.getText());
        j.setCorreo(vista.txtCorreoJugador.getText());
        j.setIdCompeticion((String) vista.cmbCompeticionJugador.getSelectedItem());
    }

    /**
     * Método modificarCompeticionFromCampos()
     *
     * @param c de tipo Competicion
     */
    private void modificarCompeticionFromCampos(Competicion c) {
        c.setNombre(vista.txtNombreCompeticion.getText());
        c.setUbicacion(vista.txtUbicacionCompeticion.getText());
        c.setCodigo(vista.txtCodigoCompeticion.getText());
        c.setCorreo(vista.txtCorreoCompeticion.getText());
        c.setTelefono(vista.txtTelefonoCompeticion.getText());
        String premioTxt = vista.txtPremioCompeticion.getText().trim();
        c.setPremio(premioTxt.isEmpty() ? 0.0 : Double.parseDouble(premioTxt));
    }

    /**
     * Método modificarJuegoFromCampos()
     *
     * @param j de tipo Juego
     */
    private void modificarJuegoFromCampos(Juego j) {
        j.setNombre(vista.txtNombreJuego.getText());
        j.setHoraInicio(vista.txtHoraInicioJuego.getText());
        String durTxt = vista.txtDuracionJuego.getText().trim();
        j.setDuracionMinutos(durTxt.isEmpty() ? 0 : Integer.parseInt(durTxt));
        j.setDescripcion(vista.txtDescripcionJuego.getText());
        j.setIdCompeticion((String) vista.cmbCompeticionJuego.getSelectedItem());
    }

    /**
     * Método valueChanged(), al seleccionar un registro muestra sus datos en los campos
     *
     * @param e de ListSelectionEvent
     */
    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting()) return;

        if (e.getSource() == vista.listJugadores) {
            Jugador j = (Jugador) vista.listJugadores.getSelectedValue();
            if (j != null) {
                vista.txtNombreJugador.setText(j.getNombre());
                vista.txtApellidoJugador.setText(j.getApellido());
                vista.dateFechaNacimiento.setDate(j.getFechaNacimiento());
                vista.txtAliasJugador.setText(j.getAlias());
                vista.txtTelefonoJugador.setText(j.getTelefono());
                vista.txtCorreoJugador.setText(j.getCorreo());
                seleccionarEnCombo(vista.cmbCompeticionJugador, j.getIdCompeticion());
            }
        }

        if (e.getSource() == vista.listCompeticiones) {
            Competicion c = (Competicion) vista.listCompeticiones.getSelectedValue();
            if (c != null) {
                vista.txtNombreCompeticion.setText(c.getNombre());
                vista.txtUbicacionCompeticion.setText(c.getUbicacion());
                vista.txtCodigoCompeticion.setText(c.getCodigo());
                vista.txtCorreoCompeticion.setText(c.getCorreo());
                vista.txtTelefonoCompeticion.setText(c.getTelefono());
                vista.txtPremioCompeticion.setText(String.valueOf(c.getPremio()));
            }
        }

        if (e.getSource() == vista.listJuegos) {
            Juego j = (Juego) vista.listJuegos.getSelectedValue();
            if (j != null) {
                vista.txtNombreJuego.setText(j.getNombre());
                vista.txtHoraInicioJuego.setText(j.getHoraInicio());
                vista.txtDuracionJuego.setText(String.valueOf(j.getDuracionMinutos()));
                vista.txtDescripcionJuego.setText(j.getDescripcion());
                seleccionarEnCombo(vista.cmbCompeticionJuego, j.getIdCompeticion());
            }
        }
    }

    /**
     * Selecciona en un JComboBox el item que coincida con el valor dado.
     *
     * @param combo JComboBox destino
     * @param valor valor a seleccionar
     */
    private void seleccionarEnCombo(JComboBox<String> combo, String valor) {
        if (valor == null) return;
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (valor.equals(combo.getItemAt(i))) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }
}
