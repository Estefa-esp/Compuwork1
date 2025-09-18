package com.compuwork.hr.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import com.compuwork.hr.model.Empleado;
import javax.swing.table.DefaultTableModel;

public class VistaEmpleado extends JDialog {

    private JTextField txtNombre, txtSalario, txtBonificacion, txtMeses;
    private JComboBox<String> cboTipo;
    private JButton btnAgregar, btnListar, btnEliminar, btnCargar, btnActualizar;

    private JTable tablaEmpleados;
    private DefaultTableModel modeloTabla;

    private Empleado empleadoSeleccionado;
    private JPanel pnlCamposDinamicos;

    public VistaEmpleado(JFrame parent) {
        super(parent, "Gestión de Empleados", true);
        setSize(550, 450);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        JPanel pnlNorte = new JPanel(new BorderLayout(10, 10));

        JPanel pnlFormulario = new JPanel(new GridLayout(3, 2, 5, 5));
        pnlFormulario.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        pnlFormulario.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        pnlFormulario.add(txtNombre);

        pnlFormulario.add(new JLabel("Salario:"));
        txtSalario = new JTextField();
        pnlFormulario.add(txtSalario);

        pnlFormulario.add(new JLabel("Tipo de Empleado:"));
        cboTipo = new JComboBox<>(new String[]{"Permanente", "Temporal"});
        pnlFormulario.add(cboTipo);

        pnlCamposDinamicos = new JPanel(new CardLayout());
        JPanel pnlPermanente = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlPermanente.add(new JLabel("Bonificación Anual:"));
        txtBonificacion = new JTextField(10);
        pnlPermanente.add(txtBonificacion);

        JPanel pnlTemporal = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlTemporal.add(new JLabel("Meses de Contrato:"));
        txtMeses = new JTextField(10);
        pnlTemporal.add(txtMeses);

        pnlCamposDinamicos.add(pnlPermanente, "Permanente");
        pnlCamposDinamicos.add(pnlTemporal, "Temporal");

        pnlNorte.add(pnlFormulario, BorderLayout.NORTH);
        pnlNorte.add(pnlCamposDinamicos, BorderLayout.CENTER);

        JPanel pnlBotones = new JPanel(new GridLayout(1, 4, 5, 5));
        btnAgregar = new JButton("Agregar");
        btnListar = new JButton("Listar");
        btnEliminar = new JButton("Eliminar");
        btnCargar = new JButton("Cargar");
        btnActualizar = new JButton("Actualizar");
        pnlBotones.add(btnAgregar);
        pnlBotones.add(btnListar);
        pnlBotones.add(btnCargar);
        pnlBotones.add(btnActualizar);
        pnlBotones.add(btnEliminar);

        pnlNorte.add(pnlBotones, BorderLayout.SOUTH);

        String[] columnas = {"ID", "Nombre", "Salario", "Tipo", "Detalle"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaEmpleados = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaEmpleados);

        add(pnlNorte, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    public DefaultTableModel getModeloTabla() {
        return modeloTabla;
    }

    public JTable getTablaEmpleados() {
        return tablaEmpleados;
    }

    public void mostrarCamposTipo(String tipo) {
        CardLayout cl = (CardLayout) (pnlCamposDinamicos.getLayout());
        cl.show(pnlCamposDinamicos, tipo);
    }

    public void addTipoListener(ActionListener listener) {
        cboTipo.addActionListener(listener);
    }

    public JTextField getTxtNombre() {
        return txtNombre;
    }

    public JTextField getTxtSalario() {
        return txtSalario;
    }

    public JTextField getTxtBonificacion() {
        return txtBonificacion;
    }

    public JTextField getTxtMeses() {
        return txtMeses;
    }

    public JComboBox<String> getCboTipo() {
        return cboTipo;
    }

    public JButton getBtnAgregar() {
        return btnAgregar;
    }

    public JButton getBtnListar() {
        return btnListar;
    }

    public JButton getBtnEliminar() {
        return btnEliminar;
    }

    public JButton getBtnCargar() {
        return btnCargar;
    }

    public JButton getBtnActualizar() {
        return btnActualizar;
    }

    public Empleado getEmpleadoSeleccionado() {
        return empleadoSeleccionado;
    }

    public void setEmpleadoSeleccionado(Empleado empleadoSeleccionado) {
        this.empleadoSeleccionado = empleadoSeleccionado;
    }
}
