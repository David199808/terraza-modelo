package com.david;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ItemPedidoTest {
  @Test
  void crearItemValidoGuardaPlatoYCantidad() {

    Plato plato = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    ItemPedido item = new ItemPedido(plato, 2);

    assertThat(item.plato()).isEqualTo(plato);
    assertThat(item.cantidad()).isEqualTo(2);
  }

  @Test
  void lanzarErrorConCantidadEnCero() {

    Plato plato = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    assertThatThrownBy(() -> new ItemPedido(plato, 0)).isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("La cantidad debe ser mayor a 0");
  }

  @Test
  void lanzarErrorConPlatoEnNull() {

    assertThatThrownBy(() -> new ItemPedido(null, 1)).isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("El plato es obligatorio");
  }
}
