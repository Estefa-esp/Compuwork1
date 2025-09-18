package com.compuwork.hr.view;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class VistaPrincipal extends JFrame {

    private JButton btnEmpleados, btnDepartamentos, btnReportes, btnSalir;

    public VistaPrincipal() {
        setTitle("CompuWorkHR - Menú Principal");
        setSize(450, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal con un gradiente como fondo
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(50, 50, 50); // Color oscuro
                Color color2 = new Color(100, 100, 100); // Color gris
                GradientPaint gp = new GradientPaint(0, 0, color1, getWidth(), getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        backgroundPanel.setLayout(new GridBagLayout());

        // Panel semi-transparente para agrupar los botones
        JPanel transparentPanel = new JPanel();
        transparentPanel.setOpaque(false);
        transparentPanel.setLayout(new GridBagLayout());
        transparentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Panel para los botones principales
        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 15, 15));
        buttonPanel.setOpaque(false);

        // Crear y estilizar los botones
        btnEmpleados = new JButton("Gestión de Empleados");
        estilizarBoton(btnEmpleados, new Color(100, 149, 237));

        btnDepartamentos = new JButton("Gestión de Departamentos");
        estilizarBoton(btnDepartamentos, new Color(100, 149, 237));

        btnReportes = new JButton("Generar Reportes");
        estilizarBoton(btnReportes, new Color(100, 149, 237));

        // Añadir botones al panel
        buttonPanel.add(btnEmpleados);
        buttonPanel.add(btnDepartamentos);
        buttonPanel.add(btnReportes);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        transparentPanel.add(buttonPanel, gbc);

        // Botón de Salir, estilizado y separado
        btnSalir = new JButton("Salir");
        estilizarBoton(btnSalir, new Color(255, 102, 102));

        gbc.gridy = 1;
        gbc.insets = new Insets(20, 0, 0, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        transparentPanel.add(btnSalir, gbc);

        backgroundPanel.add(transparentPanel);
        add(backgroundPanel);
    }

    private void estilizarBoton(JButton button, Color color) {
        button.setFocusPainted(false);
        button.setForeground(Color.white);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        button.setContentAreaFilled(false); // Para el efecto transparente
        button.setOpaque(false); // Para el efecto transparente
        button.setBorderPainted(false);

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });

        // Override el método de pintura para dibujar el fondo redondeado
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.fill(new RoundRectangle2D.Double(0, 0, c.getWidth() - 1, c.getHeight() - 1, 20, 20));
                super.paint(g2, c);
                g2.dispose();
            }
        });
    }

    public JButton getBtnEmpleados() {
        return btnEmpleados;
    }

    public JButton getBtnDepartamentos() {
        return btnDepartamentos;
    }

    public JButton getBtnReportes() {
        return btnReportes;
    }

    public JButton getBtnSalir() {
        return btnSalir;
    }
}
