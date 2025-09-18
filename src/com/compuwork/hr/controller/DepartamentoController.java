// Archivo: DepartamentoController.java
package com.compuwork.hr.controller;

import com.compuwork.hr.db.MemoriaDB;
import com.compuwork.hr.model.*;
import com.compuwork.hr.view.VistaDepartamento;
import com.compuwork.hr.excepcion.AppExcepcion;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DepartamentoController {

    private VistaDepartamento vista;

    public DepartamentoController(VistaDepartamento vista) {
        this.vista = vista;
        this.vista.getBtnCrear().addActionListener(e -> crearDepartamento());
        this.vista.getBtnListar().addActionListener(e -> listarDepartamentos());
        this.vista.getBtnEliminar().addActionListener(e -> eliminarDepartamento());
        this.vista.getBtnAsignar().addActionListener(e -> asignarEmpleado());
        this.vista.getBtnCargar().addActionListener(e -> cargarDepartamento());
        this.vista.getBtnActualizar().addActionListener(e -> actualizarDepartamento());
        llenarCombos();
        listarDepartamentos(); // La tabla se lista solo al inicio
    }

    private void crearDepartamento() {
        try {
            String nombre = vista.getTxtNombre().getText().trim();
            if (nombre.isEmpty()) {
                throw new AppExcepcion("El nombre no puede estar vacío");
            }
            if (MemoriaDB.buscarDepartamentoPorNombre(nombre) != null) {
                throw new AppExcepcion("Ya existe un departamento con ese nombre.");
            }
            Departamento nuevoDepartamento = new Departamento(MemoriaDB.nuevoIdDepartamento(), nombre);
            MemoriaDB.departamentos.add(nuevoDepartamento);
            JOptionPane.showMessageDialog(vista, "Departamento creado correctamente.");
            vista.getTxtNombre().setText("");
            llenarCombos();
            // Ya no se llama a listarDepartamentos() aquí
        } catch (AppExcepcion ex) {
            JOptionPane.showMessageDialog(vista, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void listarDepartamentos() {
        DefaultTableModel modelo = vista.getModeloTabla();
        modelo.setRowCount(0);

        if (MemoriaDB.departamentos.isEmpty()) {
            return;
        }

        for (Departamento d : MemoriaDB.departamentos) {
            Object[] fila = {
                d.getId(),
                d.getNombre(),
                d.getEmpleados().size()
            };
            modelo.addRow(fila);
        }
    }

    private void eliminarDepartamento() {
        int filaSeleccionada = vista.getTablaDepartamentos().getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un departamento de la tabla para eliminar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int departamentoId = (int) vista.getModeloTabla().getValueAt(filaSeleccionada, 0);
        Departamento dep = MemoriaDB.buscarDepartamentoPorId(departamentoId);

        if (dep != null) {
            int confirmacion = JOptionPane.showConfirmDialog(vista, "¿Está seguro de que desea eliminar el departamento " + dep.getNombre() + "?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                try {
                    MemoriaDB.eliminarDepartamento(dep);
                    JOptionPane.showMessageDialog(vista, "Departamento eliminado correctamente.");
                    vista.getTxtNombre().setText("");
                    llenarCombos();
                    // Ya no se llama a listarDepartamentos() aquí
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(vista, "Error al eliminar el departamento: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    private void asignarEmpleado() {
        Departamento dep = (Departamento) vista.getCboDepartamentos().getSelectedItem();
        Empleado emp = (Empleado) vista.getCboEmpleados().getSelectedItem();

        if (dep != null && emp != null) {
            try {
                dep.agregarEmpleado(emp);
                JOptionPane.showMessageDialog(vista, "Empleado asignado correctamente a " + dep.getNombre());
                // Ya no se llama a listarDepartamentos() aquí
            } catch (AppExcepcion ex) {
                JOptionPane.showMessageDialog(vista, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(vista, "Seleccione un departamento y un empleado.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void cargarDepartamento() {
        int filaSeleccionada = vista.getTablaDepartamentos().getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un departamento de la tabla para cargar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int departamentoId = (int) vista.getModeloTabla().getValueAt(filaSeleccionada, 0);
        Departamento dep = MemoriaDB.buscarDepartamentoPorId(departamentoId);

        if (dep != null) {
            vista.setDepartamentoSeleccionado(dep);
            vista.getTxtNombre().setText(dep.getNombre());
        }
    }

    private void actualizarDepartamento() {
        Departamento dep = vista.getDepartamentoSeleccionado();
        if (dep == null) {
            JOptionPane.showMessageDialog(vista, "Primero cargue un departamento para actualizar.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            String nuevoNombre = vista.getTxtNombre().getText().trim();
            if (nuevoNombre.isEmpty()) {
                throw new AppExcepcion("El nombre no puede estar vacío.");
            }
            dep.setNombre(nuevoNombre);
            JOptionPane.showMessageDialog(vista, "Departamento actualizado correctamente.");
            vista.getTxtNombre().setText("");
            llenarCombos();
            // Ya no se llama a listarDepartamentos() aquí
        } catch (AppExcepcion ex) {
            JOptionPane.showMessageDialog(vista, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void llenarCombos() {
        vista.getCboEmpleados().removeAllItems();
        for (Empleado e : MemoriaDB.empleados) {
            vista.getCboEmpleados().addItem(e);
        }

        vista.getCboDepartamentos().removeAllItems();
        for (Departamento d : MemoriaDB.departamentos) {
            vista.getCboDepartamentos().addItem(d);
        }
    }
}
