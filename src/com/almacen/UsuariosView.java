package com.almacen;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class UsuariosView extends JFrame {

    private static final long serialVersionUID = 1L;
    private JTable tabla;
    private DefaultTableModel modelo;
    private JLabel infoLabel;

    @SuppressWarnings("this-escape")
    public UsuariosView() {
        UITheme.styleFrame(this, "AlmacénITLA — Gestión de Usuarios", 900, 580);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(UITheme.BG_MAIN);

        // ═══════════════════════════════════════════
        //  HEADER
        // ═══════════════════════════════════════════
        UITheme.GradientPanel header = new UITheme.GradientPanel(
            UITheme.PRIMARY, new Color(30, 58, 138), false
        );
        header.setPreferredSize(new Dimension(0, 60));
        header.setLayout(new BorderLayout());

        // Botón retroceder + título
        JPanel headerLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        headerLeft.setOpaque(false);

        JButton btnVolver = new JButton("  ←  Volver  ");
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setBackground(new Color(255, 255, 255, 30));
        btnVolver.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 255, 255, 60), 1, true),
            BorderFactory.createEmptyBorder(8, 14, 8, 14)
        ));
        btnVolver.setFocusPainted(false);
        btnVolver.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnVolver.setContentAreaFilled(false);
        btnVolver.setOpaque(false);
        btnVolver.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btnVolver.setForeground(new Color(220, 220, 255));
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btnVolver.setForeground(Color.WHITE);
            }
        });
        headerLeft.add(Box.createHorizontalStrut(16));
        headerLeft.add(btnVolver);

        JLabel headerTitle = new JLabel("  👥  Gestión de Usuarios");
        headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        headerTitle.setForeground(Color.WHITE);
        headerLeft.add(headerTitle);

        header.add(headerLeft, BorderLayout.WEST);

        mainPanel.add(header, BorderLayout.NORTH);

        // ═══════════════════════════════════════════
        //  CONTENIDO
        // ═══════════════════════════════════════════
        JPanel content = new JPanel(new BorderLayout(0, 16));
        content.setOpaque(false);
        content.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        // Barra de acciones
        JPanel actionsBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        actionsBar.setOpaque(false);

        JButton btnCargar = UITheme.createPrimaryButton("  ⟳  Cargar  ");
        JButton btnNuevo = UITheme.createSuccessButton("  +  Nuevo  ");
        JButton btnEditar = UITheme.createWarningButton("  ✎  Editar  ");
        JButton btnEliminar = UITheme.createDangerButton("  ✕  Eliminar  ");

        actionsBar.add(btnCargar);
        actionsBar.add(btnNuevo);
        actionsBar.add(btnEditar);
        actionsBar.add(btnEliminar);

        content.add(actionsBar, BorderLayout.NORTH);

        // Tabla
        modelo = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        modelo.addColumn("ID");
        modelo.addColumn("Usuario");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");
        modelo.addColumn("Teléfono");
        modelo.addColumn("Email");

        tabla = new JTable(modelo);
        UITheme.styleTable(tabla);

        JScrollPane scroll = new JScrollPane(tabla);
        UITheme.styleScrollPane(scroll);
        content.add(scroll, BorderLayout.CENTER);

        // Info footer
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        infoPanel.setOpaque(false);
        infoLabel = UITheme.createSecondaryLabel("📊 Cargando datos...");
        infoPanel.add(infoLabel);
        content.add(infoPanel, BorderLayout.SOUTH);

        mainPanel.add(content, BorderLayout.CENTER);

        // ═══════════════════════════════════════════
        //  EVENTOS
        // ═══════════════════════════════════════════
        btnCargar.addActionListener(e -> cargarDatos());
        btnNuevo.addActionListener(e -> agregarUsuario());
        btnEditar.addActionListener(e -> editarUsuario());
        btnEliminar.addActionListener(e -> eliminarUsuario());
        btnVolver.addActionListener(e -> {
            dispose();
        });

        setContentPane(mainPanel);

        // Cargar datos automáticamente
        cargarDatos();
    }

    private void cargarDatos() {
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
        try {
            modelo.setRowCount(0);

            con = Conexion.conectar();
            if (con == null) {
                JOptionPane.showMessageDialog(this,
                    "No se pudo conectar a la base de datos",
                    "Error de conexión", JOptionPane.ERROR_MESSAGE);
                return;
            }

            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM usuarios");

            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("idUser"),
                    rs.getString("UserName"),
                    rs.getString("Nombre"),
                    rs.getString("Apellido"),
                    rs.getString("Telefono"),
                    rs.getString("Email")
                };
                modelo.addRow(fila);
            }
            infoLabel.setText("📊 Total de usuarios registrados: " + modelo.getRowCount());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar usuarios: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            Conexion.cerrar(rs, st, con);
        }
    }

    private void eliminarUsuario() {
        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                "Seleccione un usuario de la tabla",
                "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String username = (String) modelo.getValueAt(fila, 1);

        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar al usuario \"" + username + "\"?",
            "Confirmar eliminación", JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (confirm != JOptionPane.YES_OPTION) return;

        int id = (int) modelo.getValueAt(fila, 0);

        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = Conexion.conectar();
            if (con == null) {
                JOptionPane.showMessageDialog(this,
                    "No se pudo conectar a la base de datos",
                    "Error de conexión", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String sql = "DELETE FROM usuarios WHERE idUser=?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                "Usuario eliminado correctamente",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);

            cargarDatos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al eliminar: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            Conexion.cerrar(ps, con);
        }
    }

    private void agregarUsuario() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Usuario:"));
        JTextField tfUser = new JTextField();
        panel.add(tfUser);

        panel.add(new JLabel("Nombre:"));
        JTextField tfNombre = new JTextField();
        panel.add(tfNombre);

        panel.add(new JLabel("Apellido:"));
        JTextField tfApellido = new JTextField();
        panel.add(tfApellido);

        panel.add(new JLabel("Teléfono:"));
        JTextField tfTelefono = new JTextField();
        panel.add(tfTelefono);

        panel.add(new JLabel("Email:"));
        JTextField tfEmail = new JTextField();
        panel.add(tfEmail);

        int result = JOptionPane.showConfirmDialog(this, panel,
            "Nuevo Usuario", JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) return;

        String usuario = tfUser.getText().trim();
        String nombre = tfNombre.getText().trim();
        String apellido = tfApellido.getText().trim();
        String telefono = tfTelefono.getText().trim();
        String email = tfEmail.getText().trim();

        if (usuario.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Los campos Usuario, Nombre, Apellido y Email son requeridos",
                "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Pedir contraseña con confirmación
        JPanel passPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        passPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        passPanel.add(new JLabel("Contraseña:"));
        JPasswordField pfPassword = new JPasswordField();
        passPanel.add(pfPassword);

        passPanel.add(new JLabel("Confirmar contraseña:"));
        JPasswordField pfConfirm = new JPasswordField();
        passPanel.add(pfConfirm);

        int passResult = JOptionPane.showConfirmDialog(this, passPanel,
            "Contraseña para el nuevo usuario", JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE);

        if (passResult != JOptionPane.OK_OPTION) return;

        String password = new String(pfPassword.getPassword()).trim();
        String confirmPassword = new String(pfConfirm.getPassword()).trim();

        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "La contraseña es requerida",
                "Campo vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this,
                "Las contraseñas no coinciden",
                "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = Conexion.conectar();
            if (con == null) {
                JOptionPane.showMessageDialog(this,
                    "No se pudo conectar a la base de datos",
                    "Error de conexión", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String sql = "INSERT INTO usuarios (UserName, Nombre, Apellido, Telefono, Email, Password) VALUES (?, ?, ?, ?, ?, ?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, nombre);
            ps.setString(3, apellido);
            ps.setString(4, telefono.isEmpty() ? "000000000" : telefono);
            ps.setString(5, email);
            ps.setString(6, password);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                "Usuario agregado correctamente",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);

            cargarDatos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al agregar usuario: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            Conexion.cerrar(ps, con);
        }
    }

    private void editarUsuario() {
        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                "Seleccione un usuario de la tabla",
                "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) modelo.getValueAt(fila, 0);
        String userActual = (String) modelo.getValueAt(fila, 1);
        String nombreActual = (String) modelo.getValueAt(fila, 2);
        String apellidoActual = (String) modelo.getValueAt(fila, 3);
        String telefonoActual = (String) modelo.getValueAt(fila, 4);
        String emailActual = (String) modelo.getValueAt(fila, 5);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Usuario:"));
        JTextField tfUser = new JTextField(userActual);
        panel.add(tfUser);

        panel.add(new JLabel("Nombre:"));
        JTextField tfNombre = new JTextField(nombreActual);
        panel.add(tfNombre);

        panel.add(new JLabel("Apellido:"));
        JTextField tfApellido = new JTextField(apellidoActual);
        panel.add(tfApellido);

        panel.add(new JLabel("Teléfono:"));
        JTextField tfTelefono = new JTextField(telefonoActual != null ? telefonoActual : "");
        panel.add(tfTelefono);

        panel.add(new JLabel("Email:"));
        JTextField tfEmail = new JTextField(emailActual);
        panel.add(tfEmail);

        int result = JOptionPane.showConfirmDialog(this, panel,
            "Editar Usuario", JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) return;

        String nuevoUser = tfUser.getText().trim();
        String nuevoNombre = tfNombre.getText().trim();
        String nuevoApellido = tfApellido.getText().trim();
        String nuevoTelefono = tfTelefono.getText().trim();
        String nuevoEmail = tfEmail.getText().trim();

        if (nuevoUser.isEmpty() || nuevoNombre.isEmpty() || nuevoApellido.isEmpty() || nuevoEmail.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Los campos Usuario, Nombre, Apellido y Email son requeridos",
                "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = Conexion.conectar();
            if (con == null) {
                JOptionPane.showMessageDialog(this,
                    "No se pudo conectar a la base de datos",
                    "Error de conexión", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String sql = "UPDATE usuarios SET UserName=?, Nombre=?, Apellido=?, Telefono=?, Email=? WHERE idUser=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, nuevoUser);
            ps.setString(2, nuevoNombre);
            ps.setString(3, nuevoApellido);
            ps.setString(4, nuevoTelefono.isEmpty() ? "000000000" : nuevoTelefono);
            ps.setString(5, nuevoEmail);
            ps.setInt(6, id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                "Usuario actualizado correctamente",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);

            cargarDatos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al editar usuario: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            Conexion.cerrar(ps, con);
        }
    }
}
