package com.david;

import java.math.BigDecimal;

/**
 * Un plato de la carta que se protege solo para que no se pueda crear con datos
 * inválidos.
 */
public class Plato {

  // Long y no int: porque así lo manejará la base de datos en Spring Boot.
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

  /**
   * Cambia el precio del plato. Es el único dato que se puede
   * modificar después de crearlo.
   * 
   * @param precio el nuevo precio, mayor que 0.
   * @throws IllegalArgumentException si el precio es null, cero o negativo
   */
  public void setPrecio(BigDecimal precio) {
    validarPrecio(precio);
    this.precio = precio;
  }

  // La regla vive en un solo lugar porque la utilizan el constructor y el setter.
  private void validarPrecio(BigDecimal precio) {
    if (precio == null || precio.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException("El precio del plato debe ser mayor a 0");
    }
  }
}
