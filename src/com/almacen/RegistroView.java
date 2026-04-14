package com.almacen;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegistroView extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtUser, txtNombre, txtApellido, txtEmail, txtTelefono;
    private JPasswordField txtPass, txtPassConfirm;

    @SuppressWarnings("this-escape")
    public RegistroView() {
        setTitle("AlmacénITLA — Registro de Usuario");
        setSize(500, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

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

        JLabel headerTitle = new JLabel("  ✏️  Crear Nueva Cuenta");
        headerTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        headerTitle.setForeground(Color.WHITE);
        headerTitle.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));
        header.add(headerTitle, BorderLayout.WEST);

        mainPanel.add(header, BorderLayout.NORTH);

        // ═══════════════════════════════════════════
        //  FORMULARIO
        // ═══════════════════════════════════════════
        JPanel formWrapper = new JPanel(new GridBagLayout());
        formWrapper.setOpaque(false);

        UITheme.CardPanel card = new UITheme.CardPanel();
        card.setLayout(new GridBagLayout());
        card.setPreferredSize(new Dimension(400, 560));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.insets = new Insets(0, 30, 0, 30);

        // Subtítulo
        JLabel subtitle = UITheme.createSecondaryLabel("Complete todos los campos para registrarse");
        gbc.gridy = 0;
        gbc.insets = new Insets(25, 30, 16, 30);
        card.add(subtitle, gbc);

        // Usuario
        gbc.gridy = 1; gbc.insets = new Insets(0, 30, 4, 30);
        card.add(UITheme.createLabel("Usuario"), gbc);
        gbc.gridy = 2; gbc.insets = new Insets(0, 30, 12, 30);
        txtUser = UITheme.createStyledTextField("Nombre de usuario");
        card.add(txtUser, gbc);

        // Nombre
        gbc.gridy = 3; gbc.insets = new Insets(0, 30, 4, 30);
        card.add(UITheme.createLabel("Nombre"), gbc);
        gbc.gridy = 4; gbc.insets = new Insets(0, 30, 12, 30);
        txtNombre = UITheme.createStyledTextField("Su nombre");
        card.add(txtNombre, gbc);

        // Apellido
        gbc.gridy = 5; gbc.insets = new Insets(0, 30, 4, 30);
        card.add(UITheme.createLabel("Apellido"), gbc);
        gbc.gridy = 6; gbc.insets = new Insets(0, 30, 12, 30);
        txtApellido = UITheme.createStyledTextField("Su apellido");
        card.add(txtApellido, gbc);

        // Email
        gbc.gridy = 7; gbc.insets = new Insets(0, 30, 4, 30);
        card.add(UITheme.createLabel("Email"), gbc);
        gbc.gridy = 8; gbc.insets = new Insets(0, 30, 12, 30);
        txtEmail = UITheme.createStyledTextField("correo@ejemplo.com");
        card.add(txtEmail, gbc);

        // Teléfono
        gbc.gridy = 9; gbc.insets = new Insets(0, 30, 4, 30);
        card.add(UITheme.createLabel("Teléfono"), gbc);
        gbc.gridy = 10; gbc.insets = new Insets(0, 30, 12, 30);
        txtTelefono = UITheme.createStyledTextField("Su teléfono (opcional)");
        card.add(txtTelefono, gbc);

        // Password
        gbc.gridy = 11; gbc.insets = new Insets(0, 30, 4, 30);
        card.add(UITheme.createLabel("Contraseña"), gbc);
        gbc.gridy = 12; gbc.insets = new Insets(0, 30, 12, 30);
        txtPass = UITheme.createStyledPasswordField("Su contraseña");
        card.add(txtPass, gbc);

        // Confirmar Password
        gbc.gridy = 13; gbc.insets = new Insets(0, 30, 4, 30);
        card.add(UITheme.createLabel("Confirmar Contraseña"), gbc);
        gbc.gridy = 14; gbc.insets = new Insets(0, 30, 20, 30);
        txtPassConfirm = UITheme.createStyledPasswordField("Repita su contraseña");
        card.add(txtPassConfirm, gbc);

        // Botones
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 12, 0));
        btnPanel.setOpaque(false);

        JButton btnCancelar = UITheme.createOutlineButton("Cancelar");
        btnCancelar.addActionListener(e -> dispose());

        JButton btnGuardar = UITheme.createSuccessButton("Registrar");
        btnGuardar.addActionListener(e -> registrar());

        btnPanel.add(btnCancelar);
        btnPanel.add(btnGuardar);

        gbc.gridy = 15; gbc.insets = new Insets(0, 30, 25, 30);
        card.add(btnPanel, gbc);

        formWrapper.add(card);
        mainPanel.add(formWrapper, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

    private void registrar() {
        // Validaciones
        String usuario = txtUser.getText().trim();
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String email = txtEmail.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String password = new String(txtPass.getPassword());
        String confirmPassword = new String(txtPassConfirm.getPassword());

        if (usuario.isEmpty() || nombre.isEmpty() ||
            apellido.isEmpty() || email.isEmpty() ||
            password.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Todos los campos son obligatorios (excepto teléfono)",
                "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this,
                "Las contraseñas no coinciden",
                "Error de validación", JOptionPane.ERROR_MESSAGE);
            txtPassConfirm.requestFocus();
            return;
        }

        if (password.length() < 4) {
            JOptionPane.showMessageDialog(this,
                "La contraseña debe tener al menos 4 caracteres",
                "Contraseña débil", JOptionPane.WARNING_MESSAGE);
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
                "¡Usuario registrado exitosamente!",
                "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);

            dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al registrar: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            Conexion.cerrar(ps, con);
        }
    }
}