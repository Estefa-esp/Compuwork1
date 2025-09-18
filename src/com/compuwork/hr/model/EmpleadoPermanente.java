package com.compuwork.hr.model;

public class EmpleadoPermanente extends Empleado {

    private double bonificacionAnual;

    public EmpleadoPermanente(int id, String nombre, double salario, double bonificacionAnual) {
        super(id, nombre, salario);
        this.bonificacionAnual = bonificacionAnual;
    }

    // Método para obtener la bonificación anual
    public double getBonificacionAnual() {
        return bonificacionAnual;
    }

    // Método para establecer la bonificación anual
    public void setBonificacionAnual(double bonificacionAnual) {
        this.bonificacionAnual = bonificacionAnual;
    }

    @Override
    public String generarReporte() {
        return "Empleado Permanente: " + getNombre() + " | Salario: " + getSalario() + " | Bonificación: " + bonificacionAnual;
    }
}
