package com.almacen;

public class TestLogin {

    public static void main(String[] args) {

        boolean acceso = LoginDAO.login("Larry123", "12345");

        if (acceso) {
            System.out.println("✅ Login correcto");
        } else {
            System.out.println("❌ Usuario o contraseña incorrectos");
        }
    }
}