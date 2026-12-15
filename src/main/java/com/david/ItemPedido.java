package com.david;

public record ItemPedido(Plato plato, int cantidad) {
  public ItemPedido {
    if (cantidad <= 0) {
      throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
    }
    if (plato == null) {
      throw new IllegalArgumentException("El plato es obligatorio");
    }
  }
}