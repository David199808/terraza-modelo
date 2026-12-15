package com.david;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class PedidoTest {

  @Test
  void agregarVariosItemsEnUnaSolaLinea() {
    Pedido pedido = new Pedido();

    Plato plato = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    pedido.agregar(plato, 2);
    pedido.agregar(plato, 3);

    assertThat(pedido.getItems()).hasSize(1);
    assertThat(pedido.getItems().get(0).cantidad()).isEqualTo(5);
  }

  @Test
  void calcularTotalConDiferentesPrecios() {
    Pedido pedido = new Pedido();

    Plato plato = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    Plato plato2 = new Plato(2L, "Hamburguesa",
        new BigDecimal("28000"), "Carne ahumada, salsas de la casa",
        Categoria.HAMBURGUESAS);

    pedido.agregar(plato, 2);
    pedido.agregar(plato2, 1);

    assertThat(pedido.total()).isEqualByComparingTo("98000");
  }
}
