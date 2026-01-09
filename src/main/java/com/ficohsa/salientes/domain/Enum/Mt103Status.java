package com.ficohsa.salientes.domain.Enum;

public enum Mt103Status {
    PENDING("Pendiente"),
    PROCESSED("Enviado"),
    REJECTED("Rechazado");

    private final String descripcion;

    Mt103Status(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
