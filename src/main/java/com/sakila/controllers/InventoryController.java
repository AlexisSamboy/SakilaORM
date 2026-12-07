package com.sakila.controllers;

import com.sakila.models.Film;
import com.sakila.models.Inventory;
import com.sakila.models.Store;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Controlador especializado para la gestión de copias físicas en inventario por tienda.
 */
public class InventoryController extends EntityController<Inventory> {

    public InventoryController() {
        super(new Inventory());
    }

    /**
     * Añade una nueva copia de película al inventario de una tienda.
     * @param filmId ID de la película.
     * @param storeId ID de la tienda.
     * @return true si se registró en inventario.
     */
    public boolean addStock(int filmId, int storeId) {
        Film film = new Film().get(filmId);
        Store store = new Store().get(storeId);
        if (film == null || store == null) {
            System.err.println("Película o tienda inválida para inventario.");
            return false;
        }
        Inventory inv = new Inventory(film, store);
        return create(inv);
    }
}