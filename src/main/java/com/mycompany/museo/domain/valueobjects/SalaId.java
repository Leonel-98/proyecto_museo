/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.museo.domain.valueobjects;

/**
 *
 * @author User
 */
public class SalaId {
       private final String value;

    public SalaId(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("El id de la sala no puede estar vacío");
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
        if (!(o instanceof SalaId)) return false;
        SalaId salaId = (SalaId) o;
        return value.equals(salaId.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}
