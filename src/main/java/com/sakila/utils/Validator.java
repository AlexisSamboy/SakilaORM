package com.sakila.utils;

import java.util.regex.Pattern;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Clase utilitaria con expresiones regulares (Regex) para validar datos de entrada.
 */
public class Validator {

    private static final Pattern DATE_PATTERN = Pattern.compile("^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^(\\+?\\d{1,3}[- ]?)?(\\(?\\d{3}\\)?[- ]?)?\\d{3}[- ]?\\d{4}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$");
    // Soporta formato cédula dominicana (000-0000000-0 / 11 dígitos) o SSN (000-00-0000)
    private static final Pattern ID_SSN_PATTERN = Pattern.compile("^(\\d{3}-?\\d{7}-?\\d{1}|\\d{3}-?\\d{2}-?\\d{4})$");

    private Validator() {
    }

    /**
     * Valida una fecha en formato YYYY-MM-DD.
     * @param date Cadena de fecha a evaluar.
     * @return true si cumple el formato válido.
     */
    public static boolean isValidDate(String date) {
        return date != null && DATE_PATTERN.matcher(date.trim()).matches();
    }

    /**
     * Valida un número telefónico estándar nacional o internacional.
     * @param phone Número de teléfono.
     * @return true si cumple el patrón.
     */
    public static boolean isValidPhone(String phone) {
        return phone != null && PHONE_PATTERN.matcher(phone.trim()).matches();
    }

    /**
     * Valida una dirección de correo electrónico.
     * @param email Correo electrónico.
     * @return true si el formato es válido.
     */
    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /**
     * Valida una cédula de identidad o número de seguro social (SSN).
     * @param id Documento de identidad.
     * @return true si cumple el formato de cédula o SSN.
     */
    public static boolean isValidIdOrSsn(String id) {
        return id != null && ID_SSN_PATTERN.matcher(id.trim()).matches();
    }
}