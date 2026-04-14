package com.almacen;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestDB {

    public static void main(String[] args) {
        try {
            Connection con = Conexion.conectar();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM usuarios");

            System.out.println("USUARIOS:");

            while (rs.next()) {
                System.out.println(
                    rs.getString("UserName") + " - " + rs.getString("Password")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}