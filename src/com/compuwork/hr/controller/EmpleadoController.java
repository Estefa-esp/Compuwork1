package com.compuwork.hr.controller;

import com.compuwork.hr.db.MemoriaDB;
import com.compuwork.hr.model.*;
import com.compuwork.hr.view.VistaEmpleado;
import com.compuwork.hr.util.Validador;
import com.compuwork.hr.excepcion.AppExcepcion;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class EmpleadoController {

    private VistaEmpleado vista;

    public EmpleadoController(VistaEmpleado vista) {
        this.vista = vista;
        this.vista.getBtnAgregar().addActionListener(e -> agregarEmpleado());
        this.vista.getBtnListar().addActionListener(e -> listarEmpleados());
        this.vista.getBtnEliminar().addActionListener(e -> eliminarEmpleado());
        this.vista.getBtnCargar().addActionListener(e -> cargarEmpleado());
        this.vista.getBtnActualizar().addActionListener(e -> actualizarEmpleado());
        this.vista.addTipoListener(e -> actualizarCamposPorTipo());
        actualizarCamposPorTipo();
        // Llamada inicial para cargar la tabla al abrir la ventana.
        listarEmpleados();
    }

    private void agregarEmpleado() {
        try {
            String nombre = vista.getTxtNombre().getText().trim();
            String salarioStr = vista.getTxtSalario().getText().trim();
            String tipo = (String) vista.getCboTipo().getSelectedItem();

            if (nombre.isEmpty() || salarioStr.isEmpty()) {
                throw new AppExcepcion("Nombre y salario son obligatorios.");
            }
            double salario = Double.parseDouble(salarioStr);
            Validador.validarSalario(salario);

            if (MemoriaDB.buscarEmpleadoPorNombre(nombre) != null) {
                throw new AppExcepcion("Ya existe un empleado con ese nombre.");
            }

            Empleado nuevoEmpleado;
            if ("Permanente".equals(tipo)) {
                String bonificacionStr = vista.getTxtBonificacion().getText().trim();
                double bonificacion = Double.parseDouble(bonificacionStr);
                nuevoEmpleado = new EmpleadoPermanente(MemoriaDB.nuevoIdEmpleado(), nombre, salario, bonificacion);
            } else {
                String mesesStr = vista.getTxtMeses().getText().trim();
                int meses = Integer.parseInt(mesesStr);
                nuevoEmpleado = new EmpleadoTemporal(MemoriaDB.nuevoIdEmpleado(), nombre, salario, meses);
            }

            MemoriaDB.empleados.add(nuevoEmpleado);

            JOptionPane.showMessageDialog(vista, "Empleado agregado correctamente.");
            limpiarCampos();

        } catch (AppExcepcion ex) {
            JOptionPane.showMessageDialog(vista, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Ingrese números válidos para salario, bonificación o meses.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarEmpleado() {
        int filaSeleccionada = vista.getTablaEmpleados().getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un empleado de la tabla para eliminar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int empleadoId = (int) vista.getModeloTabla().getValueAt(filaSeleccionada, 0);
        Empleado emp = MemoriaDB.buscarEmpleadoPorId(empleadoId);

        if (emp != null) {
            int confirmacion = JOptionPane.showConfirmDialog(vista, "¿Está seguro de que desea eliminar a " + emp.getNombre() + "?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                try {
                    MemoriaDB.eliminarEmpleado(emp);
                    JOptionPane.showMessageDialog(vista, "Empleado eliminado correctamente.");
                    limpiarCampos();
                    listarEmpleados();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(vista, "Error al eliminar el empleado: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    private void cargarEmpleado() {
        int filaSeleccionada = vista.getTablaEmpleados().getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un empleado de la tabla para cargar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Se obtiene el ID del empleado desde la tabla
        int empleadoId = (int) vista.getModeloTabla().getValueAt(filaSeleccionada, 0);
        Empleado emp = MemoriaDB.buscarEmpleadoPorId(empleadoId);

        if (emp != null) {
            vista.setEmpleadoSeleccionado(emp);
            vista.getTxtNombre().setText(emp.getNombre());
            vista.getTxtSalario().setText(String.valueOf(emp.getSalario()));
            if (emp instanceof EmpleadoPermanente) {
                vista.getCboTipo().setSelectedItem("Permanente");
                vista.getTxtBonificacion().setText(String.valueOf(((EmpleadoPermanente) emp).getBonificacionAnual()));
            } else {
                vista.getCboTipo().setSelectedItem("Temporal");
                vista.getTxtMeses().setText(String.valueOf(((EmpleadoTemporal) emp).getMesesContrato()));
            }
            actualizarCamposPorTipo();
        }
    }

    // Archivo: EmpleadoController.java
    private void actualizarEmpleado() {
        Empleado emp = vista.getEmpleadoSeleccionado();
        if (emp == null) {
            JOptionPane.showMessageDialog(vista, "Primero cargue un empleado para actualizar.");
            return;
        }

        try {
            String nuevoNombre = vista.getTxtNombre().getText().trim();
            String nuevoSalarioStr = vista.getTxtSalario().getText().trim();
            String nuevoTipo = (String) vista.getCboTipo().getSelectedItem();

            if (nuevoNombre.isEmpty() || nuevoSalarioStr.isEmpty()) {
                throw new AppExcepcion("El nombre y salario no pueden estar vacíos.");
            }
            double nuevoSalario = Double.parseDouble(nuevoSalarioStr);
            Validador.validarSalario(nuevoSalario);

            Empleado empExistente = MemoriaDB.buscarEmpleadoPorNombre(nuevoNombre);
            if (empExistente != null && empExistente != emp) {
                throw new AppExcepcion("Ya existe un empleado con ese nombre.");
            }

            // Se verifica si el tipo de empleado ha cambiado
            String tipoActual = emp.getClass().getSimpleName().replace("Empleado", ""); // Permanente o Temporal

            if (!tipoActual.equals(nuevoTipo)) {
                // Si el tipo es diferente, se elimina el objeto antiguo y se crea uno nuevo
                MemoriaDB.eliminarEmpleado(emp); // Se elimina el objeto del tipo antiguo

                if ("Permanente".equals(nuevoTipo)) {
                    double nuevaBonificacion = Double.parseDouble(vista.getTxtBonificacion().getText());
                    EmpleadoPermanente nuevoEmp = new EmpleadoPermanente(emp.getId(), nuevoNombre, nuevoSalario, nuevaBonificacion);
                    nuevoEmp.setDepartamento(emp.getDepartamento()); // Mantiene la asignación de departamento
                    MemoriaDB.empleados.add(nuevoEmp);
                } else { // Temporal
                    int nuevosMeses = Integer.parseInt(vista.getTxtMeses().getText());
                    EmpleadoTemporal nuevoEmp = new EmpleadoTemporal(emp.getId(), nuevoNombre, nuevoSalario, nuevosMeses);
                    nuevoEmp.setDepartamento(emp.getDepartamento()); // Mantiene la asignación de departamento
                    MemoriaDB.empleados.add(nuevoEmp);
                }

            } else {
                // Si el tipo no ha cambiado, se actualizan solo los atributos
                emp.setNombre(nuevoNombre);
                emp.setSalario(nuevoSalario);

                if (emp instanceof EmpleadoPermanente) {
                    double nuevaBonificacion = Double.parseDouble(vista.getTxtBonificacion().getText());
                    ((EmpleadoPermanente) emp).setBonificacionAnual(nuevaBonificacion);
                } else if (emp instanceof EmpleadoTemporal) {
                    int nuevosMeses = Integer.parseInt(vista.getTxtMeses().getText());
                    ((EmpleadoTemporal) emp).setMesesContrato(nuevosMeses);
                }
            }

            JOptionPane.showMessageDialog(vista, "Empleado actualizado correctamente.");
            limpiarCampos();
            listarEmpleados();

        } catch (AppExcepcion ex) {
            JOptionPane.showMessageDialog(vista, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Ingrese números válidos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void listarEmpleados() {
        DefaultTableModel modelo = vista.getModeloTabla();
        modelo.setRowCount(0);

        if (MemoriaDB.empleados.isEmpty()) {
            return;
        }

        for (Empleado e : MemoriaDB.empleados) {
            String tipo = e.getClass().getSimpleName();
            String detalle = "";

            if (e instanceof EmpleadoPermanente) {
                detalle = "Bonif: " + ((EmpleadoPermanente) e).getBonificacionAnual();
            } else if (e instanceof EmpleadoTemporal) {
                detalle = "Meses: " + ((EmpleadoTemporal) e).getMesesContrato();
            }

            Object[] fila = {
                e.getId(),
                e.getNombre(),
                e.getSalario(),
                tipo,
                detalle
            };
            modelo.addRow(fila);
        }
    }

    private void limpiarCampos() {
        vista.getTxtNombre().setText("");
        vista.getTxtSalario().setText("");
        vista.getTxtBonificacion().setText("");
        vista.getTxtMeses().setText("");
        vista.setEmpleadoSeleccionado(null);
        vista.getCboTipo().setSelectedItem("Permanente");
    }

    private void actualizarCamposPorTipo() {
        String tipo = (String) vista.getCboTipo().getSelectedItem();
        vista.mostrarCamposTipo(tipo);
    }
}
