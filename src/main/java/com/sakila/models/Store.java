package com.sakila.models;

import com.sakila.data.DataContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Entidad concreta y final que representa la tabla 'store' con agregación hacia Staff y Address.
 */
public final class Store extends DataContext<Store> {

    private int storeId;
    private Staff objManagerStaff;
    private Address objAddress;

    public Store() {
    }

    public Store(int storeId) {
        this.storeId = storeId;
    }

    public Store(Staff objManagerStaff, Address objAddress) {
        this.objManagerStaff = objManagerStaff;
        this.objAddress = objAddress;
    }

    public int getStoreId() { return storeId; }
    public void setStoreId(int storeId) { this.storeId = storeId; }

    public Staff getObjManagerStaff() { return objManagerStaff; }
    public void setObjManagerStaff(Staff objManagerStaff) { this.objManagerStaff = objManagerStaff; }

    public Address getObjAddress() { return objAddress; }
    public void setObjAddress(Address objAddress) { this.objAddress = objAddress; }

    @Override
    protected String getTableName() { return "store"; }

    @Override
    protected String getPrimaryKeyColumn() { return "store_id"; }

    @Override
    protected int getPrimaryKeyValue() { return storeId; }

    @Override
    protected void setPrimaryKeyValue(int id) { this.storeId = id; }

    @Override
    protected String getSearchColumn() { return "store_id"; }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO store (manager_staff_id, address_id, active) VALUES (?, ?, ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE store SET manager_staff_id = ?, address_id = ?, active = ? WHERE store_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps) throws SQLException {
        ps.setInt(1, this.objManagerStaff.getStaffId());
        ps.setInt(2, this.objAddress.getAddressId());
        ps.setBoolean(3, this.active);
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps) throws SQLException {
        ps.setInt(1, this.objManagerStaff.getStaffId());
        ps.setInt(2, this.objAddress.getAddressId());
        ps.setBoolean(3, this.active);
        ps.setInt(4, this.storeId);
    }

    @Override
    protected Store mapRow(ResultSet rs) throws SQLException {
        Store s = new Store();
        s.setStoreId(rs.getInt("store_id"));
        s.setObjManagerStaff(new Staff().get(rs.getInt("manager_staff_id")));
        s.setObjAddress(new Address().get(rs.getInt("address_id")));
        s.setLastUpdate(rs.getTimestamp("last_update"));
        s.setActive(rs.getBoolean("active"));
        return s;
    }

    @Override
    public String toString() {
        return "Store{id=" + storeId + ", address=" + (objAddress != null ? objAddress.getAddress() : "N/A") + "}";
    }
}
