/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.museo.domain.model;

import com.mycompany.museo.domain.execptions.SouvenirException;
import com.mycompany.museo.domain.valueobjects.SouvenirId;

/**
 *
 * @author User
 */
public class Souvenir {
   
    private final SouvenirId id;
    private String nombre;
    private double precio;
    private int cantidadDisponible;
    private String proveedor;
    private String ubicacionTienda;

    public Souvenir(SouvenirId id, String nombre, double precio, int cantidadDisponible,
                    String proveedor, String ubicacionTienda) {
        if (id == null) throw new SouvenirException("El id del souvenir es obligatorio");
        if (nombre == null || nombre.isBlank())
            throw new SouvenirException("El nombre del souvenir no puede estar vacío");
        if (precio <= 0) throw new SouvenirException("El precio debe ser mayor a cero");
        if (cantidadDisponible < 0) throw new SouvenirException("La cantidad no puede ser negativa");
        if (proveedor == null || proveedor.isBlank())
            throw new SouvenirException("El proveedor es obligatorio");

        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = cantidadDisponible;
        this.proveedor = proveedor;
        this.ubicacionTienda = ubicacionTienda;
    }

    // Regla de dominio: vender unidades
    public void vender(int cantidad) {
        if (cantidad <= 0) throw new SouvenirException("La cantidad a vender debe ser mayor a cero");
        if (cantidad > cantidadDisponible)
            throw new SouvenirException("No hay suficiente inventario para la venta");
        this.cantidadDisponible -= cantidad;
    }

    // Regla de dominio: reabastecer stock
    public void reabastecer(int cantidad) {
        if (cantidad <= 0) throw new SouvenirException("La cantidad a reabastecer debe ser mayor a cero");
        this.cantidadDisponible += cantidad;
    }

    // Getters
    public SouvenirId getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getCantidadDisponible() { return cantidadDisponible; }
    public String getProveedor() { return proveedor; }
    public String getUbicacionTienda() { return ubicacionTienda; }
} 

