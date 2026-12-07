package com.sakila.models;

import com.sakila.data.DataContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Entidad concreta y final que representa la tabla 'rental' con agregación hacia Inventory, Customer y Staff.
 */
public final class Rental extends DataContext<Rental> {

    private int rentalId;
    private Timestamp rentalDate;
    private Inventory objInventory;
    private Customer objCustomer;
    private Timestamp returnDate;
    private Staff objStaff;

    public Rental() {
    }

    public Rental(Timestamp rentalDate, Inventory objInventory, Customer objCustomer, Staff objStaff) {
        this.rentalDate = rentalDate;
        this.objInventory = objInventory;
        this.objCustomer = objCustomer;
        this.objStaff = objStaff;
    }

    public int getRentalId() { return rentalId; }
    public void setRentalId(int rentalId) { this.rentalId = rentalId; }

    public Timestamp getRentalDate() { return rentalDate; }
    public void setRentalDate(Timestamp rentalDate) { this.rentalDate = rentalDate; }

    public Inventory getObjInventory() { return objInventory; }
    public void setObjInventory(Inventory objInventory) { this.objInventory = objInventory; }

    public Customer getObjCustomer() { return objCustomer; }
    public void setObjCustomer(Customer objCustomer) { this.objCustomer = objCustomer; }

    public Timestamp getReturnDate() { return returnDate; }
    public void setReturnDate(Timestamp returnDate) { this.returnDate = returnDate; }

    public Staff getObjStaff() { return objStaff; }
    public void setObjStaff(Staff objStaff) { this.objStaff = objStaff; }

    @Override
    protected String getTableName() { return "rental"; }

    @Override
    protected String getPrimaryKeyColumn() { return "rental_id"; }

    @Override
    protected int getPrimaryKeyValue() { return rentalId; }

    @Override
    protected void setPrimaryKeyValue(int id) { this.rentalId = id; }

    @Override
    protected String getSearchColumn() { return "rental_date"; }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO rental (rental_date, inventory_id, customer_id, return_date, staff_id, active) " +
               "VALUES (?, ?, ?, ?, ?, ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE rental SET rental_date = ?, inventory_id = ?, customer_id = ?, return_date = ?, staff_id = ?, active = ? " +
               "WHERE rental_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps) throws SQLException {
        ps.setTimestamp(1, this.rentalDate != null ? this.rentalDate : new Timestamp(System.currentTimeMillis()));
        ps.setInt(2, this.objInventory.getInventoryId());
        ps.setInt(3, this.objCustomer.getCustomerId());
        if (this.returnDate != null) {
            ps.setTimestamp(4, this.returnDate);
        } else {
            ps.setNull(4, Types.TIMESTAMP);
        }
        ps.setInt(5, this.objStaff.getStaffId());
        ps.setBoolean(6, this.active);
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps) throws SQLException {
        setInsertParameters(ps);
        ps.setInt(7, this.rentalId);
    }

    @Override
    protected Rental mapRow(ResultSet rs) throws SQLException {
        Rental r = new Rental();
        r.setRentalId(rs.getInt("rental_id"));
        r.setRentalDate(rs.getTimestamp("rental_date"));
        r.setObjInventory(new Inventory().get(rs.getInt("inventory_id")));
        r.setObjCustomer(new Customer().get(rs.getInt("customer_id")));
        r.setReturnDate(rs.getTimestamp("return_date"));
        r.setObjStaff(new Staff().get(rs.getInt("staff_id")));
        r.setLastUpdate(rs.getTimestamp("last_update"));
        r.setActive(rs.getBoolean("active"));
        return r;
    }

    @Override
    public String toString() {
        return "Rental{id=" + rentalId + ", date=" + rentalDate +
               ", customer='" + (objCustomer != null ? objCustomer.getFirstName() + " " + objCustomer.getLastName() : "N/A") +
               "', film='" + (objInventory != null && objInventory.getObjFilm() != null ? objInventory.getObjFilm().getTitle() : "N/A") + "'}";
    }
}