package com.david;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Es abstracto, tiene lo común a todo pedido, cada hijo dice cuánto cobra de
 * entrega.
 * Nadie crea un "pedido" a secas.
 */
public abstract class Pedido {

  private List<ItemPedido> items = new ArrayList<>();
  private EstadoPedido estado = EstadoPedido.RECIBIDO;

  /**
   * Si el plato ya está se suma en la misma línea en vez de crear otra.
   * 
   * @param plato    el plato que se agrega.
   * @param cantidad cuántas unidades, mayor que 0.
   */
  public void agregar(Plato plato, int cantidad) {
    Optional<ItemPedido> existente = buscarItem(plato);
    if (existente.isPresent()) {
      ItemPedido viejo = existente.get();
      items.remove(viejo);
      items.add(new ItemPedido(plato, viejo.cantidad() + cantidad));
    } else {
      items.add(new ItemPedido(plato, cantidad));
    }
  }

  /**
   * Resta unidades de un plato. Si se resta todo, la línea desaparece.
   * 
   * @param plato    el plato que se resta.
   * @param cantidad cuántas unidades, mayor que 0.
   * 
   * @throws IllegalArgumentException si la cantidad no es mayor que 0,
   *                                  si el plato no está en el pedido o si no hay
   *                                  suficientes unidades
   */
  public void restar(Plato plato, int cantidad) {
    if (cantidad <= 0) {
      throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
    }
    ItemPedido existente = buscarItem(plato)
        .orElseThrow(() -> new PlatoNoEncontradoException("El plato no está en el pedido"));
    if (existente.cantidad() < cantidad) {
      throw new IllegalArgumentException("No hay suficientes unidades para restar");
    } else if (existente.cantidad() == cantidad) {
      items.remove(existente);
    } else {
      items.remove(existente);
      items.add(new ItemPedido(plato, existente.cantidad() - cantidad));
    }
  }

  public void quitar(Plato plato) {
    ItemPedido existente = buscarItem(plato)
        .orElseThrow(() -> new PlatoNoEncontradoException("El plato no está en el pedido"));
    items.remove(existente);
  }

  public BigDecimal subtotal() {
    BigDecimal total = BigDecimal.ZERO;
    for (ItemPedido item : items) {
      BigDecimal precio = item.plato().getPrecio();
      BigDecimal cantidad = BigDecimal.valueOf(item.cantidad());
      total = total.add(precio.multiply(cantidad));
    }
    return total;
  }

  /**
   * Cada tipo de pedido lo responde a su manera.
   */
  public abstract BigDecimal costoEntrega();

  public BigDecimal total() {
    return subtotal().add(costoEntrega());
  }

  /**
   * Solo puede avanzar al siguiente estado en orden.
   * 
   * @throws IllegalStateException "si el pedido ya fue enviado"
   */
  public void avanzarEstado() {
    estado = switch (estado) {
      case RECIBIDO -> EstadoPedido.EN_PREPARACION;
      case EN_PREPARACION -> EstadoPedido.ENVIADO;
      case ENVIADO -> throw new IllegalStateException("El pedido ya fue enviado");
    };
  }

  public EstadoPedido getEstado() {
    return estado;
  }

  // Devuelve una copia para que nadie agregue ítems desde afuera
  // y se salte las reglas
  public List<ItemPedido> getItems() {
    return List.copyOf(items);
  }

  // Se compara por el id porque Plato no tiene su propio equals.
  private Optional<ItemPedido> buscarItem(Plato plato) {
    return items.stream().filter(i -> i.plato().getId().equals(plato.getId()))
        .findFirst();
  }
}
