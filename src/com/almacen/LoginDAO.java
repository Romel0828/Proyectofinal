package com.almacen;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginDAO {

    public static boolean login(String usuario, String password) {
        boolean valido = false;
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = Conexion.conectar();

            if (con == null) {
                System.out.println("Error login: No se pudo conectar a la base de datos");
                return false;
            }

            String sql = "SELECT * FROM usuarios WHERE UserName=? AND Password=?";
            ps = con.prepareStatement(sql);

            ps.setString(1, usuario);
            ps.setString(2, password);

            rs = ps.executeQuery();

            if (rs.next()) {
                valido = true;
            }

        } catch (Exception e) {
            System.out.println("Error login: " + e.getMessage());
        } finally {
            Conexion.cerrar(rs, ps, con);
        }

        return valido;
    }
}
