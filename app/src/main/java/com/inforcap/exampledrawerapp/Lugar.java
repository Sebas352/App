package com.inforcap.exampledrawerapp;

public class Lugar {

    private String nombre;
    private String ciudad;
    private String descripcion;
    private int imagenResId;
    private double latitud;
    private double longitud;

    public Lugar(String nombre, String ciudad, String descripcion,
                 int imagenResId, double latitud, double longitud) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.descripcion = descripcion;
        this.imagenResId = imagenResId;
        this.latitud = latitud;
        this.longitud = longitud;
    }

    public String getNombre() { return nombre; }
    public String getCiudad() { return ciudad; }
    public String getDescripcion() { return descripcion; }
    public int getImagenResId() { return imagenResId; }
    public double getLatitud() { return latitud; }
    public double getLongitud() { return longitud; }
}
