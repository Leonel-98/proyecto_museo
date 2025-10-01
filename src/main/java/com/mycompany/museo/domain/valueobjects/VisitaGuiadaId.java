/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.museo.domain.valueobjects;

/**
 *
 * @author User
 */
public final class VisitaGuiadaId {
    private final String value;

    public VisitaGuiadaId(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("El id de la visita guiada no puede estar vacío");
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }
    }