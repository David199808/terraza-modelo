package com.david;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Pedido {

  private List<ItemPedido> items = new ArrayList<>();
  private EstadoPedido estado = EstadoPedido.RECIBIDO;

  public void agregar(Plato plato, int cantidad) {

    Optional<ItemPedido> existentes = items.stream().filter(i -> i.plato().getId().equals(plato.getId()))
        .findFirst();

    if (existentes.isPresent()) {
      ItemPedido viejo = existentes.get();
      items.remove(viejo);
      items.add(new ItemPedido(plato, viejo.cantidad() + cantidad));
    } else {
      items.add(new ItemPedido(plato, cantidad));
    }
  }

  public BigDecimal total() {
    BigDecimal total = BigDecimal.ZERO;

    for (ItemPedido item : items) {
      BigDecimal precio = item.plato().getPrecio();
      BigDecimal cantidad = BigDecimal.valueOf(item.cantidad());
      total = total.add(precio.multiply(cantidad));
    }
    return total;
  }

  public List<ItemPedido> getItems() {
    return List.copyOf(items);
  }
}
