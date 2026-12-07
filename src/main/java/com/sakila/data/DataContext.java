package com.sakila.data;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Padre abstracto híbrido que implementa la lógica CRUD concreta con métodos final.
 * @param <T> Entidad concreta que hereda de DataContext.
 */
public abstract class DataContext<T extends DataContext<T>> implements iDatapost<T> {

    protected Timestamp lastUpdate;
    protected boolean active = true;

    public Timestamp getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(Timestamp lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Métodos abstractos protegidos de configuración por tabla (implementados por cada hijo)
    protected abstract String getTableName();
    protected abstract String getPrimaryKeyColumn();
    protected abstract int getPrimaryKeyValue();
    protected abstract void setPrimaryKeyValue(int id);
    protected abstract String getSearchColumn();
    protected abstract String getInsertSql();
    protected abstract String getUpdateSql();
    protected abstract void setInsertParameters(PreparedStatement ps) throws SQLException;
    protected abstract void setUpdateParameters(PreparedStatement ps) throws SQLException;
    protected abstract T mapRow(ResultSet rs) throws SQLException;

    @Override
    public final boolean post() {
        try (PreparedStatement ps = DatabaseConnection.getConnection()
                .prepareStatement(getInsertSql(), Statement.RETURN_GENERATED_KEYS)) {
            setInsertParameters(ps);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        setPrimaryKeyValue(keys.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error en POST (" + getTableName() + "): " + e.getMessage());
        }
        return false;
    }

    @Override
    public final List<T> get() {
        List<T> list = new ArrayList<>();
        String sql = "SELECT * FROM " + getTableName() + " WHERE active = 1";
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error en GET ALL (" + getTableName() + "): " + e.getMessage());
        }
        return list;
    }

    @Override
    public final T get(int id) {
        String sql = "SELECT * FROM " + getTableName() + " WHERE " + getPrimaryKeyColumn() + " = ? AND active = 1";
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en GET BY ID (" + getTableName() + "): " + e.getMessage());
        }
        return null;
    }

    @Override
    public final List<T> get(String filter) {
        List<T> list = new ArrayList<>();
        String sql = "SELECT * FROM " + getTableName() + " WHERE " + getSearchColumn() + " LIKE ? AND active = 1";
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, "%" + filter + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en GET FILTER (" + getTableName() + "): " + e.getMessage());
        }
        return list;
    }

    @Override
    public final boolean put() {
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(getUpdateSql())) {
            setUpdateParameters(ps);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error en PUT (" + getTableName() + "): " + e.getMessage());
        }
        return false;
    }

    @Override
    public final boolean delete() {
        String sql = "UPDATE " + getTableName() + " SET active = 0 WHERE " + getPrimaryKeyColumn() + " = ?";
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, getPrimaryKeyValue());
            if (ps.executeUpdate() > 0) {
                this.active = false;
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error en DELETE lógico (" + getTableName() + "): " + e.getMessage());
        }
        return false;
    }
}