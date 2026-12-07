package com.sakila.controllers;

import com.sakila.models.Film;
import com.sakila.models.Language;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Controlador especializado para la gestión del catálogo de películas (Film).
 */
public class FilmController extends EntityController<Film> {

    public FilmController() {
        super(new Film());
    }

    /**
     * Registra una nueva película validando el idioma y parámetros de renta.
     * @param title Título de la película.
     * @param description Sinopsis.
     * @param releaseYear Año de estreno.
     * @param languageId ID del idioma.
     * @param rentalDuration Duración de renta en días.
     * @param rentalRate Tarifa de renta.
     * @param length Duración en minutos.
     * @param replacementCost Costo de reemplazo.
     * @param rating Clasificación (G, PG, PG-13, R, NC-17).
     * @return true si se creó correctamente.
     */
    public boolean registerFilm(String title, String description, int releaseYear, int languageId,
                                int rentalDuration, double rentalRate, Integer length,
                                double replacementCost, String rating) {
        Language lang = new Language().get(languageId);
        if (lang == null) {
            System.err.println("Idioma no encontrado con ID: " + languageId);
            return false;
        }
        Film film = new Film(title, description, releaseYear, lang, rentalDuration, rentalRate, length, replacementCost, rating);
        return create(film);
    }

    /**
     * Agrupa y cuenta las películas activas por clasificación (Rating) usando HashMap.
     * @return Mapa con la clasificación y la cantidad de películas.
     */
    public Map<String, Integer> countByRating() {
        List<Film> all = loadAll();
        Map<String, Integer> stats = new HashMap<>();
        for (Film f : all) {
            String r = f.getRating() != null ? f.getRating() : "N/A";
            stats.put(r, stats.getOrDefault(r, 0) + 1);
        }
        return stats;
    }
}