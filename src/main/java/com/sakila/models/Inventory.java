package com.sakila.models;

import com.sakila.data.DataContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Entidad concreta y final que representa la tabla 'inventory' con agregación hacia Film y Store.
 */
public final class Inventory extends DataContext<Inventory> {

    private int inventoryId;
    private Film objFilm;
    private Store objStore;

    public Inventory() {
    }

    public Inventory(Film objFilm, Store objStore) {
        this.objFilm = objFilm;
        this.objStore = objStore;
    }

    public int getInventoryId() { return inventoryId; }
    public void setInventoryId(int inventoryId) { this.inventoryId = inventoryId; }

    public Film getObjFilm() { return objFilm; }
    public void setObjFilm(Film objFilm) { this.objFilm = objFilm; }

    public Store getObjStore() { return objStore; }
    public void setObjStore(Store objStore) { this.objStore = objStore; }

    @Override
    protected String getTableName() { return "inventory"; }

    @Override
    protected String getPrimaryKeyColumn() { return "inventory_id"; }

    @Override
    protected int getPrimaryKeyValue() { return inventoryId; }

    @Override
    protected void setPrimaryKeyValue(int id) { this.inventoryId = id; }

    @Override
    protected String getSearchColumn() { return "inventory_id"; }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO inventory (film_id, store_id, active) VALUES (?, ?, ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE inventory SET film_id = ?, store_id = ?, active = ? WHERE inventory_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps) throws SQLException {
        ps.setInt(1, this.objFilm.getFilmId());
        ps.setInt(2, this.objStore.getStoreId());
        ps.setBoolean(3, this.active);
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps) throws SQLException {
        ps.setInt(1, this.objFilm.getFilmId());
        ps.setInt(2, this.objStore.getStoreId());
        ps.setBoolean(3, this.active);
        ps.setInt(4, this.inventoryId);
    }

    @Override
    protected Inventory mapRow(ResultSet rs) throws SQLException {
        Inventory inv = new Inventory();
        inv.setInventoryId(rs.getInt("inventory_id"));
        inv.setObjFilm(new Film().get(rs.getInt("film_id")));
        inv.setObjStore(new Store().get(rs.getInt("store_id")));
        inv.setLastUpdate(rs.getTimestamp("last_update"));
        inv.setActive(rs.getBoolean("active"));
        return inv;
    }

    @Override
    public String toString() {
        return "Inventory{id=" + inventoryId + ", film='" + (objFilm != null ? objFilm.getTitle() : "N/A") +
               "', store=" + (objStore != null ? objStore.getStoreId() : "N/A") + "}";
    }
}