package com.sakila.models;

import com.sakila.data.DataContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Entidad concreta y final que representa la tabla 'film' con agregación hacia Language.
 */
public final class Film extends DataContext<Film> {

    private int filmId;
    private String title;
    private String description;
    private int releaseYear;
    private Language objLanguage;
    private Language objOriginalLanguage;
    private int rentalDuration;
    private double rentalRate;
    private Integer length;
    private double replacementCost;
    private String rating;
    private String specialFeatures;

    public Film() {
    }

    public Film(String title, String description, int releaseYear, Language objLanguage,
                int rentalDuration, double rentalRate, Integer length, double replacementCost, String rating) {
        this.title = title;
        this.description = description;
        this.releaseYear = releaseYear;
        this.objLanguage = objLanguage;
        this.rentalDuration = rentalDuration;
        this.rentalRate = rentalRate;
        this.length = length;
        this.replacementCost = replacementCost;
        this.rating = rating;
    }

    public int getFilmId() { return filmId; }
    public void setFilmId(int filmId) { this.filmId = filmId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }

    public Language getObjLanguage() { return objLanguage; }
    public void setObjLanguage(Language objLanguage) { this.objLanguage = objLanguage; }

    public Language getObjOriginalLanguage() { return objOriginalLanguage; }
    public void setObjOriginalLanguage(Language objOriginalLanguage) { this.objOriginalLanguage = objOriginalLanguage; }

    public int getRentalDuration() { return rentalDuration; }
    public void setRentalDuration(int rentalDuration) { this.rentalDuration = rentalDuration; }

    public double getRentalRate() { return rentalRate; }
    public void setRentalRate(double rentalRate) { this.rentalRate = rentalRate; }

    public Integer getLength() { return length; }
    public void setLength(Integer length) { this.length = length; }

    public double getReplacementCost() { return replacementCost; }
    public void setReplacementCost(double replacementCost) { this.replacementCost = replacementCost; }

    public String getRating() { return rating; }
    public void setRating(String rating) { this.rating = rating; }

    public String getSpecialFeatures() { return specialFeatures; }
    public void setSpecialFeatures(String specialFeatures) { this.specialFeatures = specialFeatures; }

    @Override
    protected String getTableName() { return "film"; }

    @Override
    protected String getPrimaryKeyColumn() { return "film_id"; }

    @Override
    protected int getPrimaryKeyValue() { return filmId; }

    @Override
    protected void setPrimaryKeyValue(int id) { this.filmId = id; }

    @Override
    protected String getSearchColumn() { return "title"; }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO film (title, description, release_year, language_id, original_language_id, " +
               "rental_duration, rental_rate, length, replacement_cost, rating, special_features, active) " +
               "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE film SET title = ?, description = ?, release_year = ?, language_id = ?, original_language_id = ?, " +
               "rental_duration = ?, rental_rate = ?, length = ?, replacement_cost = ?, rating = ?, special_features = ?, active = ? " +
               "WHERE film_id = ?";
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps) throws SQLException {
        ps.setString(1, this.title);
        ps.setString(2, this.description);
        ps.setInt(3, this.releaseYear);
        ps.setInt(4, this.objLanguage.getLanguageId());
        if (this.objOriginalLanguage != null) {
            ps.setInt(5, this.objOriginalLanguage.getLanguageId());
        } else {
            ps.setNull(5, Types.INTEGER);
        }
        ps.setInt(6, this.rentalDuration);
        ps.setDouble(7, this.rentalRate);
        if (this.length != null) {
            ps.setInt(8, this.length);
        } else {
            ps.setNull(8, Types.INTEGER);
        }
        ps.setDouble(9, this.replacementCost);
        ps.setString(10, this.rating != null ? this.rating : "G");
        ps.setString(11, this.specialFeatures);
        ps.setBoolean(12, this.active);
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps) throws SQLException {
        setInsertParameters(ps);
        ps.setInt(13, this.filmId);
    }

    @Override
    protected Film mapRow(ResultSet rs) throws SQLException {
        Film f = new Film();
        f.setFilmId(rs.getInt("film_id"));
        f.setTitle(rs.getString("title"));
        f.setDescription(rs.getString("description"));
        f.setReleaseYear(rs.getInt("release_year"));
        f.setObjLanguage(new Language().get(rs.getInt("language_id")));
        int origLangId = rs.getInt("original_language_id");
        if (!rs.wasNull()) {
            f.setObjOriginalLanguage(new Language().get(origLangId));
        }
        f.setRentalDuration(rs.getInt("rental_duration"));
        f.setRentalRate(rs.getDouble("rental_rate"));
        int len = rs.getInt("length");
        if (!rs.wasNull()) {
            f.setLength(len);
        }
        f.setReplacementCost(rs.getDouble("replacement_cost"));
        f.setRating(rs.getString("rating"));
        f.setSpecialFeatures(rs.getString("special_features"));
        f.setLastUpdate(rs.getTimestamp("last_update"));
        f.setActive(rs.getBoolean("active"));
        return f;
    }

    @Override
    public String toString() {
        return "Film{id=" + filmId + ", title='" + title + "', year=" + releaseYear +
               ", rate=$" + rentalRate + ", lang=" + (objLanguage != null ? objLanguage.getName() : "N/A") + "}";
    }
}