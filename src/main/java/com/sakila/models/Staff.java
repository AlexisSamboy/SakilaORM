package com.sakila.models;

import com.sakila.data.DataContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Entidad concreta y final que representa la tabla 'staff' con agregación hacia Address y Store.
 */
public final class Staff extends DataContext<Staff> {

    private int staffId;
    private String firstName;
    private String lastName;
    private Address objAddress;
    private String email;
    private Store objStore;
    private String username;
    private String password;

    public Staff() {
    }

    public int getStaffId() { return staffId; }
    public void setStaffId(int staffId) { this.staffId = staffId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public Address getObjAddress() { return objAddress; }
    public void setObjAddress(Address objAddress) { this.objAddress = objAddress; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Store getObjStore() { return objStore; }
    public void setObjStore(Store objStore) { this.objStore = objStore; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    protected String getTableName() { return "staff"; }

    @Override
    protected String getPrimaryKeyColumn() { return "staff_id"; }

    @Override
    protected int getPrimaryKeyValue() { return staffId; }

    @Override
    protected void setPrimaryKeyValue(int id) { this.staffId = id; }

    @Override
    protected String getSearchColumn() { return "last_name"; }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO staff (first_name, last_name, address_id, email, store_id, active, username, password) " +
               "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE staff SET first_name = ?, last_name = ?, address_id = ?, email = ?, store_id = ?, active = ?, username = ?, password = ? " +
               "WHERE staff_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps) throws SQLException {
        ps.setString(1, this.firstName);
        ps.setString(2, this.lastName);
        ps.setInt(3, this.objAddress.getAddressId());
        ps.setString(4, this.email);
        ps.setInt(5, this.objStore.getStoreId());
        ps.setBoolean(6, this.active);
        ps.setString(7, this.username);
        ps.setString(8, this.password);
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps) throws SQLException {
        setInsertParameters(ps);
        ps.setInt(9, this.staffId);
    }

    @Override
    protected Staff mapRow(ResultSet rs) throws SQLException {
        Staff st = new Staff();
        st.setStaffId(rs.getInt("staff_id"));
        st.setFirstName(rs.getString("first_name"));
        st.setLastName(rs.getString("last_name"));
        st.setObjAddress(new Address().get(rs.getInt("address_id")));
        st.setEmail(rs.getString("email"));
        st.setObjStore(new Store(rs.getInt("store_id"))); // Evita recursión infinita con Store
        st.setActive(rs.getBoolean("active"));
        st.setUsername(rs.getString("username"));
        st.setPassword(rs.getString("password"));
        st.setLastUpdate(rs.getTimestamp("last_update"));
        return st;
    }

    @Override
    public String toString() {
        return "Staff{id=" + staffId + ", name='" + firstName + " " + lastName + "', user='" + username + "'}";
    }
}