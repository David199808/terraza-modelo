package com.david;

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

  public List<ItemPedido> getItems() {
    return List.copyOf(items);
  }
}
