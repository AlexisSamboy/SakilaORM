package com.sakila.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Copyright (c) 2026 Alexis V. Samboy Herrera. Todos los derechos reservados.
 * Clase general encargada de gestionar la conexión JDBC hacia la base de datos Sakila.
 */
public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/sakila?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "Alexis*22"; 
    private static Connection connection = null;

    private DatabaseConnection() {
    }

    /**
     * Obtiene una instancia activa de conexión a la base de datos Sakila.
     * @return Objeto Connection de JDBC.
     * @throws SQLException Si ocurre un error al conectar con MySQL.
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return connection;
    }
}