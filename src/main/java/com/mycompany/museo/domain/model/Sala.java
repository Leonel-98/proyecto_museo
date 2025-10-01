/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.museo.domain.model;
import com.mycompany.museo.domain.enums.EstadoSala;
import com.mycompany.museo.domain.execptions.SalaException;
import com.mycompany.museo.domain.valueobjects.SalaId;

/**
 *
 * @author User
 */
public class Sala {
    
    private final SalaId id;
    private String nombre;
    private int capacidadMaxima;
    private String tipo; // ejemplo: interactiva, galería, arqueología
    private EstadoSala estado;

    public Sala(SalaId id, String nombre, int capacidadMaxima, String tipo, EstadoSala estado) {
        if (id == null) throw new SalaException("El id de la sala es obligatorio");
        if (nombre == null || nombre.isBlank())
            throw new SalaException("El nombre de la sala no puede estar vacío");
        if (capacidadMaxima <= 0)
            throw new SalaException("La capacidad de la sala debe ser mayor a cero");
        if (estado == null)
            throw new SalaException("El estado de la sala es obligatorio");

        this.id = id;
        this.nombre = nombre;
        this.capacidadMaxima = capacidadMaxima;
        this.tipo = tipo;
        this.estado = estado;
    }

    // Regla de dominio: cambiar estado
    public void cambiarEstado(EstadoSala nuevoEstado) {
        if (nuevoEstado == null)
            throw new SalaException("El nuevo estado no puede ser nulo");
        this.estado = nuevoEstado;
    }

    // Getters
    public SalaId getId() { return id; }
    public String getNombre() { return nombre; }
    public int getCapacidadMaxima() { return capacidadMaxima; }
    public String getTipo() { return tipo; }
    public EstadoSala getEstado() { return estado; }
    
}
