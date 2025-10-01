/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.museo.domain.model;

import com.mycompany.museo.domain.enums.EspecialidadGuia;
import com.mycompany.museo.domain.enums.Idioma;
import com.mycompany.museo.domain.execptions.GuiaException;
import com.mycompany.museo.domain.valueobjects.GuiaId;
import java.util.List;

/**
 *
 * @author User
 */
public class Guia {
  
    private final GuiaId id;
    private String nombreCompleto;
    private List<Idioma> idiomas;        // idiomas que domina
    private EspecialidadGuia especialidad;
    private String horarioDisponibilidad;

    public Guia(GuiaId id, String nombreCompleto, List<Idioma> idiomas,
                EspecialidadGuia especialidad, String horarioDisponibilidad) {
        if (id == null) throw new GuiaException("El id del guía es obligatorio");
        if (nombreCompleto == null || nombreCompleto.isBlank())
            throw new GuiaException("El nombre del guía no puede estar vacío");
        if (idiomas == null || idiomas.isEmpty())
            throw new GuiaException("El guía debe tener al menos un idioma");
        if (especialidad == null)
            throw new GuiaException("La especialidad es obligatoria");

        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.idiomas = idiomas;
        this.especialidad = especialidad;
        this.horarioDisponibilidad = horarioDisponibilidad;
    }

    // Regla de dominio: agregar idioma
    public void agregarIdioma(Idioma nuevoIdioma) {
        if (nuevoIdioma == null) {
            throw new GuiaException("El idioma no puede ser nulo");
        }
        if (!idiomas.contains(nuevoIdioma)) {
            idiomas.add(nuevoIdioma);
        }
    }

    // Regla de dominio: cambiar disponibilidad
    public void cambiarDisponibilidad(String nuevoHorario) {
        if (nuevoHorario == null || nuevoHorario.isBlank())
            throw new GuiaException("El horario de disponibilidad no puede estar vacío");
        this.horarioDisponibilidad = nuevoHorario;
    }

    // Getters
    public GuiaId getId() { return id; }
    public String getNombreCompleto() { return nombreCompleto; }
    public List<Idioma> getIdiomas() { return idiomas; }
    public EspecialidadGuia getEspecialidad() { return especialidad; }
    public String getHorarioDisponibilidad() { return horarioDisponibilidad; }  
}
