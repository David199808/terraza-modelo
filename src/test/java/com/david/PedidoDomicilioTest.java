package com.david;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class PedidoDomicilioTest {

  @Test
  void totalDelDomicilioSumaElEnvio() {
    Pedido pedido = new PedidoDomicilio("Calle 5 # 3-20, Pitalito", new BigDecimal("5000"));
    Plato brocheta = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    pedido.agregar(brocheta, 2);

    assertThat(pedido.subtotal()).isEqualByComparingTo("70000");
    assertThat(pedido.total()).isEqualByComparingTo("75000");
  }

  @Test
  void totalSinCostoDeEnvio() {
    Pedido pedido = new PedidoDomicilio("Calle 5 # 3-20, Pitalito", new BigDecimal("0"));

    Plato brocheta = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    pedido.agregar(brocheta, 2);

    assertThat(pedido.subtotal()).isEqualByComparingTo("70000");
    assertThat(pedido.total()).isEqualByComparingTo("70000");
  }

  @Test
  void lanzarErrorConEnvioNegativo() {

    assertThatThrownBy(() -> new PedidoDomicilio("Calle 5 # 3-20, Pitalito", new BigDecimal("-1")))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("El costo del envío es obligatorio y no puede ser negativo");
  }

  @Test
  void lanzarErrorCostoDeEnvioNull() {
    assertThatThrownBy(() -> new PedidoDomicilio("Calle 5 # 3-20, Pitalito", null))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("El costo del envío es obligatorio y no puede ser negativo");
  }

  @Test
  void lanzarErrorConDireccionVacia() {

    assertThatThrownBy(() -> new PedidoDomicilio("    ", new BigDecimal("5000")))
        .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("La dirección no puede estar vacía");
  }

  @Test
  void lanzarErrorConDireccionNull() {

    assertThatThrownBy(() -> new PedidoDomicilio(null, new BigDecimal("5000")))
        .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("La dirección no puede estar vacía");
  }
}
