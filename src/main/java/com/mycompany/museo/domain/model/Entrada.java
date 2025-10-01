/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.museo.domain.model;

import com.mycompany.museo.domain.enums.EstadoEntrada;
import com.mycompany.museo.domain.enums.TipoEntrada;
import com.mycompany.museo.domain.execptions.EntradaException;
import com.mycompany.museo.domain.valueobjects.EntradaId;
import java.time.LocalDateTime;



/**
 *
 * @author User
 */
public class Entrada {
   
    private final EntradaId id;
    private TipoEntrada tipo;
    private LocalDateTime fechaHoraVisita;
    private String metodoCompra; // en línea, taquilla, agencia
    private EstadoEntrada estado;

    public Entrada(EntradaId id, TipoEntrada tipo, LocalDateTime fechaHoraVisita,
                   String metodoCompra, EstadoEntrada estado) {
        if (id == null) throw new EntradaException("El id de la entrada es obligatorio");
        if (tipo == null) throw new EntradaException("El tipo de entrada es obligatorio");
        if (fechaHoraVisita == null) throw new EntradaException("La fecha de visita es obligatoria");
        if (metodoCompra == null || metodoCompra.isBlank())
            throw new EntradaException("El método de compra no puede estar vacío");
        if (estado == null) throw new EntradaException("El estado de la entrada es obligatorio");

        this.id = id;
        this.tipo = tipo;
        this.fechaHoraVisita = fechaHoraVisita;
        this.metodoCompra = metodoCompra;
        this.estado = estado;
    }

    // Regla de dominio: marcar entrada como usada
    public void marcarComoUsada() {
        if (estado == EstadoEntrada.USADA) {
            throw new EntradaException("La entrada ya fue usada");
        }
        this.estado = EstadoEntrada.USADA;
    }

    // Regla de dominio: cancelar entrada
    public void cancelar() {
        if (estado == EstadoEntrada.CANCELADA) {
            throw new EntradaException("La entrada ya está cancelada");
        }
        this.estado = EstadoEntrada.CANCELADA;
    }

    // Getters
    public EntradaId getId() { return id; }
    public TipoEntrada getTipo() { return tipo; }
    public LocalDateTime getFechaHoraVisita() { return fechaHoraVisita; }
    public String getMetodoCompra() { return metodoCompra; }
    public EstadoEntrada getEstado() { return estado; }
    
}
 

