package com.david;

/**
 * Una línea del pedido, un plato y su cantidad.
 * Es un record porque no se puede modificar, así que para cambiar la cantidad
 * el pedido lo reemplaza, y las validaciones vuelven a correr.
 */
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