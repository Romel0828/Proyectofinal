package com.almacen;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PrincipalView extends JFrame {

    private static final long serialVersionUID = 1L;
    private String usuarioActual;

    @SuppressWarnings("this-escape")
    public PrincipalView(String usuario) {
        this.usuarioActual = usuario;

        setTitle("AlmacénITLA — Panel Principal");
        setSize(960, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(UITheme.BG_MAIN);

        // ═══════════════════════════════════════════
        //  BARRA SUPERIOR (Header)
        // ═══════════════════════════════════════════
        UITheme.GradientPanel header = new UITheme.GradientPanel(
            UITheme.PRIMARY, new Color(30, 58, 138), false
        );
        header.setPreferredSize(new Dimension(0, 70));
        header.setLayout(new BorderLayout());

        // Logo / Título
        JPanel headerLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        headerLeft.setOpaque(false);
        JLabel logo = new JLabel("  📦  AlmacénITLA");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        logo.setForeground(Color.WHITE);
        logo.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 0));
        headerLeft.add(logo);
        header.add(headerLeft, BorderLayout.WEST);

        // Info usuario + cerrar sesión
        JPanel headerRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        headerRight.setOpaque(false);
        headerRight.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 20));

        JLabel userIcon = new JLabel("👤");
        userIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        headerRight.add(userIcon);

        JLabel userLabel = new JLabel(usuario);
        userLabel.setFont(UITheme.FONT_BODY_BOLD);
        userLabel.setForeground(Color.WHITE);
        headerRight.add(userLabel);

        // Separador vertical
        JPanel vSep = new JPanel();
        vSep.setPreferredSize(new Dimension(1, 30));
        vSep.setBackground(new Color(255, 255, 255, 40));
        headerRight.add(vSep);

        JButton btnLogout = new JButton("Cerrar Sesión") {
            private boolean hovered = false;
            {
                setOpaque(false);
                setContentAreaFilled(false);
                setBorderPainted(false);
                setFocusPainted(false);
                setForeground(new Color(148, 163, 184));
                setFont(UITheme.FONT_SMALL);
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        setForeground(Color.WHITE);
                    }
                    @Override
                    public void mouseExited(MouseEvent e) {
                        setForeground(new Color(148, 163, 184));
                    }
                });
            }
        };
        btnLogout.addActionListener(e -> {
            int option = JOptionPane.showConfirmDialog(this,
                "¿Desea cerrar sesión?", "Confirmar",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (option == JOptionPane.YES_OPTION) {
                new LoginView().setVisible(true);
                dispose();
            }
        });
        headerRight.add(btnLogout);
        header.add(headerRight, BorderLayout.EAST);

        mainPanel.add(header, BorderLayout.NORTH);

        // ═══════════════════════════════════════════
        //  CONTENIDO PRINCIPAL
        // ═══════════════════════════════════════════
        JPanel contentArea = new JPanel(new BorderLayout());
        contentArea.setOpaque(false);
        contentArea.setBackground(UITheme.BG_MAIN);
        contentArea.setBorder(BorderFactory.createEmptyBorder(35, 45, 35, 45));

        // Welcome
        JPanel welcomeSection = new JPanel();
        welcomeSection.setLayout(new BoxLayout(welcomeSection, BoxLayout.Y_AXIS));
        welcomeSection.setOpaque(false);
        welcomeSection.setBorder(BorderFactory.createEmptyBorder(0, 0, 25, 0));

        JLabel welcomeTitle = new JLabel("Bienvenido, " + usuario + " 👋");
        welcomeTitle.setFont(UITheme.FONT_TITLE);
        welcomeTitle.setForeground(UITheme.TEXT_PRIMARY);
        welcomeTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel welcomeSub = new JLabel("Seleccione un módulo para comenzar a trabajar");
        welcomeSub.setFont(UITheme.FONT_BODY);
        welcomeSub.setForeground(UITheme.TEXT_SECONDARY);
        welcomeSub.setAlignmentX(Component.LEFT_ALIGNMENT);

        welcomeSection.add(welcomeTitle);
        welcomeSection.add(Box.createVerticalStrut(6));
        welcomeSection.add(welcomeSub);

        contentArea.add(welcomeSection, BorderLayout.NORTH);

        // Cards de módulos
        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 24, 0));
        cardsPanel.setOpaque(false);
        cardsPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        // Card Usuarios
        JPanel cardUsuarios = UITheme.createMenuCard(
            "👥", "Usuarios",
            "Gestionar cuentas de usuario",
            UITheme.ACCENT,
            () -> {
                UsuariosView v = new UsuariosView();
                v.setVisible(true);
            }
        );

        // Card Productos
        JPanel cardProductos = UITheme.createMenuCard(
            "📦", "Productos",
            "Inventario y catálogo",
            UITheme.SUCCESS,
            () -> {
                ProductosView p = new ProductosView();
                p.setVisible(true);
            }
        );

        // Card Reportes (placeholder para futuro)
        JPanel cardReportes = UITheme.createMenuCard(
            "📊", "Reportes",
            "Estadísticas y análisis",
            UITheme.WARNING,
            () -> {
                JOptionPane.showMessageDialog(this,
                    "Módulo de reportes próximamente",
                    "En desarrollo", JOptionPane.INFORMATION_MESSAGE);
            }
        );

        cardsPanel.add(cardUsuarios);
        cardsPanel.add(cardProductos);
        cardsPanel.add(cardReportes);

        contentArea.add(cardsPanel, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setOpaque(false);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        JLabel footerLabel = new JLabel("AlmacénITLA v1.0 — Sistema de Gestión de Inventario");
        footerLabel.setFont(UITheme.FONT_SMALL);
        footerLabel.setForeground(UITheme.TEXT_LIGHT);
        footerPanel.add(footerLabel);
        contentArea.add(footerPanel, BorderLayout.SOUTH);

        mainPanel.add(contentArea, BorderLayout.CENTER);

        // ═══════════════════════════════════════════
        //  BARRA DE ESTADO INFERIOR
        // ═══════════════════════════════════════════
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(UITheme.PRIMARY);
        statusBar.setPreferredSize(new Dimension(0, 32));
        statusBar.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

        // Indicador de conexión
        JLabel statusLabel = new JLabel("● Conectado");
        statusLabel.setFont(UITheme.FONT_SMALL);
        statusLabel.setForeground(UITheme.SUCCESS);
        statusBar.add(statusLabel, BorderLayout.WEST);

        // Reloj en tiempo real
        JLabel clockLabel = new JLabel();
        clockLabel.setFont(UITheme.FONT_SMALL);
        clockLabel.setForeground(UITheme.TEXT_LIGHT);
        clockLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        statusBar.add(clockLabel, BorderLayout.EAST);

        // Actualizar reloj cada segundo
        Timer clockTimer = new Timer(1000, e -> {
            clockLabel.setText(LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy  HH:mm:ss")
            ));
        });
        clockTimer.setInitialDelay(0);
        clockTimer.start();

        // Verificar conexión en background
        new Thread(() -> {
            java.sql.Connection con = Conexion.conectar();
            if (con != null) {
                SwingUtilities.invokeLater(() -> {
                    statusLabel.setText("● Conectado a la base de datos");
                    statusLabel.setForeground(UITheme.SUCCESS);
                });
                Conexion.cerrar(con);
            } else {
                SwingUtilities.invokeLater(() -> {
                    statusLabel.setText("● Sin conexión");
                    statusLabel.setForeground(UITheme.DANGER);
                });
            }
        }).start();

        mainPanel.add(statusBar, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    // Constructor sin parámetros para compatibilidad
    public PrincipalView() {
        this("Admin");
    }
}