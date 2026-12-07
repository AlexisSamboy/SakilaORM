package com.sakila.models;

import com.sakila.data.DataContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Entidad concreta y final que representa la tabla 'city' con agregación hacia Country.
 */
public final class City extends DataContext<City> {

    private int cityId;
    private String city;
    private Country objPais; // Agregación de Foreign Key

    public City() {
    }

    public City(String city, Country objPais) {
        this.city = city;
        this.objPais = objPais;
    }

    public int getCityId() {
        return cityId;
    }

    public void setCityId(int cityId) {
        this.cityId = cityId;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Country getObjPais() {
        return objPais;
    }

    public void setObjPais(Country objPais) {
        this.objPais = objPais;
    }

    @Override
    protected String getTableName() {
        return "city";
    }

    @Override
    protected String getPrimaryKeyColumn() {
        return "city_id";
    }

    @Override
    protected int getPrimaryKeyValue() {
        return cityId;
    }

    @Override
    protected void setPrimaryKeyValue(int id) {
        this.cityId = id;
    }

    @Override
    protected String getSearchColumn() {
        return "city";
    }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO city (city, country_id, active) VALUES (?, ?, ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE city SET city = ?, country_id = ?, active = ? WHERE city_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps) throws SQLException {
        ps.setString(1, this.city);
        ps.setInt(2, this.objPais.getCountryId());
        ps.setBoolean(3, this.active);
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps) throws SQLException {
        ps.setString(1, this.city);
        ps.setInt(2, this.objPais.getCountryId());
        ps.setBoolean(3, this.active);
        ps.setInt(4, this.cityId);
    }

    @Override
    protected City mapRow(ResultSet rs) throws SQLException {
        City c = new City();
        c.setCityId(rs.getInt("city_id"));
        c.setCity(rs.getString("city"));
        int countryId = rs.getInt("country_id");
        c.setObjPais(new Country().get(countryId)); // Resuelve la composición
        c.setLastUpdate(rs.getTimestamp("last_update"));
        c.setActive(rs.getBoolean("active"));
        return c;
    }

    @Override
    public String toString() {
        return "City{id=" + cityId + ", city='" + city + "', pais=" + (objPais != null ? objPais.getCountry() : "N/A") + "}";
    }
}