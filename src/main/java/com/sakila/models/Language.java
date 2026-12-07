package com.sakila.models;

import com.sakila.data.DataContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Entidad concreta y final que representa la tabla 'language' de Sakila.
 */
public final class Language extends DataContext<Language> {

    private int languageId;
    private String name;

    public Language() {
    }

    public Language(String name) {
        this.name = name;
    }

    public int getLanguageId() {
        return languageId;
    }

    public void setLanguageId(int languageId) {
        this.languageId = languageId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    protected String getTableName() {
        return "language";
    }

    @Override
    protected String getPrimaryKeyColumn() {
        return "language_id";
    }

    @Override
    protected int getPrimaryKeyValue() {
        return languageId;
    }

    @Override
    protected void setPrimaryKeyValue(int id) {
        this.languageId = id;
    }

    @Override
    protected String getSearchColumn() {
        return "name";
    }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO language (name, active) VALUES (?, ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE language SET name = ?, active = ? WHERE language_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps) throws SQLException {
        ps.setString(1, this.name);
        ps.setBoolean(2, this.active);
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps) throws SQLException {
        ps.setString(1, this.name);
        ps.setBoolean(2, this.active);
        ps.setInt(3, this.languageId);
    }

    @Override
    protected Language mapRow(ResultSet rs) throws SQLException {
        Language l = new Language();
        l.setLanguageId(rs.getInt("language_id"));
        l.setName(rs.getString("name"));
        l.setLastUpdate(rs.getTimestamp("last_update"));
        l.setActive(rs.getBoolean("active"));
        return l;
    }

    @Override
    public String toString() {
        return "Language{id=" + languageId + ", name='" + name + "'}";
    }
}