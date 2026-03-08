package com.practicaUD4.gui;

import com.mongodb.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.practicaUD4.base.Jugador;
import com.practicaUD4.base.Competicion;
import com.practicaUD4.base.Juego;
import com.practicaUD4.util.Util;
import org.bson.Document;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Clase Modelo
 *
 * @author
 */
public class Modelo {

    // Campos
    private final static String COLECCION_JUGADORES = "Jugadores";
    private final static String COLECCION_COMPETICIONES = "Competiciones";
    private final static String COLECCION_JUEGOS = "Juegos";
    private final static String DATABASE = "base_juegos_mesa";

    private MongoClient client;
    private MongoDatabase baseDatos;
    private MongoCollection coleccionJugadores;
    private MongoCollection coleccionCompeticiones;
    private MongoCollection coleccionJuegos;

    /**
     * Método conectar(), conectas con la base de datos
     */
    public void conectar() {
        client = new MongoClient();
        baseDatos = client.getDatabase(DATABASE);
        coleccionJugadores = baseDatos.getCollection(COLECCION_JUGADORES);
        coleccionCompeticiones = baseDatos.getCollection(COLECCION_COMPETICIONES);
        coleccionJuegos = baseDatos.getCollection(COLECCION_JUEGOS);
    }

    /**
     * Método desconectar(), para desconectar la base de datos
     */
    public void desconectar() {
        client.close();
    }

    // ─────────────────────── JUGADORES ───────────────────────

    public void guardarJugador(Jugador unJugador) {
        coleccionJugadores.insertOne(jugadorToDocument(unJugador));
    }

    public List<Jugador> getJugadores() {
        ArrayList<Jugador> lista = new ArrayList<>();
        Iterator<Document> it = coleccionJugadores.find().iterator();
        while (it.hasNext()) lista.add(documentToJugador(it.next()));
        return lista;
    }

    public List<Jugador> getJugadores(String text) {
        ArrayList<Jugador> lista = new ArrayList<>();
        Document query = new Document();
        List<Document> criterios = new ArrayList<>();
        criterios.add(new Document("nombre", new Document("$regex", "/*" + text + "/*")));
        criterios.add(new Document("apellido", new Document("$regex", "/*" + text + "/*")));
        query.append("$or", criterios);
        Iterator<Document> it = coleccionJugadores.find(query).iterator();
        while (it.hasNext()) lista.add(documentToJugador(it.next()));
        return lista;
    }

    public void modificarJugador(Jugador unJugador) {
        coleccionJugadores.replaceOne(new Document("_id", unJugador.getId()), jugadorToDocument(unJugador));
    }

    public void borrarJugador(Jugador unJugador) {
        coleccionJugadores.deleteOne(new Document("_id", unJugador.getId()));
    }

    public Document jugadorToDocument(Jugador j) {
        Document d = new Document();
        d.append("nombre", j.getNombre());
        d.append("apellido", j.getApellido());
        d.append("fechaNacimiento", Util.formatearFecha(j.getFechaNacimiento()));
        d.append("alias", j.getAlias());
        d.append("telefono", j.getTelefono());
        d.append("correo", j.getCorreo());
        d.append("idCompeticion", j.getIdCompeticion());
        return d;
    }

    public Jugador documentToJugador(Document d) {
        Jugador j = new Jugador();
        j.setId(d.getObjectId("_id"));
        j.setNombre(d.getString("nombre"));
        j.setApellido(d.getString("apellido"));
        j.setFechaNacimiento(Util.parsearFecha(d.getString("fechaNacimiento")));
        j.setAlias(d.getString("alias"));
        j.setTelefono(d.getString("telefono"));
        j.setCorreo(d.getString("correo"));
        j.setIdCompeticion(d.getString("idCompeticion"));
        return j;
    }

    // ─────────────────────── COMPETICIONES ───────────────────────

    public void guardarCompeticion(Competicion unaCompeticion) {
        coleccionCompeticiones.insertOne(competicionToDocument(unaCompeticion));
    }

    public List<Competicion> getCompeticiones() {
        ArrayList<Competicion> lista = new ArrayList<>();
        Iterator<Document> it = coleccionCompeticiones.find().iterator();
        while (it.hasNext()) lista.add(documentToCompeticion(it.next()));
        return lista;
    }

    public List<Competicion> getCompeticiones(String text) {
        ArrayList<Competicion> lista = new ArrayList<>();
        Document query = new Document();
        List<Document> criterios = new ArrayList<>();
        criterios.add(new Document("nombre", new Document("$regex", "/*" + text + "/*")));
        criterios.add(new Document("ubicacion", new Document("$regex", "/*" + text + "/*")));
        query.append("$or", criterios);
        Iterator<Document> it = coleccionCompeticiones.find(query).iterator();
        while (it.hasNext()) lista.add(documentToCompeticion(it.next()));
        return lista;
    }

    public void modificarCompeticion(Competicion unaCompeticion) {
        coleccionCompeticiones.replaceOne(new Document("_id", unaCompeticion.getId()), competicionToDocument(unaCompeticion));
    }

    public void borrarCompeticion(Competicion unaCompeticion) {
        coleccionCompeticiones.deleteOne(new Document("_id", unaCompeticion.getId()));
    }

    public Document competicionToDocument(Competicion c) {
        Document d = new Document();
        d.append("nombre", c.getNombre());
        d.append("ubicacion", c.getUbicacion());
        d.append("codigo", c.getCodigo());
        d.append("correo", c.getCorreo());
        d.append("telefono", c.getTelefono());
        d.append("premio", c.getPremio());
        return d;
    }

    public Competicion documentToCompeticion(Document d) {
        Competicion c = new Competicion();
        c.setId(d.getObjectId("_id"));
        c.setNombre(d.getString("nombre"));
        c.setUbicacion(d.getString("ubicacion"));
        c.setCodigo(d.getString("codigo"));
        c.setCorreo(d.getString("correo"));
        c.setTelefono(d.getString("telefono"));
        Object premioObj = d.get("premio");
        if (premioObj instanceof Double) c.setPremio((Double) premioObj);
        else if (premioObj instanceof Integer) c.setPremio(((Integer) premioObj).doubleValue());
        return c;
    }

    // ─────────────────────── JUEGOS ───────────────────────

    public void guardarJuego(Juego unJuego) {
        coleccionJuegos.insertOne(juegoToDocument(unJuego));
    }

    public List<Juego> getJuegos() {
        ArrayList<Juego> lista = new ArrayList<>();
        Iterator<Document> it = coleccionJuegos.find().iterator();
        while (it.hasNext()) lista.add(documentToJuego(it.next()));
        return lista;
    }

    public List<Juego> getJuegos(String text) {
        ArrayList<Juego> lista = new ArrayList<>();
        Document query = new Document();
        List<Document> criterios = new ArrayList<>();
        criterios.add(new Document("nombre", new Document("$regex", "/*" + text + "/*")));
        criterios.add(new Document("descripcion", new Document("$regex", "/*" + text + "/*")));
        query.append("$or", criterios);
        Iterator<Document> it = coleccionJuegos.find(query).iterator();
        while (it.hasNext()) lista.add(documentToJuego(it.next()));
        return lista;
    }

    public void modificarJuego(Juego unJuego) {
        coleccionJuegos.replaceOne(new Document("_id", unJuego.getId()), juegoToDocument(unJuego));
    }

    public void borrarJuego(Juego unJuego) {
        coleccionJuegos.deleteOne(new Document("_id", unJuego.getId()));
    }

    public Document juegoToDocument(Juego j) {
        Document d = new Document();
        d.append("nombre", j.getNombre());
        d.append("horaInicio", j.getHoraInicio());
        d.append("duracionMinutos", j.getDuracionMinutos());
        d.append("descripcion", j.getDescripcion());
        d.append("idCompeticion", j.getIdCompeticion());
        return d;
    }

    public Juego documentToJuego(Document d) {
        Juego j = new Juego();
        j.setId(d.getObjectId("_id"));
        j.setNombre(d.getString("nombre"));
        j.setHoraInicio(d.getString("horaInicio"));
        Object durObj = d.get("duracionMinutos");
        if (durObj instanceof Integer) j.setDuracionMinutos((Integer) durObj);
        j.setDescripcion(d.getString("descripcion"));
        j.setIdCompeticion(d.getString("idCompeticion"));
        return j;
    }
}
