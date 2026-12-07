package com.sakila.models;

import com.sakila.data.DataContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Entidad concreta y final que representa la tabla intermedia 'film_actor' (agregación Actor + Film).
 */
public final class FilmActor extends DataContext<FilmActor> {

    private Actor objActor;
    private Film objFilm;

    public FilmActor() {
    }

    public FilmActor(Actor objActor, Film objFilm) {
        this.objActor = objActor;
        this.objFilm = objFilm;
    }

    public Actor getObjActor() { return objActor; }
    public void setObjActor(Actor objActor) { this.objActor = objActor; }

    public Film getObjFilm() { return objFilm; }
    public void setObjFilm(Film objFilm) { this.objFilm = objFilm; }

    @Override
    protected String getTableName() { return "film_actor"; }

    @Override
    protected String getPrimaryKeyColumn() { return "actor_id"; }

    @Override
    protected int getPrimaryKeyValue() { return objActor != null ? objActor.getActorId() : 0; }

    @Override
    protected void setPrimaryKeyValue(int id) { /* Llave compuesta (actor_id, film_id) */ }

    @Override
    protected String getSearchColumn() { return "film_id"; }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO film_actor (actor_id, film_id, active) VALUES (?, ?, ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE film_actor SET active = ? WHERE actor_id = ? AND film_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps) throws SQLException {
        ps.setInt(1, this.objActor.getActorId());
        ps.setInt(2, this.objFilm.getFilmId());
        ps.setBoolean(3, this.active);
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps) throws SQLException {
        ps.setBoolean(1, this.active);
        ps.setInt(2, this.objActor.getActorId());
        ps.setInt(3, this.objFilm.getFilmId());
    }

    @Override
    protected FilmActor mapRow(ResultSet rs) throws SQLException {
        FilmActor fa = new FilmActor();
        fa.setObjActor(new Actor().get(rs.getInt("actor_id")));
        fa.setObjFilm(new Film().get(rs.getInt("film_id")));
        fa.setLastUpdate(rs.getTimestamp("last_update"));
        fa.setActive(rs.getBoolean("active"));
        return fa;
    }

    @Override
    public String toString() {
        return "FilmActor{actor=" + (objActor != null ? objActor.getFirstName() + " " + objActor.getLastName() : "N/A") +
               ", film='" + (objFilm != null ? objFilm.getTitle() : "N/A") + "'}";
    }
}