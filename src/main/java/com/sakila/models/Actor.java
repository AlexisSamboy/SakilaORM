package com.sakila.models;

import com.sakila.data.DataContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Entidad concreta y final que representa la tabla 'actor' de Sakila.
 */
public final class Actor extends DataContext<Actor> {

    private int actorId;
    private String firstName;
    private String lastName;

    public Actor() {
    }

    public Actor(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public int getActorId() {
        return actorId;
    }

    public void setActorId(int actorId) {
        this.actorId = actorId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Override
    protected String getTableName() {
        return "actor";
    }

    @Override
    protected String getPrimaryKeyColumn() {
        return "actor_id";
    }

    @Override
    protected int getPrimaryKeyValue() {
        return actorId;
    }

    @Override
    protected void setPrimaryKeyValue(int id) {
        this.actorId = id;
    }

    @Override
    protected String getSearchColumn() {
        return "last_name";
    }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO actor (first_name, last_name, active) VALUES (?, ?, ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE actor SET first_name = ?, last_name = ?, active = ? WHERE actor_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps) throws SQLException {
        ps.setString(1, this.firstName);
        ps.setString(2, this.lastName);
        ps.setBoolean(3, this.active);
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps) throws SQLException {
        ps.setString(1, this.firstName);
        ps.setString(2, this.lastName);
        ps.setBoolean(3, this.active);
        ps.setInt(4, this.actorId);
    }

    @Override
    protected Actor mapRow(ResultSet rs) throws SQLException {
        Actor a = new Actor();
        a.setActorId(rs.getInt("actor_id"));
        a.setFirstName(rs.getString("first_name"));
        a.setLastName(rs.getString("last_name"));
        a.setLastUpdate(rs.getTimestamp("last_update"));
        a.setActive(rs.getBoolean("active"));
        return a;
    }

    @Override
    public String toString() {
        return "Actor{id=" + actorId + ", name='" + firstName + " " + lastName + "'}";
    }
}