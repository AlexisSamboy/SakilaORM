package com.sakila.reports;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Clase encargada de exportar listados genéricos del modelo a formatos CSV y JSON utilizando wildcards <?>.
 */
public class ReportExporter {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private ReportExporter() {
    }

    /**
     * Exporta una lista genérica de cualquier entidad a un archivo JSON.
     * @param data Lista con wildcard <?> de objetos a exportar.
     * @param filePath Ruta de salida del archivo .json.
     * @return true si el archivo se generó correctamente.
     */
    public static boolean exportToJson(List<?> data, String filePath) {
        if (data == null || data.isEmpty()) {
            System.err.println("No hay datos para exportar a JSON.");
            return false;
        }
        try (FileWriter writer = new FileWriter(filePath)) {
            GSON.toJson(data, writer);
            System.out.println("Reporte JSON generado en: " + filePath);
            return true;
        } catch (IOException e) {
            System.err.println("Error al exportar JSON: " + e.getMessage());
            return false;
        }
    }

    /**
     * Exporta una lista genérica de cualquier entidad a un archivo CSV inspeccionando sus atributos.
     * @param data Lista con wildcard <?> de objetos a exportar.
     * @param filePath Ruta de salida del archivo .csv.
     * @return true si el archivo se generó correctamente.
     */
    public static boolean exportToCsv(List<?> data, String filePath) {
        if (data == null || data.isEmpty()) {
            System.err.println("No hay datos para exportar a CSV.");
            return false;
        }
        Class<?> clazz = data.get(0).getClass();
        Field[] fields = clazz.getDeclaredFields();

        try (FileWriter writer = new FileWriter(filePath)) {
            // Encabezados
            List<String> headers = new ArrayList<>();
            for (Field f : fields) {
                headers.add(f.getName());
            }
            writer.write(String.join(",", headers) + "\n");

            // Filas
            for (Object item : data) {
                List<String> values = new ArrayList<>();
                for (Field f : fields) {
                    f.setAccessible(true);
                    Object val = f.get(item);
                    String cleanVal = (val != null ? val.toString().replace(",", ";").replace("\n", " ") : "");
                    values.add("\"" + cleanVal + "\"");
                }
                writer.write(String.join(",", values) + "\n");
            }
            System.out.println("Reporte CSV generado en: " + filePath);
            return true;
        } catch (IOException | IllegalAccessException e) {
            System.err.println("Error al exportar CSV: " + e.getMessage());
            return false;
        }
    }
}