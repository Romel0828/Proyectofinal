package com.almacen;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class ProductosView extends JFrame {

    private static final long serialVersionUID = 1L;
    private JTable tabla;
    private DefaultTableModel modelo;
    private JLabel stockInfoLabel;

    @SuppressWarnings("this-escape")
    public ProductosView() {
        UITheme.styleFrame(this, "AlmacénITLA — Gestión de Productos", 850, 580);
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

        JLabel headerTitle = new JLabel("  📦  Gestión de Productos");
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
        modelo.addColumn("Nombre");
        modelo.addColumn("Precio");
        modelo.addColumn("Cantidad");

        tabla = new JTable(modelo);
        UITheme.styleTable(tabla);

        // Formato especial para precios
        tabla.getColumnModel().getColumn(2).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (value != null) {
                    try {
                        setText(String.format("$%,.2f", Double.parseDouble(value.toString())));
                    } catch (NumberFormatException e) {
                        setText(value.toString());
                    }
                }
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? UITheme.BG_CARD : UITheme.BG_INPUT);
                }
                ((JLabel) c).setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
                return c;
            }
        });

        // Formato color para cantidad
        tabla.getColumnModel().getColumn(3).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (value != null) {
                    try {
                        int cant = Integer.parseInt(value.toString());
                        if (!isSelected) {
                            if (cant <= 5) {
                                setForeground(UITheme.DANGER);
                            } else if (cant <= 15) {
                                setForeground(UITheme.WARNING);
                            } else {
                                setForeground(UITheme.SUCCESS);
                            }
                            c.setBackground(row % 2 == 0 ? UITheme.BG_CARD : UITheme.BG_INPUT);
                        }
                        setText(cant + " uds.");
                    } catch (NumberFormatException e) {
                        setText(value.toString());
                    }
                }
                ((JLabel) c).setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
                ((JLabel) c).setFont(UITheme.FONT_BODY_BOLD);
                return c;
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        UITheme.styleScrollPane(scroll);
        content.add(scroll, BorderLayout.CENTER);

        // Info footer
        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setOpaque(false);
        JLabel colorLegend = UITheme.createSecondaryLabel("🔴 ≤5  🟡 ≤15  🟢 >15 — Indicador de stock");
        infoPanel.add(colorLegend, BorderLayout.WEST);

        stockInfoLabel = UITheme.createSecondaryLabel("📊 Cargando...");
        infoPanel.add(stockInfoLabel, BorderLayout.EAST);

        content.add(infoPanel, BorderLayout.SOUTH);

        mainPanel.add(content, BorderLayout.CENTER);

        // ═══════════════════════════════════════════
        //  EVENTOS
        // ═══════════════════════════════════════════
        btnCargar.addActionListener(e -> cargarDatos());
        btnNuevo.addActionListener(e -> agregarProducto());
        btnEliminar.addActionListener(e -> eliminarProducto());
        btnEditar.addActionListener(e -> editarProducto());
        btnVolver.addActionListener(e -> {
            dispose();
        });

        setContentPane(mainPanel);

        // Cargar datos automáticamente
        cargarDatos();
    }

    // Método para cargar productos
    private void cargarDatos() {
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
        try {
            modelo.setRowCount(0); // limpiar tabla

            con = Conexion.conectar();
            if (con == null) {
                JOptionPane.showMessageDialog(this,
                    "No se pudo conectar a la base de datos",
                    "Error de conexión", JOptionPane.ERROR_MESSAGE);
                return;
            }

            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM productos");

            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getDouble("precio"),
                    rs.getInt("cantidad_disponible")
                };
                modelo.addRow(fila);
            }
            stockInfoLabel.setText("📊 Total de productos: " + modelo.getRowCount());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al cargar productos: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            Conexion.cerrar(rs, st, con);
        }
    }

    // Método para agregar producto
    private void agregarProducto() {
        // Panel personalizado para input
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Nombre:"));
        JTextField tfNombre = new JTextField();
        panel.add(tfNombre);

        panel.add(new JLabel("Precio:"));
        JTextField tfPrecio = new JTextField();
        panel.add(tfPrecio);

        panel.add(new JLabel("Cantidad:"));
        JTextField tfCantidad = new JTextField();
        panel.add(tfCantidad);

        int result = JOptionPane.showConfirmDialog(this, panel,
            "Nuevo Producto", JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) return;

        String nombre = tfNombre.getText().trim();
        String precioStr = tfPrecio.getText().trim();
        String cantidadStr = tfCantidad.getText().trim();

        if (nombre.isEmpty() || precioStr.isEmpty() || cantidadStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Todos los campos son requeridos",
                "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Connection con = null;
        PreparedStatement ps = null;
        try {
            double precio = Double.parseDouble(precioStr);
            int cantidad = Integer.parseInt(cantidadStr);

            con = Conexion.conectar();
            if (con == null) {
                JOptionPane.showMessageDialog(this,
                    "No se pudo conectar a la base de datos",
                    "Error de conexión", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String sql = "INSERT INTO productos (nombre, precio, cantidad_disponible) VALUES (?, ?, ?)";
            ps = con.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.setInt(3, cantidad);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                "Producto agregado correctamente",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);

            cargarDatos();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Precio y cantidad deben ser valores numéricos",
                "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            Conexion.cerrar(ps, con);
        }
    }
    
    
    private void eliminarProducto() {
        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                "Seleccione un producto de la tabla",
                "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nombre = (String) modelo.getValueAt(fila, 1);

        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar \"" + nombre + "\"?",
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

            String sql = "DELETE FROM productos WHERE id=?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                "Producto eliminado correctamente",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);

            cargarDatos();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            Conexion.cerrar(ps, con);
        }
    }
    
    private void editarProducto() {
        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                "Seleccione un producto de la tabla",
                "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) modelo.getValueAt(fila, 0);
        String nombreActual = (String) modelo.getValueAt(fila, 1);
        double precioActual = Double.parseDouble(modelo.getValueAt(fila, 2).toString());
        int cantidadActual = Integer.parseInt(modelo.getValueAt(fila, 3).toString());

        // Panel de edición
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Nombre:"));
        JTextField tfNombre = new JTextField(nombreActual);
        panel.add(tfNombre);

        panel.add(new JLabel("Precio:"));
        JTextField tfPrecio = new JTextField(String.valueOf(precioActual));
        panel.add(tfPrecio);

        panel.add(new JLabel("Cantidad:"));
        JTextField tfCantidad = new JTextField(String.valueOf(cantidadActual));
        panel.add(tfCantidad);

        int result = JOptionPane.showConfirmDialog(this, panel,
            "Editar Producto", JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) return;

        String nuevoNombre = tfNombre.getText().trim();
        String nuevoPrecioStr = tfPrecio.getText().trim();
        String nuevaCantidadStr = tfCantidad.getText().trim();

        if (nuevoNombre.isEmpty() || nuevoPrecioStr.isEmpty() || nuevaCantidadStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Todos los campos son requeridos",
                "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Connection con = null;
        PreparedStatement ps = null;
        try {
            double nuevoPrecio = Double.parseDouble(nuevoPrecioStr);
            int nuevaCantidad = Integer.parseInt(nuevaCantidadStr);

            con = Conexion.conectar();
            if (con == null) {
                JOptionPane.showMessageDialog(this,
                    "No se pudo conectar a la base de datos",
                    "Error de conexión", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String sql = "UPDATE productos SET nombre=?, precio=?, cantidad_disponible=? WHERE id=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, nuevoNombre);
            ps.setDouble(2, nuevoPrecio);
            ps.setInt(3, nuevaCantidad);
            ps.setInt(4, id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                "Producto actualizado correctamente",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);

            cargarDatos();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Precio y cantidad deben ser valores numéricos",
                "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            Conexion.cerrar(ps, con);
        }
    }
}