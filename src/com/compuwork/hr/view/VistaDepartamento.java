package com.compuwork.hr.view;

import com.compuwork.hr.model.Empleado;
import com.compuwork.hr.model.Departamento;
import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

public class VistaDepartamento extends JDialog {

    private JTextField txtNombre;
    private JButton btnCrear, btnListar, btnAsignar, btnEliminar, btnCargar, btnActualizar;
    private JComboBox<Empleado> cboEmpleados;
    private JComboBox<Departamento> cboDepartamentos;

    private JTable tablaDepartamentos;
    private DefaultTableModel modeloTabla;

    private Departamento departamentoSeleccionado;

    public VistaDepartamento(JFrame parent) {
        super(parent, "Gestión de Departamentos", true);
        setSize(550, 450);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        JPanel pnlNorte = new JPanel(new GridLayout(2, 1, 10, 10));
        pnlNorte.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel para la gestión de departamentos
        JPanel pnlGestion = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        pnlGestion.setBorder(BorderFactory.createTitledBorder("Gestión de Departamentos"));
        pnlGestion.add(new JLabel("Nombre:"));
        txtNombre = new JTextField(15);
        pnlGestion.add(txtNombre);
        btnCrear = new JButton("Crear");
        pnlGestion.add(btnCrear);
        btnCargar = new JButton("Cargar");
        pnlGestion.add(btnCargar);
        btnActualizar = new JButton("Actualizar");
        pnlGestion.add(btnActualizar);
        btnEliminar = new JButton("Eliminar");
        pnlGestion.add(btnEliminar);
        btnListar = new JButton("Listar");
        pnlGestion.add(btnListar);

        // Panel para la asignación de empleados
        JPanel pnlAsignacion = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        pnlAsignacion.setBorder(BorderFactory.createTitledBorder("Asignar Empleado a Departamento"));
        pnlAsignacion.add(new JLabel("Empleado:"));
        cboEmpleados = new JComboBox<>();
        pnlAsignacion.add(cboEmpleados);
        pnlAsignacion.add(new JLabel("Departamento:"));
        cboDepartamentos = new JComboBox<>();
        pnlAsignacion.add(cboDepartamentos);
        btnAsignar = new JButton("Asignar");
        pnlAsignacion.add(btnAsignar);

        pnlNorte.add(pnlGestion);
        pnlNorte.add(pnlAsignacion);

        // Configuración de la tabla
        String[] columnas = {"ID", "Departamento", "Empleados Asignados"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaDepartamentos = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaDepartamentos);

        add(pnlNorte, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    public DefaultTableModel getModeloTabla() {
        return modeloTabla;
    }

    public JTable getTablaDepartamentos() {
        return tablaDepartamentos;
    }

    public Departamento getDepartamentoSeleccionado() {
        return departamentoSeleccionado;
    }

    public void setDepartamentoSeleccionado(Departamento dep) {
        this.departamentoSeleccionado = dep;
    }

    public JTextField getTxtNombre() {
        return txtNombre;
    }

    public JButton getBtnCrear() {
        return btnCrear;
    }

    public JButton getBtnListar() {
        return btnListar;
    }

    public JButton getBtnEliminar() {
        return btnEliminar;
    }

    public JButton getBtnAsignar() {
        return btnAsignar;
    }

    public JButton getBtnCargar() {
        return btnCargar;
    }

    public JButton getBtnActualizar() {
        return btnActualizar;
    }

    public JComboBox<Empleado> getCboEmpleados() {
        return cboEmpleados;
    }

    public JComboBox<Departamento> getCboDepartamentos() {
        return cboDepartamentos;
    }
}
