/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.museo.domain.valueobjects;

/**
 *
 * @author User
 */
public final class Telefono {
    private final String value;

    public Telefono(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("El teléfono no puede estar vacío");
        }
        if (!value.matches("\\d{7,15}")) { // entre 7 y 15 dígitos
            throw new IllegalArgumentException("Formato de teléfono inválido");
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
        if (!(o instanceof Telefono)) return false;
        Telefono telefono = (Telefono) o;
        return value.equals(telefono.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}
