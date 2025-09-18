package com.compuwork.hr.db;

import com.compuwork.hr.model.*;
import java.util.*;

public class MemoriaDB {

    public static List<Empleado> empleados = new ArrayList<>();
    public static List<Departamento> departamentos = new ArrayList<>();
    private static int idEmp = 1;
    private static int idDep = 1;

    public static int nuevoIdEmpleado() {
        return idEmp++;
    }

    public static int nuevoIdDepartamento() {
        return idDep++;
    }

    // Método agregado para re-indexar los IDs de los empleados
    private static void reindexarEmpleados() {
        int nuevoId = 1;
        for (Empleado e : empleados) {
            e.setId(nuevoId++);
        }
        idEmp = nuevoId;
    }

    // Método para buscar un empleado por su ID
    public static Empleado buscarEmpleadoPorId(int id) {
        for (Empleado e : empleados) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    // Método para buscar un empleado por su nombre
    public static Empleado buscarEmpleadoPorNombre(String nombre) {
        for (Empleado e : empleados) {
            if (e.getNombre().equalsIgnoreCase(nombre.trim())) {
                return e;
            }
        }
        return null;
    }

    // Método agregado: buscar un departamento por su ID
    public static Departamento buscarDepartamentoPorId(int id) {
        for (Departamento d : departamentos) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }

    // Método para buscar departamento por nombre
    public static Departamento buscarDepartamentoPorNombre(String nombre) {
        for (Departamento d : departamentos) {
            if (d.getNombre().equalsIgnoreCase(nombre.trim())) {
                return d;
            }
        }
        return null;
    }

    // Método para eliminar un empleado
    public static void eliminarEmpleado(Empleado emp) {
        if (emp.getDepartamento() != null) {
            emp.getDepartamento().eliminarEmpleado(emp);
        }
        empleados.remove(emp);
        reindexarEmpleados(); // ¡Aquí se llama al método para corregir los IDs!
    }

    // Método para eliminar un departamento
    public static void eliminarDepartamento(Departamento dep) {
        for (Empleado e : dep.getEmpleados()) {
            e.setDepartamento(null);
        }
        departamentos.remove(dep);
    }
}
