/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.museo.domain.valueobjects;

/**
 *
 * @author User
 */
public class GuiaId {
    private final String value;

    public GuiaId(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("El id del guía no puede estar vacío");
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GuiaId)) return false;
        GuiaId guiaId = (GuiaId) o;
        return value.equals(guiaId.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}
