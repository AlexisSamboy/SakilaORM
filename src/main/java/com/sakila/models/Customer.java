package com.sakila.models;

import com.sakila.data.DataContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Entidad concreta y final que representa la tabla 'customer' con agregación hacia Store y Address.
 */
public final class Customer extends DataContext<Customer> {

    private int customerId;
    private Store objStore;
    private String firstName;
    private String lastName;
    private String email;
    private Address objAddress;
    private Timestamp createDate;

    public Customer() {
    }

    public Customer(Store objStore, String firstName, String lastName, String email, Address objAddress) {
        this.objStore = objStore;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.objAddress = objAddress;
    }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public Store getObjStore() { return objStore; }
    public void setObjStore(Store objStore) { this.objStore = objStore; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Address getObjAddress() { return objAddress; }
    public void setObjAddress(Address objAddress) { this.objAddress = objAddress; }

    public Timestamp getCreateDate() { return createDate; }
    public void setCreateDate(Timestamp createDate) { this.createDate = createDate; }

    @Override
    protected String getTableName() { return "customer"; }

    @Override
    protected String getPrimaryKeyColumn() { return "customer_id"; }

    @Override
    protected int getPrimaryKeyValue() { return customerId; }

    @Override
    protected void setPrimaryKeyValue(int id) { this.customerId = id; }

    @Override
    protected String getSearchColumn() { return "last_name"; }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO customer (store_id, first_name, last_name, email, address_id, active, create_date) " +
               "VALUES (?, ?, ?, ?, ?, ?, NOW())";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE customer SET store_id = ?, first_name = ?, last_name = ?, email = ?, address_id = ?, active = ? " +
               "WHERE customer_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps) throws SQLException {
        ps.setInt(1, this.objStore.getStoreId());
        ps.setString(2, this.firstName);
        ps.setString(3, this.lastName);
        ps.setString(4, this.email);
        ps.setInt(5, this.objAddress.getAddressId());
        ps.setBoolean(6, this.active);
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps) throws SQLException {
        setInsertParameters(ps);
        ps.setInt(7, this.customerId);
    }

    @Override
    protected Customer mapRow(ResultSet rs) throws SQLException {
        Customer c = new Customer();
        c.setCustomerId(rs.getInt("customer_id"));
        c.setObjStore(new Store().get(rs.getInt("store_id")));
        c.setFirstName(rs.getString("first_name"));
        c.setLastName(rs.getString("last_name"));
        c.setEmail(rs.getString("email"));
        c.setObjAddress(new Address().get(rs.getInt("address_id")));
        c.setActive(rs.getBoolean("active"));
        c.setCreateDate(rs.getTimestamp("create_date"));
        c.setLastUpdate(rs.getTimestamp("last_update"));
        return c;
    }

    @Override
    public String toString() {
        return "Customer{id=" + customerId + ", name='" + firstName + " " + lastName + "', email='" + email + "'}";
    }
}