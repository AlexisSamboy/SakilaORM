package com.sakila.reports;

import com.sakila.data.DatabaseConnection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Servicio de estadísticas y análisis financiero (Totales, Promedios y Aging de cuentas por cobrar).
 */
public class StatisticsService {

    /**
     * Muestra el resumen estadístico de películas en inventario por tienda.
     */
    public void printInventoryStats() {
        String sql = "SELECT s.store_id, c.city, co.country, COUNT(i.inventory_id) AS total_copias, " +
                     "COUNT(DISTINCT i.film_id) AS titulos_unicos, ROUND(AVG(f.rental_rate), 2) AS tarifa_promedio " +
                     "FROM inventory i " +
                     "JOIN store s ON i.store_id = s.store_id " +
                     "JOIN address a ON s.address_id = a.address_id " +
                     "JOIN city c ON a.city_id = c.city_id " +
                     "JOIN country co ON c.country_id = co.country_id " +
                     "JOIN film f ON i.film_id = f.film_id " +
                     "WHERE i.active = 1 " +
                     "GROUP BY s.store_id, c.city, co.country";
        executeAndPrint("ESTADÍSTICAS DE INVENTARIO POR TIENDA", sql);
    }

    /**
     * Muestra el top de actores y la cantidad de películas en las que participan.
     */
    public void printActorFilmStats() {
        String sql = "SELECT a.actor_id, CONCAT(a.first_name, ' ', a.last_name) AS actor, " +
                     "COUNT(fa.film_id) AS total_peliculas, ROUND(AVG(f.rental_rate), 2) AS tarifa_promedio " +
                     "FROM actor a " +
                     "JOIN film_actor fa ON a.actor_id = fa.actor_id " +
                     "JOIN film f ON fa.film_id = f.film_id " +
                     "WHERE a.active = 1 " +
                     "GROUP BY a.actor_id, actor " +
                     "ORDER BY total_peliculas DESC LIMIT 15";
        executeAndPrint("TOP 15 ACTORES Y PARTICIPACIÓN EN PELÍCULAS", sql);
    }

    /**
     * Muestra estadísticas de rentas (Total y Promedio) agrupadas por tienda, ciudad, país o cliente.
     * @param groupBy Criterio: "store", "city", "country", o "customer".
     */
    public void printRentalStatsBy(String groupBy) {
        String selectCol;
        String groupCol;
        switch (groupBy.toLowerCase()) {
            case "city":
                selectCol = "ci.city AS agrupacion";
                groupCol = "ci.city";
                break;
            case "country":
                selectCol = "co.country AS agrupacion";
                groupCol = "co.country";
                break;
            case "customer":
                selectCol = "CONCAT(cu.first_name, ' ', cu.last_name) AS agrupacion";
                groupCol = "cu.customer_id, agrupacion";
                break;
            default:
                selectCol = "CONCAT('Tienda #', s.store_id) AS agrupacion";
                groupCol = "s.store_id";
                break;
        }

        String sql = "SELECT " + selectCol + ", COUNT(r.rental_id) AS total_rentas, " +
                     "ROUND(AVG(DATEDIFF(IFNULL(r.return_date, NOW()), r.rental_date)), 1) AS promedio_dias_renta " +
                     "FROM rental r " +
                     "JOIN customer cu ON r.customer_id = cu.customer_id " +
                     "JOIN store s ON cu.store_id = s.store_id " +
                     "JOIN address a ON cu.address_id = a.address_id " +
                     "JOIN city ci ON a.city_id = ci.city_id " +
                     "JOIN country co ON ci.country_id = co.country_id " +
                     "WHERE r.active = 1 " +
                     "GROUP BY " + groupCol + " ORDER BY total_rentas DESC LIMIT 15";
        executeAndPrint("ESTADÍSTICAS DE RENTAS POR " + groupBy.toUpperCase(), sql);
    }

    /**
     * Muestra estadísticas de pagos/cobranzas (Total y Promedio) agrupadas por tienda, ciudad, país o cliente.
     * @param groupBy Criterio: "store", "city", "country", o "customer".
     */
    public void printPaymentStatsBy(String groupBy) {
        String selectCol;
        String groupCol;
        switch (groupBy.toLowerCase()) {
            case "city":
                selectCol = "ci.city AS agrupacion";
                groupCol = "ci.city";
                break;
            case "country":
                selectCol = "co.country AS agrupacion";
                groupCol = "co.country";
                break;
            case "customer":
                selectCol = "CONCAT(cu.first_name, ' ', cu.last_name) AS agrupacion";
                groupCol = "cu.customer_id, agrupacion";
                break;
            default:
                selectCol = "CONCAT('Tienda #', s.store_id) AS agrupacion";
                groupCol = "s.store_id";
                break;
        }

        String sql = "SELECT " + selectCol + ", COUNT(p.payment_id) AS cantidad_pagos, " +
                     "ROUND(SUM(p.amount), 2) AS total_cobrado, ROUND(AVG(p.amount), 2) AS promedio_pago " +
                     "FROM payment p " +
                     "JOIN customer cu ON p.customer_id = cu.customer_id " +
                     "JOIN store s ON cu.store_id = s.store_id " +
                     "JOIN address a ON cu.address_id = a.address_id " +
                     "JOIN city ci ON a.city_id = ci.city_id " +
                     "JOIN country co ON ci.country_id = co.country_id " +
                     "WHERE p.active = 1 " +
                     "GROUP BY " + groupCol + " ORDER BY total_cobrado DESC LIMIT 15";
        executeAndPrint("ESTADÍSTICAS DE PAGOS/COBRANZAS POR " + groupBy.toUpperCase(), sql);
    }

    /**
     * Calcula el Aging de cuentas por cobrar (rentas sin devolver o con saldo pendiente agrupadas por antigüedad).
     */
    public void printAccountsReceivableAging() {
        String sql = "SELECT " +
                     "CASE " +
                     "  WHEN DATEDIFF(NOW(), r.rental_date) <= 30 THEN '0-30 días' " +
                     "  WHEN DATEDIFF(NOW(), r.rental_date) BETWEEN 31 AND 60 THEN '31-60 días' " +
                     "  WHEN DATEDIFF(NOW(), r.rental_date) BETWEEN 61 AND 90 THEN '61-90 días' " +
                     "  ELSE 'Más de 90 días' " +
                     "END AS rango_antiguedad, " +
                     "COUNT(r.rental_id) AS rentas_pendientes, " +
                     "ROUND(SUM(f.rental_rate), 2) AS monto_estimado_cobrar, " +
                     "ROUND(AVG(f.rental_rate), 2) AS promedio_por_cuenta " +
                     "FROM rental r " +
                     "JOIN inventory i ON r.inventory_id = i.inventory_id " +
                     "JOIN film f ON i.film_id = f.film_id " +
                     "WHERE r.return_date IS NULL AND r.active = 1 " +
                     "GROUP BY rango_antiguedad ORDER BY rango_antiguedad";
        executeAndPrint("AGING DE CUENTAS POR COBRAR (RENTAS ACTIVAS SIN DEVOLVER)", sql);
    }

    private void executeAndPrint(String title, String sql) {
        System.out.println("\n=======================================================");
        System.out.println(" " + title);
        System.out.println("=======================================================");
        try (PreparedStatement ps = DatabaseConnection.getConnection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int cols = rs.getMetaData().getColumnCount();
            while (rs.next()) {
                StringBuilder row = new StringBuilder();
                for (int i = 1; i <= cols; i++) {
                    row.append(rs.getMetaData().getColumnLabel(i))
                       .append(": ")
                       .append(rs.getObject(i))
                       .append(" | ");
                }
                System.out.println(row);
            }
        } catch (SQLException e) {
            System.err.println("Error ejecutando reporte: " + e.getMessage());
        }
    }
}