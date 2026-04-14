package com.almacen;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;

/**
 * Tema UI profesional centralizado para toda la aplicación.
 * Paleta moderna con estilo corporativo oscuro/azul.
 */
public class UITheme {

    // ═══════════════════════════════════════════
    //  PALETA DE COLORES
    // ═══════════════════════════════════════════
    public static final Color PRIMARY       = new Color(15, 23, 42);     // Slate 900
    public static final Color PRIMARY_LIGHT = new Color(30, 41, 59);     // Slate 800
    public static final Color PRIMARY_MID   = new Color(51, 65, 85);     // Slate 700

    public static final Color ACCENT        = new Color(59, 130, 246);   // Blue 500
    public static final Color ACCENT_HOVER  = new Color(37, 99, 235);    // Blue 600
    public static final Color ACCENT_LIGHT  = new Color(96, 165, 250);   // Blue 400

    public static final Color SUCCESS       = new Color(16, 185, 129);   // Emerald 500
    public static final Color SUCCESS_HOVER = new Color(5, 150, 105);    // Emerald 600
    public static final Color DANGER        = new Color(239, 68, 68);    // Red 500
    public static final Color DANGER_HOVER  = new Color(220, 38, 38);    // Red 600
    public static final Color WARNING       = new Color(245, 158, 11);   // Amber 500
    public static final Color WARNING_HOVER = new Color(217, 119, 6);    // Amber 600

    public static final Color BG_MAIN       = new Color(241, 245, 249);  // Slate 100
    public static final Color BG_CARD       = Color.WHITE;
    public static final Color BG_INPUT      = new Color(248, 250, 252);  // Slate 50
    public static final Color BG_SIDEBAR    = new Color(15, 23, 42);     // Slate 900

    public static final Color TEXT_PRIMARY   = new Color(15, 23, 42);    // Slate 900
    public static final Color TEXT_SECONDARY = new Color(100, 116, 139); // Slate 500
    public static final Color TEXT_LIGHT     = new Color(148, 163, 184); // Slate 400
    public static final Color TEXT_WHITE     = Color.WHITE;

    public static final Color BORDER         = new Color(226, 232, 240); // Slate 200
    public static final Color BORDER_FOCUS   = ACCENT;

    public static final Color SHADOW         = new Color(0, 0, 0, 25);

    // ═══════════════════════════════════════════
    //  FUENTES
    // ═══════════════════════════════════════════
    public static final Font FONT_TITLE     = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font FONT_SUBTITLE  = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FONT_HEADING   = new Font("Segoe UI", Font.BOLD, 15);
    public static final Font FONT_BODY      = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BODY_BOLD = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_SMALL     = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_BUTTON    = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_INPUT     = new Font("Segoe UI", Font.PLAIN, 14);

    // ═══════════════════════════════════════════
    //  DIMENSIONES
    // ═══════════════════════════════════════════
    public static final int RADIUS        = 12;
    public static final int INPUT_HEIGHT  = 42;
    public static final int BUTTON_HEIGHT = 42;

    // ═══════════════════════════════════════════
    //  INICIALIZACIÓN GLOBAL
    // ═══════════════════════════════════════════
    public static void init() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // fallback al L&F por defecto
        }
        UIManager.put("OptionPane.background", BG_CARD);
        UIManager.put("Panel.background", BG_CARD);
        UIManager.put("OptionPane.messageForeground", TEXT_PRIMARY);
        UIManager.put("OptionPane.messageFont", FONT_BODY);
        UIManager.put("OptionPane.buttonFont", FONT_BUTTON);
        UIManager.put("TextField.font", FONT_INPUT);
        UIManager.put("PasswordField.font", FONT_INPUT);
        UIManager.put("Button.font", FONT_BUTTON);
        UIManager.put("Label.font", FONT_BODY);
    }

    // ═══════════════════════════════════════════
    //  COMPONENTES PERSONALIZADOS
    // ═══════════════════════════════════════════

    /**
     * Panel con fondo degradado
     */
    public static class GradientPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        private Color startColor, endColor;
        private boolean vertical;

        @SuppressWarnings("this-escape")
        public GradientPanel(Color start, Color end, boolean vertical) {
            this.startColor = start;
            this.endColor = end;
            this.vertical = vertical;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (vertical) {
                g2.setPaint(new GradientPaint(0, 0, startColor, 0, getHeight(), endColor));
            } else {
                g2.setPaint(new GradientPaint(0, 0, startColor, getWidth(), 0, endColor));
            }
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /**
     * Panel con fondo redondeado y sombra sutil
     */
    public static class CardPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        private int radius;
        private boolean hasShadow;

        public CardPanel() {
            this(RADIUS, true);
        }

        @SuppressWarnings("this-escape")
        public CardPanel(int radius, boolean hasShadow) {
            this.radius = radius;
            this.hasShadow = hasShadow;
            setOpaque(false);
            setBackground(BG_CARD);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int x = hasShadow ? 2 : 0;
            int y = hasShadow ? 2 : 0;
            int w = getWidth() - (hasShadow ? 6 : 0);
            int h = getHeight() - (hasShadow ? 6 : 0);

            if (hasShadow) {
                g2.setColor(new Color(0, 0, 0, 15));
                g2.fill(new RoundRectangle2D.Double(x + 2, y + 2, w, h, radius, radius));
                g2.setColor(new Color(0, 0, 0, 8));
                g2.fill(new RoundRectangle2D.Double(x + 1, y + 1, w, h, radius, radius));
            }

            g2.setColor(getBackground());
            g2.fill(new RoundRectangle2D.Double(x, y, w, h, radius, radius));

            g2.setColor(BORDER);
            g2.setStroke(new BasicStroke(1f));
            g2.draw(new RoundRectangle2D.Double(x, y, w - 1, h - 1, radius, radius));

            g2.dispose();
            super.paintComponent(g);
        }
    }

    /**
     * Campo de texto con bordes redondeados y estilo profesional
     */
    public static JTextField createStyledTextField(String placeholder) {
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 10, 10));

                if (hasFocus()) {
                    g2.setColor(BORDER_FOCUS);
                    g2.setStroke(new BasicStroke(2f));
                } else {
                    g2.setColor(BORDER);
                    g2.setStroke(new BasicStroke(1f));
                }
                g2.draw(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 10, 10));
                g2.dispose();

                super.paintComponent(g);

                // Placeholder
                if (getText().isEmpty() && !hasFocus()) {
                    Graphics2D g3 = (Graphics2D) g.create();
                    g3.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g3.setColor(TEXT_LIGHT);
                    g3.setFont(FONT_INPUT);
                    Insets insets = getInsets();
                    g3.drawString(placeholder, insets.left, getHeight() / 2 + g3.getFontMetrics().getAscent() / 2 - 2);
                    g3.dispose();
                }
            }
        };
        field.setOpaque(false);
        field.setBackground(BG_INPUT);
        field.setForeground(TEXT_PRIMARY);
        field.setFont(FONT_INPUT);
        field.setCaretColor(ACCENT);
        field.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        field.setPreferredSize(new Dimension(0, INPUT_HEIGHT));
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) { field.repaint(); }
            @Override
            public void focusLost(FocusEvent e)   { field.repaint(); }
        });
        return field;
    }

    /**
     * Campo de contraseña con bordes redondeados
     */
    public static JPasswordField createStyledPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 10, 10));

                if (hasFocus()) {
                    g2.setColor(BORDER_FOCUS);
                    g2.setStroke(new BasicStroke(2f));
                } else {
                    g2.setColor(BORDER);
                    g2.setStroke(new BasicStroke(1f));
                }
                g2.draw(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 10, 10));
                g2.dispose();

                super.paintComponent(g);

                if (getPassword().length == 0 && !hasFocus()) {
                    Graphics2D g3 = (Graphics2D) g.create();
                    g3.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g3.setColor(TEXT_LIGHT);
                    g3.setFont(FONT_INPUT);
                    Insets insets = getInsets();
                    g3.drawString(placeholder, insets.left, getHeight() / 2 + g3.getFontMetrics().getAscent() / 2 - 2);
                    g3.dispose();
                }
            }
        };
        field.setOpaque(false);
        field.setBackground(BG_INPUT);
        field.setForeground(TEXT_PRIMARY);
        field.setFont(FONT_INPUT);
        field.setCaretColor(ACCENT);
        field.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        field.setPreferredSize(new Dimension(0, INPUT_HEIGHT));
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) { field.repaint(); }
            @Override
            public void focusLost(FocusEvent e)   { field.repaint(); }
        });
        return field;
    }

    /**
     * Botón con estilo moderno, redondeado y con animación hover
     */
    public static JButton createStyledButton(String text, Color bgColor, Color hoverColor) {
        JButton btn = new JButton(text) {
            private float hoverAlpha = 0f;

            {
                setOpaque(false);
                setContentAreaFilled(false);
                setBorderPainted(false);
                setFocusPainted(false);
                setForeground(TEXT_WHITE);
                setFont(FONT_BUTTON);
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        hoverAlpha = 1f;
                        repaint();
                    }
                    @Override
                    public void mouseExited(MouseEvent e) {
                        hoverAlpha = 0f;
                        repaint();
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color bg = hoverAlpha > 0 ? hoverColor : bgColor;

                // Sombra sutil
                g2.setColor(new Color(bg.getRed() / 2, bg.getGreen() / 2, bg.getBlue() / 2, 40));
                g2.fill(new RoundRectangle2D.Double(1, 3, getWidth() - 2, getHeight() - 2, 10, 10));

                g2.setColor(bg);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 3, 10, 10));

                g2.dispose();
                super.paintComponent(g);
            }
        };
        return btn;
    }

    /**
     * Botón primario (azul)
     */
    public static JButton createPrimaryButton(String text) {
        return createStyledButton(text, ACCENT, ACCENT_HOVER);
    }

    /**
     * Botón de éxito (verde)
     */
    public static JButton createSuccessButton(String text) {
        return createStyledButton(text, SUCCESS, SUCCESS_HOVER);
    }

    /**
     * Botón de peligro (rojo)
     */
    public static JButton createDangerButton(String text) {
        return createStyledButton(text, DANGER, DANGER_HOVER);
    }

    /**
     * Botón de advertencia (amarillo/naranja)
     */
    public static JButton createWarningButton(String text) {
        JButton btn = createStyledButton(text, WARNING, WARNING_HOVER);
        btn.setForeground(TEXT_PRIMARY);
        return btn;
    }

    /**
     * Botón secundario (outline)
     */
    public static JButton createOutlineButton(String text) {
        JButton btn = new JButton(text) {
            private boolean hovered = false;
            {
                setOpaque(false);
                setContentAreaFilled(false);
                setBorderPainted(false);
                setFocusPainted(false);
                setForeground(ACCENT);
                setFont(FONT_BUTTON);
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) { hovered = true; repaint(); }
                    @Override
                    public void mouseExited(MouseEvent e)  { hovered = false; repaint(); }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (hovered) {
                    g2.setColor(new Color(ACCENT.getRed(), ACCENT.getGreen(), ACCENT.getBlue(), 15));
                    g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 10, 10));
                }

                g2.setColor(hovered ? ACCENT_HOVER : ACCENT);
                g2.setStroke(new BasicStroke(1.5f));
                g2.draw(new RoundRectangle2D.Double(1, 1, getWidth() - 3, getHeight() - 3, 10, 10));

                g2.dispose();
                super.paintComponent(g);
            }
        };
        return btn;
    }

    /**
     * Crea un label de título con estilo
     */
    public static JLabel createTitle(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_TITLE);
        lbl.setForeground(TEXT_PRIMARY);
        return lbl;
    }

    /**
     * Crea un label de subtítulo
     */
    public static JLabel createSubtitle(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_SUBTITLE);
        lbl.setForeground(TEXT_PRIMARY);
        return lbl;
    }

    /**
     * Crea un label estándar
     */
    public static JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_BODY_BOLD);
        lbl.setForeground(TEXT_PRIMARY);
        return lbl;
    }

    /**
     * Crea un label secundario
     */
    public static JLabel createSecondaryLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_SMALL);
        lbl.setForeground(TEXT_SECONDARY);
        return lbl;
    }

    /**
     * Estiliza una tabla con look profesional
     */
    public static void styleTable(JTable table) {
        table.setFont(FONT_BODY);
        table.setRowHeight(40);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(new Color(ACCENT.getRed(), ACCENT.getGreen(), ACCENT.getBlue(), 30));
        table.setSelectionForeground(TEXT_PRIMARY);
        table.setBackground(BG_CARD);
        table.setForeground(TEXT_PRIMARY);
        table.setFillsViewportHeight(true);

        // Bordes alternados
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? BG_CARD : BG_INPUT);
                }
                ((JLabel) c).setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
                return c;
            }
        });

        // Header
        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_BODY_BOLD);
        header.setBackground(PRIMARY);
        header.setForeground(TEXT_WHITE);
        header.setPreferredSize(new Dimension(0, 44));
        header.setBorder(BorderFactory.createEmptyBorder());
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                lbl.setBackground(PRIMARY);
                lbl.setForeground(TEXT_WHITE);
                lbl.setFont(FONT_BODY_BOLD);
                lbl.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 0, 1, PRIMARY_LIGHT),
                    BorderFactory.createEmptyBorder(0, 12, 0, 12)
                ));
                lbl.setHorizontalAlignment(SwingConstants.LEFT);
                return lbl;
            }
        });
    }

    /**
     * Estiliza un JScrollPane
     */
    public static void styleScrollPane(JScrollPane scroll) {
        scroll.setBorder(BorderFactory.createLineBorder(BORDER, 1));
        scroll.getViewport().setBackground(BG_CARD);
        scroll.setBackground(BG_CARD);

        // Scrollbar personalizada
        scroll.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = TEXT_LIGHT;
                this.trackColor = BG_INPUT;
            }
            @Override
            protected JButton createDecreaseButton(int orientation) {
                return createZeroButton();
            }
            @Override
            protected JButton createIncreaseButton(int orientation) {
                return createZeroButton();
            }
            private JButton createZeroButton() {
                JButton btn = new JButton();
                btn.setPreferredSize(new Dimension(0, 0));
                return btn;
            }
            @Override
            protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(148, 163, 184, 120));
                g2.fill(new RoundRectangle2D.Double(thumbBounds.x + 2, thumbBounds.y + 2,
                        thumbBounds.width - 4, thumbBounds.height - 4, 8, 8));
                g2.dispose();
            }
        });
    }

    /**
     * Configura un JFrame con estilo base
     */
    public static void styleFrame(JFrame frame, String title, int width, int height) {
        frame.setTitle(title);
        frame.setSize(width, height);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.getContentPane().setBackground(BG_MAIN);
    }

    /**
     * Crea un panel de tarjeta de menú (para PrincipalView)
     */
    public static JPanel createMenuCard(String icon, String title, String description, Color accentColor, Runnable onClick) {
        JPanel card = new JPanel() {
            private boolean hovered = false;
            {
                setOpaque(false);
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) { hovered = true; repaint(); }
                    @Override
                    public void mouseExited(MouseEvent e)  { hovered = false; repaint(); }
                    @Override
                    public void mouseClicked(MouseEvent e)  { onClick.run(); }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth() - 6;
                int h = getHeight() - 6;

                // Sombra
                g2.setColor(hovered ? new Color(0, 0, 0, 30) : new Color(0, 0, 0, 12));
                g2.fill(new RoundRectangle2D.Double(4, 4, w, h, 16, 16));

                // Fondo
                g2.setColor(BG_CARD);
                g2.fill(new RoundRectangle2D.Double(2, 2, w, h, 16, 16));

                // Línea superior de acento
                g2.setColor(accentColor);
                g2.fill(new RoundRectangle2D.Double(2, 2, w, 5, 16, 16));
                g2.fillRect(2, 7, w, 2);

                // Borde sutil en hover
                if (hovered) {
                    g2.setColor(new Color(accentColor.getRed(), accentColor.getGreen(), accentColor.getBlue(), 60));
                    g2.setStroke(new BasicStroke(2f));
                    g2.draw(new RoundRectangle2D.Double(2, 2, w - 1, h - 1, 16, 16));
                }

                g2.dispose();
                super.paintComponent(g);
            }
        };
        card.setLayout(new BorderLayout());
        card.setPreferredSize(new Dimension(200, 180));

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);
        content.setBorder(BorderFactory.createEmptyBorder(30, 24, 20, 24));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        iconLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(FONT_SUBTITLE);
        titleLabel.setForeground(TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descLabel = new JLabel(description);
        descLabel.setFont(FONT_SMALL);
        descLabel.setForeground(TEXT_SECONDARY);
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(iconLabel);
        content.add(Box.createVerticalStrut(12));
        content.add(titleLabel);
        content.add(Box.createVerticalStrut(6));
        content.add(descLabel);

        card.add(content, BorderLayout.CENTER);
        return card;
    }

    /**
     * Crea un separador horizontal estilizado
     */
    public static JSeparator createSeparator() {
        JSeparator sep = new JSeparator();
        sep.setForeground(BORDER);
        sep.setBackground(BORDER);
        return sep;
    }
}
