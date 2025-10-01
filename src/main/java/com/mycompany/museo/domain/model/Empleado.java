/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.museo.domain.model;

import com.mycompany.museo.domain.enums.CargoEmpleado;
import com.mycompany.museo.domain.execptions.EmpleadoException;
import com.mycompany.museo.domain.valueobjects.CorreoElectronico;
import com.mycompany.museo.domain.valueobjects.EmpleadoId;
import com.mycompany.museo.domain.valueobjects.Telefono;

/**
 *
 * @author User
 */
public class Empleado {
    private final EmpleadoId id;
    private String nombreCompleto;
    private CargoEmpleado cargo;
    private Telefono telefono;
    private CorreoElectronico correo;

    public Empleado(EmpleadoId id, String nombreCompleto, CargoEmpleado cargo,
                    Telefono telefono, CorreoElectronico correo) {
        if (nombreCompleto == null || nombreCompleto.isBlank())
            throw new EmpleadoException("El nombre del empleado no puede estar vacío");
        if (cargo == null)
            throw new EmpleadoException("El cargo del empleado es obligatorio");

        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.cargo = cargo;
        this.telefono = telefono;
        this.correo = correo;
    }

    // Regla de dominio: cambiar cargo
    public void cambiarCargo(CargoEmpleado nuevoCargo) {
        if (nuevoCargo == null)
            throw new EmpleadoException("El nuevo cargo no puede ser nulo");
        this.cargo = nuevoCargo;
    }

    // Getters
    public EmpleadoId getId() { return id; }
    public String getNombreCompleto() { return nombreCompleto; }
    public CargoEmpleado getCargo() { return cargo; }
    public Telefono getTelefono() { return telefono; }
    public CorreoElectronico getCorreo() { return correo; }
}
