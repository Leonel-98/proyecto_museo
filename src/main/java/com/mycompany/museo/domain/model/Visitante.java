/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.museo.domain.model;

import com.mycompany.museo.domain.enums.TipoMembresia;
import com.mycompany.museo.domain.execptions.VisitanteException;
import com.mycompany.museo.domain.valueobjects.CorreoElectronico;
import com.mycompany.museo.domain.valueobjects.Telefono;
import com.mycompany.museo.domain.valueobjects.VisitanteId;

/**
 *
 * @author User
 */
public class Visitante {
  private final VisitanteId id;
    private String nombreCompleto;
    private String documentoIdentidad; // DNI/NIF/Cédula
    private Telefono telefono;
    private CorreoElectronico correo;
    private TipoMembresia membresia;

    public Visitante(VisitanteId id, String nombreCompleto, String documentoIdentidad,
                     Telefono telefono, CorreoElectronico correo, TipoMembresia membresia) {
        if (id == null) throw new VisitanteException("El id del visitante es obligatorio");
        if (nombreCompleto == null || nombreCompleto.isBlank())
            throw new VisitanteException("El nombre del visitante no puede estar vacío");
        if (documentoIdentidad == null || documentoIdentidad.isBlank())
            throw new VisitanteException("El documento de identidad es obligatorio");

        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.documentoIdentidad = documentoIdentidad;
        this.telefono = telefono;
        this.correo = correo;
        this.membresia = membresia;
    }

    // Regla de dominio: activar membresía
    public void activarMembresia(TipoMembresia nuevaMembresia) {
        if (nuevaMembresia == null) {
            throw new VisitanteException("La membresía no puede ser nula");
        }
        this.membresia = nuevaMembresia;
    }

    // Regla de dominio: quitar membresía
    public void cancelarMembresia() {
        this.membresia = TipoMembresia.NINGUNA;
    }

    // Getters
    public VisitanteId getId() { return id; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getDocumentoIdentidad() { return documentoIdentidad; }
    public Telefono getTelefono() { return telefono; }
    public CorreoElectronico getCorreo() { return correo; }
    public TipoMembresia getMembresia() { return membresia; }
}  

