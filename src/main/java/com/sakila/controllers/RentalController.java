package com.sakila.controllers;

import com.sakila.models.*;
import java.sql.Timestamp;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Controlador especializado para la gestión de rentas y devoluciones de películas.
 */
public class RentalController extends EntityController<Rental> {

    public RentalController() {
        super(new Rental());
    }

    /**
     * Procesa una nueva renta de película para un cliente y registra opcionalmente el pago inicial.
     * @param inventoryId ID del ejemplar en inventario.
     * @param customerId ID del cliente.
     * @param staffId ID del empleado que atiende.
     * @return true si la renta fue registrada con éxito.
     */
    public boolean rentMovie(int inventoryId, int customerId, int staffId) {
        Inventory inv = new Inventory().get(inventoryId);
        Customer cust = new Customer().get(customerId);
        Staff staff = new Staff().get(staffId);

        if (inv == null || cust == null || staff == null) {
            System.err.println("Datos inválidos (inventario, cliente o empleado no existen).");
            return false;
        }

        Timestamp now = new Timestamp(System.currentTimeMillis());
        Rental rental = new Rental(now, inv, cust, staff);
        if (create(rental)) {
            double amount = inv.getObjFilm().getRentalRate();
            Payment payment = new Payment(cust, staff, rental, amount, now);
            payment.post();
            return true;
        }
        return false;
    }

    /**
     * Registra la devolución de una película rentada marcando la fecha actual.
     * @param rentalId ID de la renta.
     * @return true si se actualizó la fecha de devolución.
     */
    public boolean returnMovie(int rentalId) {
        Rental rental = findById(rentalId);
        if (rental == null) {
            System.err.println("Renta no encontrada con ID: " + rentalId);
            return false;
        }
        rental.setReturnDate(new Timestamp(System.currentTimeMillis()));
        return update(rental);
    }
}