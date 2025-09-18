package com.compuwork.hr.controller;

import com.compuwork.hr.db.MemoriaDB;
import com.compuwork.hr.model.*;
import com.compuwork.hr.view.VistaReporte;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ReporteController {

    private VistaReporte vista;

    public ReporteController(VistaReporte vista) {
        this.vista = vista;
        this.vista.getBtnGenerar().addActionListener(e -> generarReporte());
        this.vista.addTipoReporteListener(e -> actualizarMenus());
        llenarCombos();
        actualizarMenus();
    }

    private void generarReporte() {
        String tipo = (String) vista.getCboTipoReporte().getSelectedItem();
        DefaultTableModel modelo = vista.getModeloTabla();
        modelo.setRowCount(0); // Limpia la tabla

        if ("Individual".equals(tipo)) {
            Empleado emp = (Empleado) vista.getCboEmpleados().getSelectedItem();
            if (emp != null) {
                Object[] fila = {
                    emp.getId(),
                    emp.getNombre(),
                    emp.getSalario(),
                    emp.getClass().getSimpleName().replace("Empleado", ""),
                    emp.getDepartamento() != null ? emp.getDepartamento().getNombre() : "Sin asignar",
                    getDetalle(emp)
                };
                modelo.addRow(fila);
            }
        } else { // Por Departamento
            Departamento dep = (Departamento) vista.getCboDepartamentos().getSelectedItem();
            if (dep != null) {
                for (Empleado e : dep.getEmpleados()) {
                    Object[] fila = {
                        e.getId(),
                        e.getNombre(),
                        e.getSalario(),
                        e.getClass().getSimpleName().replace("Empleado", ""),
                        dep.getNombre(),
                        getDetalle(e)
                    };
                    modelo.addRow(fila);
                }
            }
        }
    }

    private String getDetalle(Empleado e) {
        if (e instanceof EmpleadoPermanente) {
            return "Bonif: " + ((EmpleadoPermanente) e).getBonificacionAnual();
        } else if (e instanceof EmpleadoTemporal) {
            return "Meses: " + ((EmpleadoTemporal) e).getMesesContrato();
        }
        return "";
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

    private void actualizarMenus() {
        String tipo = (String) vista.getCboTipoReporte().getSelectedItem();
        if ("Individual".equals(tipo)) {
            vista.getCboEmpleados().setEnabled(true);
            vista.getCboDepartamentos().setEnabled(false);
            vista.getCboDepartamentos().setSelectedItem(null);
        } else { // Por Departamento
            vista.getCboEmpleados().setEnabled(false);
            vista.getCboEmpleados().setSelectedItem(null);
            vista.getCboDepartamentos().setEnabled(true);
        }
    }
}
