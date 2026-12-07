package com.sakila.models;

import com.sakila.data.DataContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Entidad concreta y final que representa la tabla 'country' de Sakila.
 */
public final class Country extends DataContext<Country> {

    private int countryId;
    private String country;

    public Country() {
    }

    public Country(String country) {
        this.country = country;
    }

    public Country(int countryId, String country) {
        this.countryId = countryId;
        this.country = country;
    }

    public int getCountryId() {
        return countryId;
    }

    public void setCountryId(int countryId) {
        this.countryId = countryId;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    protected String getTableName() {
        return "country";
    }

    @Override
    protected String getPrimaryKeyColumn() {
        return "country_id";
    }

    @Override
    protected int getPrimaryKeyValue() {
        return countryId;
    }

    @Override
    protected void setPrimaryKeyValue(int id) {
        this.countryId = id;
    }

    @Override
    protected String getSearchColumn() {
        return "country";
    }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO country (country, active) VALUES (?, ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE country SET country = ?, active = ? WHERE country_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps) throws SQLException {
        ps.setString(1, this.country);
        ps.setBoolean(2, this.active);
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps) throws SQLException {
        ps.setString(1, this.country);
        ps.setBoolean(2, this.active);
        ps.setInt(3, this.countryId);
    }

    @Override
    protected Country mapRow(ResultSet rs) throws SQLException {
        Country c = new Country();
        c.setCountryId(rs.getInt("country_id"));
        c.setCountry(rs.getString("country"));
        c.setLastUpdate(rs.getTimestamp("last_update"));
        c.setActive(rs.getBoolean("active"));
        return c;
    }

    @Override
    public String toString() {
        return "Country{id=" + countryId + ", country='" + country + "'}";
    }
}