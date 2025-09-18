package com.compuwork.hr.util;

import com.compuwork.hr.excepcion.AppExcepcion;

public class Validador {

    public static void validarSalario(double salario) throws AppExcepcion {
        if (salario <= 0) {
            throw new AppExcepcion("El salario debe ser mayor a 0.");
        }
    }

    public static void validarNombre(String nombre) throws AppExcepcion {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new AppExcepcion("El nombre no puede estar vacío.");
        }
    }
}
