package com.compuwork.hr.view;

import javax.swing.*;

public class MainView extends JFrame {

    private JButton btnAgregarEmpleado;
    private JButton btnVerReporte;

    public MainView() {
        setTitle("CompuWorkHR - Gestión de Recursos Humanos");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        btnAgregarEmpleado = new JButton("Agregar Empleado");
        btnVerReporte = new JButton("Ver Reporte");

        JPanel panel = new JPanel();
        panel.add(btnAgregarEmpleado);
        panel.add(btnVerReporte);

        add(panel);
    }

    public JButton getBtnAgregarEmpleado() {
        return btnAgregarEmpleado;
    }

    public JButton getBtnVerReporte() {
        return btnVerReporte;
    }
}
