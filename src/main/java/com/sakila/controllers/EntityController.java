package com.sakila.controllers;

import com.sakila.data.DataContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Controlador MVC genérico encargado de gestionar colecciones List y HashMap de las entidades del modelo.
 * @param <T> Tipo de entidad que hereda de DataContext.
 */
public class EntityController<T extends DataContext<T>> {

    protected final T prototype;
    protected List<T> items;
    protected Map<Integer, T> itemMap;

    /**
     * Constructor del controlador genérico.
     * @param prototype Instancia base de la entidad para consultas.
     */
    public EntityController(T prototype) {
        this.prototype = prototype;
        this.items = new ArrayList<>();
        this.itemMap = new HashMap<>();
    }

    /**
     * Carga o sincroniza todos los registros activos desde la base de datos hacia la lista en memoria.
     * @return Lista actualizada de registros.
     */
    public List<T> loadAll() {
        this.items = prototype.get();
        return this.items;
    }

    /**
     * Registra una nueva entidad en la base de datos y la añade a la lista en memoria.
     * @param entity Entidad a insertar.
     * @return true si la operación fue exitosa.
     */
    public boolean create(T entity) {
        if (entity != null && entity.post()) {
            items.add(entity);
            return true;
        }
        return false;
    }

    /**
     * Busca una entidad por su identificador primario.
     * @param id Llave primaria.
     * @return Entidad encontrada o null.
     */
    public T findById(int id) {
        if (itemMap.containsKey(id)) {
            return itemMap.get(id);
        }
        T found = prototype.get(id);
        if (found != null) {
            itemMap.put(id, found);
        }
        return found;
    }

    /**
     * Busca registros por criterio de texto utilizando el método sobrecargado get(String).
     * @param filter Criterio de búsqueda.
     * @return Lista de coincidencias.
     */
    public List<T> search(String filter) {
        return prototype.get(filter);
    }

    /**
     * Actualiza una entidad existente en la base de datos.
     * @param entity Entidad modificada.
     * @return true si se actualizó correctamente.
     */
    public boolean update(T entity) {
        return entity != null && entity.put();
    }

    /**
     * Desactiva (borrado lógico) una entidad en la base de datos y la remueve de la lista activa en memoria.
     * @param entity Entidad a desactivar.
     * @return true si fue marcada como inactiva.
     */
    public boolean delete(T entity) {
        if (entity != null && entity.delete()) {
            items.remove(entity);
            return true;
        }
        return false;
    }

    /**
     * Devuelve la colección actual gestionada en memoria.
     * @return Lista de entidades.
     */
    public List<T> getItems() {
        return items;
    }
}