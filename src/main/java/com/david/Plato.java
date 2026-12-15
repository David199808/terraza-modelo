package com.david;

import java.math.BigDecimal;

public class Plato {

    private Long id;
    private String nombre;
    private BigDecimal precio;
    private String descripcion;
    private Categoria categoria;

    public Plato(Long id, String nombre, BigDecimal precio, String descripcion, Categoria categoria) {
        validarPrecio(precio);
        if (categoria == null) {
            throw new IllegalArgumentException("La categoría del plato es obligatoria");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del plato no puede estar vacío");
        }
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
        this.categoria = categoria;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setPrecio(BigDecimal precio) {
        validarPrecio(precio);
        this.precio = precio;
    }

    private void validarPrecio(BigDecimal precio) {
        if (precio == null || precio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio del plato debe ser mayor a 0");
        }
    }
}
