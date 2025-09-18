package com.compuwork.hr.model;

import com.compuwork.hr.excepcion.AppExcepcion;
import java.util.*;

public class Departamento {

    private int id;
    private String nombre;
    private List<Empleado> empleados = new ArrayList<>();

    public Departamento(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void agregarEmpleado(Empleado empleado) throws AppExcepcion {
        // Validación para evitar duplicados
        if (empleados.contains(empleado)) {
            throw new AppExcepcion("El empleado ya está asignado a este departamento.");
        }

        // CORRECCIÓN: Si el empleado ya pertenece a otro departamento, lo eliminamos de allí.
        if (empleado.getDepartamento() != null && empleado.getDepartamento() != this) {
            empleado.getDepartamento().eliminarEmpleado(empleado);
        }

        empleados.add(empleado);
        empleado.setDepartamento(this);
    }

    public void eliminarEmpleado(Empleado empleado) {
        empleados.remove(empleado);
        empleado.setDepartamento(null);
    }

    public List<Empleado> getEmpleados() {
        return empleados;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String generarReporte() {
        StringBuilder sb = new StringBuilder();
        sb.append("Departamento: ").append(nombre).append("\n");
        sb.append("--- Empleados ---\n");
        if (empleados.isEmpty()) {
            sb.append("No hay empleados asignados a este departamento.\n");
        } else {
            for (Empleado e : empleados) {
                sb.append(e.generarReporte()).append("\n");
            }
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return nombre;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Departamento other = (Departamento) obj;
        return Objects.equals(this.nombre, other.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}
