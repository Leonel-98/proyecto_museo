
package com.mycompany.museo.domain.model;
import com.mycompany.museo.domain.enums.TipoExhibicion;
import com.mycompany.museo.domain.valueobjects.ExhibicionId;
import com.mycompany.museo.domain.execptions.ExhibicionException;

public class Exhibicion {
private final ExhibicionId id;
    private String nombre;
    private TipoExhibicion tipo;
    private String ubicacion;
    private int maxVisitantes;

    public Exhibicion(ExhibicionId id, String nombre, TipoExhibicion tipo,
                      String ubicacion, int maxVisitantes) {
        if (id == null) throw new ExhibicionException("El id de la exhibición es obligatorio");
        if (nombre == null || nombre.isBlank())
            throw new ExhibicionException("El nombre de la exhibición no puede estar vacío");
        if (tipo == null) throw new ExhibicionException("El tipo de exhibición es obligatorio");
        if (maxVisitantes <= 0)
            throw new ExhibicionException("El número máximo de visitantes debe ser mayor a cero");

        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.ubicacion = ubicacion;
        this.maxVisitantes = maxVisitantes;
    }

    // Regla de dominio: cambiar ubicación
    public void cambiarUbicacion(String nuevaUbicacion) {
        if (nuevaUbicacion == null || nuevaUbicacion.isBlank())
            throw new ExhibicionException("La nueva ubicación no puede estar vacía");
        this.ubicacion = nuevaUbicacion;
    }

    // Getters
    public ExhibicionId getId() { return id; }
    public String getNombre() { return nombre; }
    public TipoExhibicion getTipo() { return tipo; }
    public String getUbicacion() { return ubicacion; }
    public int getMaxVisitantes() { return maxVisitantes; }

}
