package com.compuwork.hr.model;

public class EmpleadoTemporal extends Empleado {

    private int mesesContrato;

    public EmpleadoTemporal(int id, String nombre, double salario, int mesesContrato) {
        super(id, nombre, salario);
        this.mesesContrato = mesesContrato;
    }

    // Método para obtener los meses de contrato
    public int getMesesContrato() {
        return mesesContrato;
    }

    // Método para establecer los meses de contrato
    public void setMesesContrato(int mesesContrato) {
        this.mesesContrato = mesesContrato;
    }

    @Override
    public String generarReporte() {
        return "Empleado Temporal: " + getNombre() + " | Salario: " + getSalario() + " | Meses: " + mesesContrato;
    }
}
