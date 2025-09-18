package com.compuwork.hr.controller;

import com.compuwork.hr.view.*;
import javax.swing.*;

public class ControladorPrincipal {

    private VistaPrincipal vista;

    public ControladorPrincipal(VistaPrincipal vista) {
        this.vista = vista;

        vista.getBtnEmpleados().addActionListener(e -> abrirVistaEmpleado());
        vista.getBtnDepartamentos().addActionListener(e -> abrirVistaDepartamento());
        vista.getBtnReportes().addActionListener(e -> abrirVistaReporte());
        vista.getBtnSalir().addActionListener(e -> System.exit(0));
    }

    private void abrirVistaEmpleado() {
        VistaEmpleado dialogo = new VistaEmpleado(vista);
        // ¡Esta línea es CRUCIAL! Conecta el controlador de empleados.
        new EmpleadoController(dialogo);
        dialogo.setVisible(true);
    }

    private void abrirVistaDepartamento() {
        VistaDepartamento dialogo = new VistaDepartamento(vista);
        // ¡Esta línea es CRUCIAL! Conecta el controlador de departamentos.
        new DepartamentoController(dialogo);
        dialogo.setVisible(true);
    }

    private void abrirVistaReporte() {
        VistaReporte dialogo = new VistaReporte(vista);
        // ¡Esta línea es la que faltaba! Conecta el controlador de reportes.
        new ReporteController(dialogo);
        dialogo.setVisible(true);
    }
}
