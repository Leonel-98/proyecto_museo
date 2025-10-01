/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.museo.domain.valueobjects;

/**
 *
 * @author User
 */
public final class SouvenirId {
    private final String value;

    public SouvenirId(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("El id del souvenir no puede estar vacío");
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
        if (!(o instanceof SouvenirId)) return false;
        SouvenirId souvenirId = (SouvenirId) o;
        return value.equals(souvenirId.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}
