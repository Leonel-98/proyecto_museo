/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package com.mycompany.museo.domain.valueobjects;

/**
 *
 * @author User
 */
public final class EmpleadoId {
    private final String value;

    public EmpleadoId(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("El id del empleado no puede estar vacío");
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
