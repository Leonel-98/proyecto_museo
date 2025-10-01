/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.museo.domain.valueobjects;

/**
 *
 * @author User
 */
public class EntradaId {
   private final String value;

    public EntradaId(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("El id de la entrada no puede estar vacío");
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
        if (!(o instanceof EntradaId)) return false;
        EntradaId entradaId = (EntradaId) o;
        return value.equals(entradaId.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}

