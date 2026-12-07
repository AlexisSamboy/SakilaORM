package com.sakila.models;

import com.sakila.data.DataContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Entidad concreta y final que representa la tabla 'payment' con agregación hacia Customer, Staff y Rental.
 */
public final class Payment extends DataContext<Payment> {

    private int paymentId;
    private Customer objCustomer;
    private Staff objStaff;
    private Rental objRental;
    private double amount;
    private Timestamp paymentDate;

    public Payment() {
    }

    public Payment(Customer objCustomer, Staff objStaff, Rental objRental, double amount, Timestamp paymentDate) {
        this.objCustomer = objCustomer;
        this.objStaff = objStaff;
        this.objRental = objRental;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    public int getPaymentId() { return paymentId; }
    public void setPaymentId(int paymentId) { this.paymentId = paymentId; }

    public Customer getObjCustomer() { return objCustomer; }
    public void setObjCustomer(Customer objCustomer) { this.objCustomer = objCustomer; }

    public Staff getObjStaff() { return objStaff; }
    public void setObjStaff(Staff objStaff) { this.objStaff = objStaff; }

    public Rental getObjRental() { return objRental; }
    public void setObjRental(Rental objRental) { this.objRental = objRental; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public Timestamp getPaymentDate() { return paymentDate; }
    public void setPaymentDate(Timestamp paymentDate) { this.paymentDate = paymentDate; }

    @Override
    protected String getTableName() { return "payment"; }

    @Override
    protected String getPrimaryKeyColumn() { return "payment_id"; }

    @Override
    protected int getPrimaryKeyValue() { return paymentId; }

    @Override
    protected void setPrimaryKeyValue(int id) { this.paymentId = id; }

    @Override
    protected String getSearchColumn() { return "payment_date"; }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO payment (customer_id, staff_id, rental_id, amount, payment_date, active) " +
               "VALUES (?, ?, ?, ?, ?, ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE payment SET customer_id = ?, staff_id = ?, rental_id = ?, amount = ?, payment_date = ?, active = ? " +
               "WHERE payment_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps) throws SQLException {
        ps.setInt(1, this.objCustomer.getCustomerId());
        ps.setInt(2, this.objStaff.getStaffId());
        if (this.objRental != null) {
            ps.setInt(3, this.objRental.getRentalId());
        } else {
            ps.setNull(3, Types.INTEGER);
        }
        ps.setDouble(4, this.amount);
        ps.setTimestamp(5, this.paymentDate != null ? this.paymentDate : new Timestamp(System.currentTimeMillis()));
        ps.setBoolean(6, this.active);
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps) throws SQLException {
        setInsertParameters(ps);
        ps.setInt(7, this.paymentId);
    }

    @Override
    protected Payment mapRow(ResultSet rs) throws SQLException {
        Payment p = new Payment();
        p.setPaymentId(rs.getInt("payment_id"));
        p.setObjCustomer(new Customer().get(rs.getInt("customer_id")));
        p.setObjStaff(new Staff().get(rs.getInt("staff_id")));
        int rentalId = rs.getInt("rental_id");
        if (!rs.wasNull()) {
            p.setObjRental(new Rental().get(rentalId));
        }
        p.setAmount(rs.getDouble("amount"));
        p.setPaymentDate(rs.getTimestamp("payment_date"));
        p.setLastUpdate(rs.getTimestamp("last_update"));
        p.setActive(rs.getBoolean("active"));
        return p;
    }

    @Override
    public String toString() {
        return "Payment{id=" + paymentId + ", amount=$" + amount + ", date=" + paymentDate +
               ", customer='" + (objCustomer != null ? objCustomer.getFirstName() + " " + objCustomer.getLastName() : "N/A") + "'}";
    }
}