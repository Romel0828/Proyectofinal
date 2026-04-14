package com.almacen;

public class Main {
    public static void main(String[] args) {
        // Inicializar tema UI profesional
        UITheme.init();

        // Ejecutar en el hilo de eventos de Swing
        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginView().setVisible(true);
        });
    }
}