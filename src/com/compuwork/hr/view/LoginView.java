package com.compuwork.hr.view;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class LoginView extends JDialog {

    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnLogin;

    public LoginView(JFrame parent) {
        super(parent, "Inicio de Sesión", true);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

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

        // Panel del formulario con efecto Glassmorphism
        JPanel glassPanel = new JPanel();
        glassPanel.setOpaque(false);
        glassPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        glassPanel.setLayout(new GridBagLayout());

        // Este panel simula el efecto de vidrio con un color semi-transparente
        JPanel glassEffectPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(255, 255, 255, 50)); // Color blanco semi-transparente
                g2d.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 25, 25));
            }
        };
        glassEffectPanel.setOpaque(false);
        glassEffectPanel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.anchor = GridBagConstraints.WEST;

        // Título estilizado
        JLabel titleLabel = new JLabel("ACCESO AL SISTEMA");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(Color.white);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        glassEffectPanel.add(titleLabel, gbc);

        // Etiqueta y campo de usuario
        JLabel userLabel = new JLabel("USUARIO:");
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        userLabel.setForeground(Color.white);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;
        glassEffectPanel.add(userLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtUsuario = new JTextField(15);
        txtUsuario.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255, 100)));
        txtUsuario.setBackground(new Color(0, 0, 0, 0)); // Transparente
        txtUsuario.setForeground(Color.white);
        txtUsuario.setCaretColor(Color.white);
        glassEffectPanel.add(txtUsuario, gbc);

        // Etiqueta y campo de contraseña
        JLabel passLabel = new JLabel("CONTRASEÑA:");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        passLabel.setForeground(Color.white);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        glassEffectPanel.add(passLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtContrasena = new JPasswordField(15);
        txtContrasena.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255, 100)));
        txtContrasena.setBackground(new Color(0, 0, 0, 0)); // Transparente
        txtContrasena.setForeground(Color.white);
        txtContrasena.setCaretColor(Color.white);
        glassEffectPanel.add(txtContrasena, gbc);

        // Botón de login
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        btnLogin = new JButton("INICIAR SESIÓN");
        estilizarBoton(btnLogin, new Color(255, 102, 0, 200));

        glassEffectPanel.add(btnLogin, gbc);

        glassPanel.add(glassEffectPanel);
        backgroundPanel.add(glassPanel);
        add(backgroundPanel);
    }

    private void estilizarBoton(JButton button, Color color) {
        button.setFocusPainted(false);
        button.setForeground(Color.white);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setBorderPainted(false);

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });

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

    public JTextField getTxtUsuario() {
        return txtUsuario;
    }

    public JPasswordField getTxtContrasena() {
        return txtContrasena;
    }

    public JButton getBtnLogin() {
        return btnLogin;
    }
}
