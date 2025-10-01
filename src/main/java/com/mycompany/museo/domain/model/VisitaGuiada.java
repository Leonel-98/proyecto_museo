/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.museo.domain.model;

import com.mycompany.museo.domain.execptions.VisitaGuiadaException;
import com.mycompany.museo.domain.valueobjects.VisitaGuiadaId;
import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author User
 */
public class VisitaGuiada {
    private final VisitaGuiadaId id;
    private Exhibicion exhibicion;
    private List<Sala> salasVisitadas;
    private Guia guiaAsignado;
    private int maxVisitantes;
    private LocalDateTime fechaHora;
    private int duracionMinutos; // duración estimada

    public VisitaGuiada(VisitaGuiadaId id, Exhibicion exhibicion, List<Sala> salasVisitadas,
                        Guia guiaAsignado, int maxVisitantes,
                        LocalDateTime fechaHora, int duracionMinutos) {
        if (id == null) throw new VisitaGuiadaException("El id de la visita guiada es obligatorio");
        if (exhibicion == null) throw new VisitaGuiadaException("La exhibición es obligatoria");
        if (salasVisitadas == null || salasVisitadas.isEmpty())
            throw new VisitaGuiadaException("Debe haber al menos una sala asignada");
        if (guiaAsignado == null) throw new VisitaGuiadaException("Debe asignarse un guía");
        if (maxVisitantes <= 0) throw new VisitaGuiadaException("El número máximo de visitantes debe ser mayor a cero");
        if (fechaHora == null) throw new VisitaGuiadaException("La fecha y hora son obligatorias");
        if (duracionMinutos <= 0) throw new VisitaGuiadaException("La duración debe ser mayor a cero");

        this.id = id;
        this.exhibicion = exhibicion;
        this.salasVisitadas = salasVisitadas;
        this.guiaAsignado = guiaAsignado;
        this.maxVisitantes = maxVisitantes;
        this.fechaHora = fechaHora;
        this.duracionMinutos = duracionMinutos;
    }

    // Regla de dominio: cambiar guía asignado
    public void cambiarGuia(Guia nuevoGuia) {
        if (nuevoGuia == null) throw new VisitaGuiadaException("El nuevo guía no puede ser nulo");
        this.guiaAsignado = nuevoGuia;
    }

    // Regla de dominio: cambiar salas
    public void cambiarSalas(List<Sala> nuevasSalas) {
        if (nuevasSalas == null || nuevasSalas.isEmpty())
            throw new VisitaGuiadaException("Debe asignarse al menos una sala");
        this.salasVisitadas = nuevasSalas;
    }

    // Getters
    public VisitaGuiadaId getId() { return id; }
    public Exhibicion getExhibicion() { return exhibicion; }
    public List<Sala> getSalasVisitadas() { return salasVisitadas; }
    public Guia getGuiaAsignado() { return guiaAsignado; }
    public int getMaxVisitantes() { return maxVisitantes; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public int getDuracionMinutos() { return duracionMinutos; }
}
