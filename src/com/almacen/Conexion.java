package com.almacen;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    private static final String URL = "jdbc:mysql://almacenitla-db-itla-3837.e.aivencloud.com:25037/almacenitlafinal?sslMode=REQUIRED";
    private static final String USER = "avnadmin";
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    public static Connection conectar() {
        Connection con = null;

        try {
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conectado correctamente");
        } catch (Exception e) {
            System.out.println("❌ Error de conexión: " + e.getMessage());
        }

        return con;
    }

    public static void cerrar(AutoCloseable... recursos) {
        for (AutoCloseable recurso : recursos) {
            try {
                if (recurso != null) {
                    recurso.close();
                }
            } catch (Exception e) {
                System.out.println("⚠️ Error al cerrar recurso: " + e.getMessage());
            }
        }
    }
}