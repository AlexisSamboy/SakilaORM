package com.sakila.data;

import java.util.List;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Interfaz estándar CRUD para el manejo de datos del ORM Sakila.
 * @param <T> Tipo de entidad del modelo.
 */
public interface iDatapost<T> {

    /**
     * Inserta un nuevo registro en la base de datos.
     * @return true si la inserción fue exitosa.
     */
    boolean post();

    /**
     * Obtiene todos los registros activos de la tabla.
     * @return Lista de objetos de tipo T.
     */
    List<T> get();

    /**
     * Busca un registro específico por su llave primaria (Overload).
     * @param id Identificador único del registro.
     * @return Instancia encontrada o null si no existe.
     */
    T get(int id);

    /**
     * Busca registros que coincidan con un criterio de texto (Overload).
     * @param filter Texto o filtro de búsqueda.
     * @return Lista de coincidencias.
     */
    List<T> get(String filter);

    /**
     * Actualiza los datos de un registro existente en la base de datos.
     * @return true si la actualización fue exitosa.
     */
    boolean put();

    /**
     * Realiza un borrado lógico marcando el registro como inactivo (active = 0).
     * @return true si el registro fue marcado como inactivo.
     */
    boolean delete();
}