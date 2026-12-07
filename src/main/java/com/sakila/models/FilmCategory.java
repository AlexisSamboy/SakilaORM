package com.sakila.models;

import com.sakila.data.DataContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Entidad concreta y final que representa la tabla intermedia 'film_category' (agregación Film + Category).
 */
public final class FilmCategory extends DataContext<FilmCategory> {

    private Film objFilm;
    private Category objCategory;

    public FilmCategory() {
    }

    public FilmCategory(Film objFilm, Category objCategory) {
        this.objFilm = objFilm;
        this.objCategory = objCategory;
    }

    public Film getObjFilm() { return objFilm; }
    public void setObjFilm(Film objFilm) { this.objFilm = objFilm; }

    public Category getObjCategory() { return objCategory; }
    public void setObjCategory(Category objCategory) { this.objCategory = objCategory; }

    @Override
    protected String getTableName() { return "film_category"; }

    @Override
    protected String getPrimaryKeyColumn() { return "film_id"; }

    @Override
    protected int getPrimaryKeyValue() { return objFilm != null ? objFilm.getFilmId() : 0; }

    @Override
    protected void setPrimaryKeyValue(int id) { /* Llave compuesta (film_id, category_id) */ }

    @Override
    protected String getSearchColumn() { return "category_id"; }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO film_category (film_id, category_id, active) VALUES (?, ?, ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE film_category SET active = ? WHERE film_id = ? AND category_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps) throws SQLException {
        ps.setInt(1, this.objFilm.getFilmId());
        ps.setInt(2, this.objCategory.getCategoryId());
        ps.setBoolean(3, this.active);
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps) throws SQLException {
        ps.setBoolean(1, this.active);
        ps.setInt(2, this.objFilm.getFilmId());
        ps.setInt(3, this.objCategory.getCategoryId());
    }

    @Override
    protected FilmCategory mapRow(ResultSet rs) throws SQLException {
        FilmCategory fc = new FilmCategory();
        fc.setObjFilm(new Film().get(rs.getInt("film_id")));
        fc.setObjCategory(new Category().get(rs.getInt("category_id")));
        fc.setLastUpdate(rs.getTimestamp("last_update"));
        fc.setActive(rs.getBoolean("active"));
        return fc;
    }

    @Override
    public String toString() {
        return "FilmCategory{film='" + (objFilm != null ? objFilm.getTitle() : "N/A") +
               "', category='" + (objCategory != null ? objCategory.getName() : "N/A") + "'}";
    }
}