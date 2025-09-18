package com.compuwork.hr.view;

import com.compuwork.hr.model.Empleado;
import com.compuwork.hr.model.Departamento;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;

public class VistaReporte extends JDialog {

    private JComboBox<String> cboTipoReporte;
    private JComboBox<Empleado> cboEmpleados;
    private JComboBox<Departamento> cboDepartamentos;
    private JButton btnGenerar;
    private JTable tablaReporte;
    private DefaultTableModel modeloTabla;

    public VistaReporte(JFrame parent) {
        super(parent, "Generar Reportes", true);
        setSize(700, 500);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JPanel pnlForm = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        pnlForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        pnlForm.add(new JLabel("Tipo de Reporte:"));
        cboTipoReporte = new JComboBox<>(new String[]{"Individual", "Por Departamento"});
        pnlForm.add(cboTipoReporte);

        pnlForm.add(new JLabel("Empleado:"));
        cboEmpleados = new JComboBox<>();
        pnlForm.add(cboEmpleados);

        pnlForm.add(new JLabel("Departamento:"));
        cboDepartamentos = new JComboBox<>();
        pnlForm.add(cboDepartamentos);

        btnGenerar = new JButton("Generar Reporte");
        pnlForm.add(btnGenerar);

        // La tabla ahora ocupa todo el centro
        String[] columnas = {"ID", "Nombre", "Salario", "Tipo", "Departamento", "Detalle"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaReporte = new JTable(modeloTabla);

        add(pnlForm, BorderLayout.NORTH);
        add(new JScrollPane(tablaReporte), BorderLayout.CENTER);
    }

    public void addTipoReporteListener(ActionListener listener) {
        cboTipoReporte.addActionListener(listener);
    }

    public JComboBox<String> getCboTipoReporte() {
        return cboTipoReporte;
    }

    public JComboBox<Empleado> getCboEmpleados() {
        return cboEmpleados;
    }

    public JComboBox<Departamento> getCboDepartamentos() {
        return cboDepartamentos;
    }

    public JButton getBtnGenerar() {
        return btnGenerar;
    }

    public DefaultTableModel getModeloTabla() {
        return modeloTabla;
    }
}
