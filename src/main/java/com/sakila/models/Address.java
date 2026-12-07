package com.sakila.models;

import com.sakila.data.DataContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Entidad concreta y final que representa la tabla 'address' con agregación hacia City.
 */
public final class Address extends DataContext<Address> {

    private int addressId;
    private String address;
    private String address2;
    private String district;
    private City objCity; // Agregación de Foreign Key
    private String postalCode;
    private String phone;

    public Address() {
    }

    public Address(String address, String district, City objCity, String postalCode, String phone) {
        this.address = address;
        this.district = district;
        this.objCity = objCity;
        this.postalCode = postalCode;
        this.phone = phone;
    }

    public int getAddressId() {
        return addressId;
    }

    public void setAddressId(int addressId) {
        this.addressId = addressId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress2() {
        return address2;
    }

    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public City getObjCity() {
        return objCity;
    }

    public void setObjCity(City objCity) {
        this.objCity = objCity;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    protected String getTableName() {
        return "address";
    }

    @Override
    protected String getPrimaryKeyColumn() {
        return "address_id";
    }

    @Override
    protected int getPrimaryKeyValue() {
        return addressId;
    }

    @Override
    protected void setPrimaryKeyValue(int id) {
        this.addressId = id;
    }

    @Override
    protected String getSearchColumn() {
        return "address";
    }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO address (address, address2, district, city_id, postal_code, phone, location, active) " +
               "VALUES (?, ?, ?, ?, ?, ?, ST_GeomFromText('POINT(0 0)'), ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE address SET address = ?, address2 = ?, district = ?, city_id = ?, postal_code = ?, phone = ?, active = ? " +
               "WHERE address_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps) throws SQLException {
        ps.setString(1, this.address);
        ps.setString(2, this.address2);
        ps.setString(3, this.district);
        ps.setInt(4, this.objCity.getCityId());
        ps.setString(5, this.postalCode);
        ps.setString(6, this.phone);
        ps.setBoolean(7, this.active);
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps) throws SQLException {
        ps.setString(1, this.address);
        ps.setString(2, this.address2);
        ps.setString(3, this.district);
        ps.setInt(4, this.objCity.getCityId());
        ps.setString(5, this.postalCode);
        ps.setString(6, this.phone);
        ps.setBoolean(7, this.active);
        ps.setInt(8, this.addressId);
    }

    @Override
    protected Address mapRow(ResultSet rs) throws SQLException {
        Address a = new Address();
        a.setAddressId(rs.getInt("address_id"));
        a.setAddress(rs.getString("address"));
        a.setAddress2(rs.getString("address2"));
        a.setDistrict(rs.getString("district"));
        int cityId = rs.getInt("city_id");
        a.setObjCity(new City().get(cityId));
        a.setPostalCode(rs.getString("postal_code"));
        a.setPhone(rs.getString("phone"));
        a.setLastUpdate(rs.getTimestamp("last_update"));
        a.setActive(rs.getBoolean("active"));
        return a;
    }

    @Override
    public String toString() {
        return "Address{id=" + addressId + ", address='" + address + "', city=" + (objCity != null ? objCity.getCity() : "N/A") + "}";
    }
}