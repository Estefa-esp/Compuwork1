package com.compuwork.hr.controller;

import com.compuwork.hr.model.*;
import com.compuwork.hr.view.MainView;
import javax.swing.*;

public class HRController {

    private MainView view;

    public HRController(MainView view) {
        this.view = view;
        this.view.getBtnAgregarEmpleado().addActionListener(e -> agregarEmpleado());
        this.view.getBtnVerReporte().addActionListener(e -> verReporte());
    }

    private void agregarEmpleado() {
        try {
            String nombre = JOptionPane.showInputDialog("Nombre del empleado:");
            String tipo = JOptionPane.showInputDialog("Tipo (1=Permanente, 2=Temporal):");

            if (tipo.equals("1")) {
                double salario = Double.parseDouble(JOptionPane.showInputDialog("Salario:"));
                double bonificacion = Double.parseDouble(JOptionPane.showInputDialog("Bonificación anual:"));
                EmpleadoPermanente emp = new EmpleadoPermanente(1, nombre, salario, bonificacion);
                JOptionPane.showMessageDialog(null, emp.generarReporte());
            } else {
                double salario = Double.parseDouble(JOptionPane.showInputDialog("Salario:"));
                int meses = Integer.parseInt(JOptionPane.showInputDialog("Meses de contrato:"));
                EmpleadoTemporal emp = new EmpleadoTemporal(2, nombre, salario, meses);
                JOptionPane.showMessageDialog(null, emp.generarReporte());
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void verReporte() {
        JOptionPane.showMessageDialog(null, "Reporte de ejemplo generado.");
    }
}
