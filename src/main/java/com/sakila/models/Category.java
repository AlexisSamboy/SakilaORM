package com.sakila.models;

import com.sakila.data.DataContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Entidad concreta y final que representa la tabla 'category' de Sakila.
 */
public final class Category extends DataContext<Category> {

    private int categoryId;
    private String name;

    public Category() {
    }

    public Category(String name) {
        this.name = name;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    protected String getTableName() {
        return "category";
    }

    @Override
    protected String getPrimaryKeyColumn() {
        return "category_id";
    }

    @Override
    protected int getPrimaryKeyValue() {
        return categoryId;
    }

    @Override
    protected void setPrimaryKeyValue(int id) {
        this.categoryId = id;
    }

    @Override
    protected String getSearchColumn() {
        return "name";
    }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO category (name, active) VALUES (?, ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE category SET name = ?, active = ? WHERE category_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps) throws SQLException {
        ps.setString(1, this.name);
        ps.setBoolean(2, this.active);
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps) throws SQLException {
        ps.setString(1, this.name);
        ps.setBoolean(2, this.active);
        ps.setInt(3, this.categoryId);
    }

    @Override
    protected Category mapRow(ResultSet rs) throws SQLException {
        Category c = new Category();
        c.setCategoryId(rs.getInt("category_id"));
        c.setName(rs.getString("name"));
        c.setLastUpdate(rs.getTimestamp("last_update"));
        c.setActive(rs.getBoolean("active"));
        return c;
    }

    @Override
    public String toString() {
        return "Category{id=" + categoryId + ", name='" + name + "'}";
    }
}