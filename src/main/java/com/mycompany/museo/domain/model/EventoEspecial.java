/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.museo.domain.model;

import com.mycompany.museo.domain.enums.TipoEvento;
import com.mycompany.museo.domain.execptions.EventoEspecialException;
import com.mycompany.museo.domain.valueobjects.EventoEspecialId;
import java.time.LocalDateTime;

/**
 *
 * @author User
 */
public class EventoEspecial {
 
    private final EventoEspecialId id;
    private String nombre;
    private TipoEvento tipo;
    private LocalDateTime fechaHora;
    private String ubicacion;
    private int capacidadMaxima;
    private int asistentesRegistrados;

    public EventoEspecial(EventoEspecialId id, String nombre, TipoEvento tipo,
                          LocalDateTime fechaHora, String ubicacion, int capacidadMaxima) {
        if (id == null) throw new EventoEspecialException("El id del evento es obligatorio");
        if (nombre == null || nombre.isBlank())
            throw new EventoEspecialException("El nombre del evento no puede estar vacío");
        if (tipo == null) throw new EventoEspecialException("El tipo de evento es obligatorio");
        if (fechaHora == null) throw new EventoEspecialException("La fecha y hora son obligatorias");
        if (ubicacion == null || ubicacion.isBlank())
            throw new EventoEspecialException("La ubicación es obligatoria");
        if (capacidadMaxima <= 0)
            throw new EventoEspecialException("La capacidad debe ser mayor a cero");

        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.fechaHora = fechaHora;
        this.ubicacion = ubicacion;
        this.capacidadMaxima = capacidadMaxima;
        this.asistentesRegistrados = 0;
    }

    // Regla de dominio: registrar asistente
    public void registrarAsistente() {
        if (asistentesRegistrados >= capacidadMaxima) {
            throw new EventoEspecialException("El evento ya alcanzó su capacidad máxima");
        }
        asistentesRegistrados++;
    }

    // Regla de dominio: cancelar asistencia
    public void cancelarAsistencia() {
        if (asistentesRegistrados <= 0) {
            throw new EventoEspecialException("No hay asistentes para cancelar");
        }
        asistentesRegistrados--;
    }

    // Getters
    public EventoEspecialId getId() { return id; }
    public String getNombre() { return nombre; }
    public TipoEvento getTipo() { return tipo; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public String getUbicacion() { return ubicacion; }
    public int getCapacidadMaxima() { return capacidadMaxima; }
    public int getAsistentesRegistrados() { return asistentesRegistrados; }
}
   

