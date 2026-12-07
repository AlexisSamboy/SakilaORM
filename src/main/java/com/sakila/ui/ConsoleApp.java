package com.sakila.ui;

import com.sakila.controllers.*;
import com.sakila.models.*;
import com.sakila.reports.ReportExporter;
import com.sakila.reports.StatisticsService;
import com.sakila.utils.Validator;

import java.util.List;
import java.util.Scanner;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Interfaz de usuario por consola (UI) para operar el ORM/CRUD de Sakila,
 * reportes CSV/JSON y estadísticas de negocio.
 */
public class ConsoleApp {

    private static final Scanner scanner = new Scanner(System.in);

    private static final EntityController<Country> countryCtrl = new EntityController<>(new Country());
    private static final EntityController<City> cityCtrl = new EntityController<>(new City());
    private static final EntityController<Actor> actorCtrl = new EntityController<>(new Actor());
    private static final EntityController<Customer> customerCtrl = new EntityController<>(new Customer());
    private static final FilmController filmCtrl = new FilmController();
    private static final InventoryController inventoryCtrl = new InventoryController();
    private static final RentalController rentalCtrl = new RentalController();
    private static final StatisticsService statsService = new StatisticsService();

    public static void main(String[] args) {
        int option;
        do {
            System.out.println("\n=======================================================");
            System.out.println("   SAKILA ORM DATA MANAGER - INF514 (UASD)");
            System.out.println("=======================================================");
            System.out.println("1. Gestión de Países y Ciudades (Composición)");
            System.out.println("2. Gestión de Actores");
            System.out.println("3. Gestión de Películas (Films)");
            System.out.println("4. Gestión de Clientes (Validación Regex)");
            System.out.println("5. Gestión de Inventario");
            System.out.println("6. Gestión de Rentas y Devoluciones");
            System.out.println("7. Exportar Reportes (CSV y JSON)");
            System.out.println("8. Estadísticas y Aging de Cuentas por Cobrar");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            option = readInt();

            switch (option) {
                case 1 -> menuLocations();
                case 2 -> menuActors();
                case 3 -> menuFilms();
                case 4 -> menuCustomers();
                case 5 -> menuInventory();
                case 6 -> menuRentals();
                case 7 -> menuExportReports();
                case 8 -> menuStatistics();
                case 0 -> System.out.println("Saliendo del sistema Sakila ORM...");
                default -> System.out.println("Opción inválida.");
            }
        } while (option != 0);
    }

    // --- 1. PAÍSES Y CIUDADES ---
    private static void menuLocations() {
        System.out.println("\n--- GESTIÓN DE PAÍSES Y CIUDADES ---");
        System.out.println("1. Listar Países (primeros 15)");
        System.out.println("2. Crear País");
        System.out.println("3. Buscar Ciudad por ID (muestra País compuesto)");
        System.out.println("4. Crear Ciudad (asociada a País)");
        System.out.println("5. Desactivar Ciudad (Delete lógico)");
        System.out.print("Opción: ");
        int op = readInt();

        switch (op) {
            case 1 -> countryCtrl.loadAll().stream().limit(15).forEach(System.out::println);
            case 2 -> {
                System.out.print("Nombre del país: ");
                String name = scanner.nextLine();
                Country c = new Country(name);
                System.out.println(countryCtrl.create(c) ? "País guardado con ID: " + c.getCountryId() : "Error al guardar.");
            }
            case 3 -> {
                System.out.print("ID de la ciudad: ");
                City city = cityCtrl.findById(readInt());
                System.out.println(city != null ? city : "Ciudad no encontrada.");
            }
            case 4 -> {
                System.out.print("Nombre de la ciudad: ");
                String cityName = scanner.nextLine();
                System.out.print("ID del País al que pertenece: ");
                Country pais = countryCtrl.findById(readInt());
                if (pais == null) {
                    System.out.println("País no encontrado.");
                    return;
                }
                City newCity = new City(cityName, pais);
                System.out.println(cityCtrl.create(newCity) ? "Ciudad creada: " + newCity : "Error al crear.");
            }
            case 5 -> {
                System.out.print("ID de la ciudad a desactivar: ");
                City city = cityCtrl.findById(readInt());
                if (city != null && cityCtrl.delete(city)) {
                    System.out.println("Ciudad marcada como inactiva.");
                } else {
                    System.out.println("No se pudo desactivar.");
                }
            }
        }
    }

    // --- 2. ACTORES ---
    private static void menuActors() {
        System.out.println("\n--- GESTIÓN DE ACTORES ---");
        System.out.println("1. Buscar Actor por apellido");
        System.out.println("2. Registrar Actor");
        System.out.println("3. Actualizar Actor");
        System.out.println("4. Desactivar Actor (Delete lógico)");
        System.out.print("Opción: ");
        int op = readInt();

        switch (op) {
            case 1 -> {
                System.out.print("Apellido a buscar: ");
                actorCtrl.search(scanner.nextLine()).forEach(System.out::println);
            }
            case 2 -> {
                System.out.print("Nombre: ");
                String fn = scanner.nextLine();
                System.out.print("Apellido: ");
                String ln = scanner.nextLine();
                Actor a = new Actor(fn, ln);
                System.out.println(actorCtrl.create(a) ? "Actor creado con ID: " + a.getActorId() : "Error.");
            }
            case 3 -> {
                System.out.print("ID del actor a actualizar: ");
                Actor a = actorCtrl.findById(readInt());
                if (a == null) { System.out.println("No encontrado."); return; }
                System.out.print("Nuevo nombre (" + a.getFirstName() + "): ");
                a.setFirstName(scanner.nextLine());
                System.out.print("Nuevo apellido (" + a.getLastName() + "): ");
                a.setLastName(scanner.nextLine());
                System.out.println(actorCtrl.update(a) ? "Actualizado correctamente." : "Error al actualizar.");
            }
            case 4 -> {
                System.out.print("ID del actor a desactivar: ");
                Actor a = actorCtrl.findById(readInt());
                System.out.println(a != null && actorCtrl.delete(a) ? "Actor desactivado." : "Error.");
            }
        }
    }

    // --- 3. PELÍCULAS ---
    private static void menuFilms() {
        System.out.println("\n--- GESTIÓN DE PELÍCULAS (FILM) ---");
        System.out.println("1. Buscar película por título");
        System.out.println("2. Registrar nueva película");
        System.out.println("3. Estadística rápida por Rating (HashMap)");
        System.out.print("Opción: ");
        int op = readInt();

        switch (op) {
            case 1 -> {
                System.out.print("Título: ");
                filmCtrl.search(scanner.nextLine()).forEach(System.out::println);
            }
            case 2 -> {
                System.out.print("Título: ");
                String title = scanner.nextLine();
                System.out.print("Descripción: ");
                String desc = scanner.nextLine();
                System.out.print("Año de estreno (ej. 2024): ");
                int year = readInt();
                System.out.print("ID de idioma (1 = English): ");
                int langId = readInt();
                System.out.print("Tarifa de renta (ej. 4.99): ");
                double rate = readDouble();
                System.out.print("Clasificación (G, PG, PG-13, R, NC-17): ");
                String rating = scanner.nextLine();

                boolean ok = filmCtrl.registerFilm(title, desc, year, langId, 3, rate, 120, 19.99, rating);
                System.out.println(ok ? "Película registrada con éxito." : "Error al registrar película.");
            }
            case 3 -> System.out.println("Películas por clasificación: " + filmCtrl.countByRating());
        }
    }

    // --- 4. CLIENTES ---
    private static void menuCustomers() {
        System.out.println("\n--- GESTIÓN DE CLIENTES ---");
        System.out.println("1. Buscar cliente por apellido");
        System.out.println("2. Registrar cliente (con validación Regex)");
        System.out.println("3. Desactivar cliente (Delete lógico)");
        System.out.print("Opción: ");
        int op = readInt();

        switch (op) {
            case 1 -> {
                System.out.print("Apellido: ");
                customerCtrl.search(scanner.nextLine()).forEach(System.out::println);
            }
            case 2 -> {
                System.out.print("Nombre: ");
                String fn = scanner.nextLine();
                System.out.print("Apellido: ");
                String ln = scanner.nextLine();
                System.out.print("Correo electrónico: ");
                String email = scanner.nextLine();
                if (!Validator.isValidEmail(email)) {
                    System.out.println("Correo inválido según expresión regular.");
                    return;
                }
                System.out.print("Cédula o SSN (ej. 001-0000000-1): ");
                String doc = scanner.nextLine();
                if (!Validator.isValidIdOrSsn(doc)) {
                    System.out.println("Formato de Cédula/SSN inválido.");
                    return;
                }
                System.out.print("ID de Tienda (1 o 2): ");
                Store store = new Store().get(readInt());
                System.out.print("ID de Dirección (ej. 5): ");
                Address addr = new Address().get(readInt());

                if (store == null || addr == null) {
                    System.out.println("Tienda o dirección inválida.");
                    return;
                }
                Customer c = new Customer(store, fn, ln, email, addr);
                System.out.println(customerCtrl.create(c) ? "Cliente registrado: " + c : "Error al guardar.");
            }
            case 3 -> {
                System.out.print("ID de cliente a desactivar: ");
                Customer c = customerCtrl.findById(readInt());
                System.out.println(c != null && customerCtrl.delete(c) ? "Cliente desactivado." : "Error.");
            }
        }
    }

    // --- 5. INVENTARIO ---
    private static void menuInventory() {
        System.out.println("\n--- GESTIÓN DE INVENTARIO ---");
        System.out.println("1. Buscar ejemplar por ID");
        System.out.println("2. Agregar copia de película a tienda");
        System.out.print("Opción: ");
        int op = readInt();

        if (op == 1) {
            System.out.print("ID de inventario: ");
            Inventory inv = inventoryCtrl.findById(readInt());
            System.out.println(inv != null ? inv : "No encontrado.");
        } else if (op == 2) {
            System.out.print("ID de película: ");
            int filmId = readInt();
            System.out.print("ID de tienda (1 o 2): ");
            int storeId = readInt();
            System.out.println(inventoryCtrl.addStock(filmId, storeId) ? "Stock añadido." : "Error.");
        }
    }

    // --- 6. RENTAS ---
    private static void menuRentals() {
        System.out.println("\n--- GESTIÓN DE RENTAS Y DEVOLUCIONES ---");
        System.out.println("1. Consultar renta por ID");
        System.out.println("2. Registrar nueva renta (genera pago)");
        System.out.println("3. Registrar devolución de película");
        System.out.print("Opción: ");
        int op = readInt();

        switch (op) {
            case 1 -> {
                System.out.print("ID de renta: ");
                Rental r = rentalCtrl.findById(readInt());
                System.out.println(r != null ? r : "Renta no encontrada.");
            }
            case 2 -> {
                System.out.print("ID de inventario: ");
                int invId = readInt();
                System.out.print("ID de cliente: ");
                int custId = readInt();
                System.out.print("ID de empleado (Staff 1 o 2): ");
                int staffId = readInt();
                System.out.println(rentalCtrl.rentMovie(invId, custId, staffId) ? "Renta y pago registrados." : "Error.");
            }
            case 3 -> {
                System.out.print("ID de renta a devolver: ");
                System.out.println(rentalCtrl.returnMovie(readInt()) ? "Devolución registrada." : "Error.");
            }
        }
    }

    // --- 7. EXPORTAR CSV / JSON ---
    private static void menuExportReports() {
        System.out.println("\n--- EXPORTAR REPORTES A CSV Y JSON ---");
        System.out.println("1. Exportar Países (Country)");
        System.out.println("2. Exportar Actores (Actor)");
        System.out.println("3. Exportar Películas (Film)");
        System.out.print("Seleccione tabla: ");
        int op = readInt();

        List<?> data = switch (op) {
            case 1 -> countryCtrl.loadAll();
            case 2 -> actorCtrl.loadAll();
            case 3 -> filmCtrl.loadAll();
            default -> null;
        };

        String baseName = switch (op) {
            case 1 -> "reporte_paises";
            case 2 -> "reporte_actores";
            case 3 -> "reporte_peliculas";
            default -> null;
        };

        if (data != null && baseName != null) {
            ReportExporter.exportToCsv(data, baseName + ".csv");
            ReportExporter.exportToJson(data, baseName + ".json");
        }
    }

    // --- 8. ESTADÍSTICAS ---
    private static void menuStatistics() {
        System.out.println("\n--- ESTADÍSTICAS Y AGING ---");
        System.out.println("1. Películas en inventario por tienda");
        System.out.println("2. Actores y películas en las que participan");
        System.out.println("3. Rentas por Tienda / Ciudad / País / Cliente");
        System.out.println("4. Pagos y cobranzas por Tienda / Ciudad / País / Cliente");
        System.out.println("5. Aging de cuentas por cobrar");
        System.out.print("Opción: ");
        int op = readInt();

        switch (op) {
            case 1 -> statsService.printInventoryStats();
            case 2 -> statsService.printActorFilmStats();
            case 3 -> {
                System.out.print("Agrupar por (store / city / country / customer): ");
                statsService.printRentalStatsBy(scanner.nextLine());
            }
            case 4 -> {
                System.out.print("Agrupar por (store / city / country / customer): ");
                statsService.printPaymentStatsBy(scanner.nextLine());
            }
            case 5 -> statsService.printAccountsReceivableAging();
        }
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un número entero válido: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un número decimal válido: ");
            }
        }
    }
}