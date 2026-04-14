package com.almacen;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

public class LoginView extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtUsuario;
    private JPasswordField txtPassword;

    @SuppressWarnings("this-escape")
    public LoginView() {
        setTitle("AlmacénITLA — Iniciar Sesión");
        setSize(900, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // Panel principal dividido en dos
        JPanel mainPanel = new JPanel(new GridLayout(1, 2));
        mainPanel.setBackground(UITheme.BG_MAIN);

        // ═══════════════════════════════════════════
        //  PANEL IZQUIERDO — Branding
        // ═══════════════════════════════════════════
        UITheme.GradientPanel leftPanel = new UITheme.GradientPanel(
            UITheme.PRIMARY, new Color(30, 58, 138), true
        );
        leftPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(0, 40, 0, 40);
        gbc.anchor = GridBagConstraints.WEST;

        // Icono
        JLabel iconLabel = new JLabel("📦");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 56));
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 40, 5, 40);
        leftPanel.add(iconLabel, gbc);

        // Título
        JLabel brandTitle = new JLabel("AlmacénITLA");
        brandTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        brandTitle.setForeground(Color.WHITE);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 40, 8, 40);
        leftPanel.add(brandTitle, gbc);

        // Subtítulo
        JLabel brandSub = new JLabel("<html>Sistema de Gestión de Inventario<br>y Almacén Profesional</html>");
        brandSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        brandSub.setForeground(new Color(148, 163, 184));
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 40, 30, 40);
        leftPanel.add(brandSub, gbc);

        // Línea decorativa
        JPanel line = new JPanel();
        line.setPreferredSize(new Dimension(60, 3));
        line.setBackground(UITheme.ACCENT);
        line.setOpaque(true);
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 40, 20, 40);
        leftPanel.add(line, gbc);

        // Características
        String[][] features = {
            {"✓  Control de inventario en tiempo real", "#10B981"},
            {"✓  Gestión completa de usuarios", "#3B82F6"},
            {"✓  Reportes y estadísticas", "#F59E0B"}
        };
        for (int i = 0; i < features.length; i++) {
            JLabel feat = new JLabel("<html><span style='color:" + features[i][1] + "'>✓</span>  " + features[i][0].substring(3) + "</html>");
            feat.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            feat.setForeground(new Color(180, 190, 210));
            gbc.gridy = 4 + i;
            gbc.insets = new Insets(4, 40, 4, 40);
            leftPanel.add(feat, gbc);
        }

        // ═══════════════════════════════════════════
        //  PANEL DERECHO — Formulario
        // ═══════════════════════════════════════════
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(UITheme.BG_CARD);
        GridBagConstraints rgbc = new GridBagConstraints();
        rgbc.gridx = 0;
        rgbc.fill = GridBagConstraints.HORIZONTAL;
        rgbc.insets = new Insets(0, 50, 0, 50);
        rgbc.weightx = 1;

        // Header
        JLabel loginTitle = new JLabel("Bienvenido");
        loginTitle.setFont(UITheme.FONT_TITLE);
        loginTitle.setForeground(UITheme.TEXT_PRIMARY);
        rgbc.gridy = 0;
        rgbc.insets = new Insets(0, 50, 4, 50);
        rightPanel.add(loginTitle, rgbc);

        JLabel loginSub = new JLabel("Inicie sesión para continuar");
        loginSub.setFont(UITheme.FONT_BODY);
        loginSub.setForeground(UITheme.TEXT_SECONDARY);
        rgbc.gridy = 1;
        rgbc.insets = new Insets(0, 50, 30, 50);
        rightPanel.add(loginSub, rgbc);

        // Label Usuario
        JLabel lblUsuario = UITheme.createLabel("Usuario");
        rgbc.gridy = 2;
        rgbc.insets = new Insets(0, 50, 6, 50);
        rightPanel.add(lblUsuario, rgbc);

        // Campo Usuario
        txtUsuario = UITheme.createStyledTextField("Ingrese su usuario");
        rgbc.gridy = 3;
        rgbc.insets = new Insets(0, 50, 16, 50);
        rightPanel.add(txtUsuario, rgbc);

        // Label Contraseña
        JLabel lblPassword = UITheme.createLabel("Contraseña");
        rgbc.gridy = 4;
        rgbc.insets = new Insets(0, 50, 6, 50);
        rightPanel.add(lblPassword, rgbc);

        // Campo Password
        txtPassword = UITheme.createStyledPasswordField("Ingrese su contraseña");
        rgbc.gridy = 5;
        rgbc.insets = new Insets(0, 50, 28, 50);
        rightPanel.add(txtPassword, rgbc);

        // Botón Login
        JButton btnLogin = UITheme.createPrimaryButton("Iniciar Sesión");
        btnLogin.setPreferredSize(new Dimension(0, 46));
        rgbc.gridy = 6;
        rgbc.insets = new Insets(0, 50, 12, 50);
        rightPanel.add(btnLogin, rgbc);

        // Botón Registrarse
        JButton btnRegistro = UITheme.createOutlineButton("Crear cuenta nueva");
        btnRegistro.setPreferredSize(new Dimension(0, 46));
        rgbc.gridy = 7;
        rgbc.insets = new Insets(0, 50, 20, 50);
        rightPanel.add(btnRegistro, rgbc);

        // Footer
        JLabel footer = new JLabel("© 2026 AlmacénITLA — Todos los derechos reservados");
        footer.setFont(UITheme.FONT_SMALL);
        footer.setForeground(UITheme.TEXT_LIGHT);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        rgbc.gridy = 8;
        rgbc.insets = new Insets(10, 50, 0, 50);
        rightPanel.add(footer, rgbc);

        // ═══════════════════════════════════════════
        //  EVENTOS
        // ═══════════════════════════════════════════

        // Enter key para login
        Action loginAction = new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                doLogin();
            }
        };
        txtUsuario.addActionListener(loginAction);
        txtPassword.addActionListener(loginAction);
        btnLogin.addActionListener(loginAction);

        // Evento registrarse
        btnRegistro.addActionListener(e -> {
            RegistroView r = new RegistroView();
            r.setVisible(true);
        });

        // Ensamblar
        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);
        setContentPane(mainPanel);
    }

    private void doLogin() {
        String usuario = txtUsuario.getText();
        String password = new String(txtPassword.getPassword());

        // Validación campos vacíos
        if (usuario.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Debe ingresar usuario y contraseña",
                "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean acceso = LoginDAO.login(usuario, password);

        if (acceso) {
            JOptionPane.showMessageDialog(this,
                "¡Bienvenido, " + usuario + "!",
                "Login exitoso", JOptionPane.INFORMATION_MESSAGE);

            PrincipalView p = new PrincipalView(usuario);
            p.setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                "Usuario o contraseña incorrectos",
                "Error de autenticación", JOptionPane.ERROR_MESSAGE);
        }
    }
}