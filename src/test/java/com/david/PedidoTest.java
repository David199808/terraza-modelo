package com.david;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class PedidoTest {

  @Test
  void agregarVariosItemsEnUnaSolaLinea() {
    Pedido pedido = new PedidoRecoger();

    Plato plato = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    pedido.agregar(plato, 2);
    pedido.agregar(plato, 3);

    assertThat(pedido.getItems()).hasSize(1);
    assertThat(pedido.getItems().get(0).cantidad()).isEqualTo(5);
  }

  @Test
  void restarUnoALaCantidadTotal() {
    Pedido pedido = new PedidoRecoger();
    Plato plato = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    pedido.agregar(plato, 5);
    pedido.restar(plato, 1);

    assertThat(pedido.getItems()).hasSize(1);
    assertThat(pedido.getItems().get(0).cantidad()).isEqualTo(4);
  }

  @Test
  void restarUnoConCantidadUno() {
    Pedido pedido = new PedidoRecoger();
    Plato plato = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    pedido.agregar(plato, 1);
    pedido.restar(plato, 1);

    assertThat(pedido.getItems()).hasSize(0);
  }

  @Test
  void lanzarErrorAlRestarConCantidadMenorACero() {
    Pedido pedido = new PedidoRecoger();
    Plato plato = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    pedido.agregar(plato, 5);

    assertThatThrownBy(() -> pedido.restar(plato, -2)).isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("La cantidad debe ser mayor que 0");
  }

  @Test
  void lanzarErrorAlRestarConCantidadIgualACero() {
    Pedido pedido = new PedidoRecoger();
    Plato plato = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    assertThatThrownBy(() -> pedido.restar(plato, 0)).isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("La cantidad debe ser mayor que 0");
  }

  @Test
  void lanzarErrorAlRestarUnPlatoQueNoEsta() {
    Pedido pedido = new PedidoRecoger();
    Plato plato = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);
    Plato plato2 = new Plato(2L, "Hamburguesa",
        new BigDecimal("28000"), "Carne ahumada, salsas de la casa",
        Categoria.HAMBURGUESAS);

    pedido.agregar(plato, 5);

    assertThatThrownBy(() -> pedido.restar(plato2, 1)).isInstanceOf(PlatoNoEncontradoException.class)
        .hasMessageContaining("El plato no está en el pedido");
  }

  @Test
  void lanzarErrorAlRestarMasDeLaCantidad() {
    Pedido pedido = new PedidoRecoger();
    Plato plato = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    pedido.agregar(plato, 5);

    assertThatThrownBy(() -> pedido.restar(plato, 6)).isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("No hay suficientes unidades para restar");
  }

  @Test
  void quitarUnPlatoDeLaListaSinEliminarLosDemas() {
    Pedido pedido = new PedidoRecoger();
    Plato plato = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);
    Plato plato2 = new Plato(2L, "Hamburguesa",
        new BigDecimal("28000"), "Carne ahumada, salsas de la casa",
        Categoria.HAMBURGUESAS);

    pedido.agregar(plato, 5);
    pedido.agregar(plato2, 1);
    pedido.quitar(plato);

    assertThat(pedido.getItems()).hasSize(1);
    assertThat(pedido.getItems().get(0).plato().getId()).isEqualTo(2L);
  }

  @Test
  void lanzarErrorAlQuitarUnPlatoQueNoEstaEnElPedido() {
    Pedido pedido = new PedidoRecoger();
    Plato plato = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);
    Plato plato2 = new Plato(2L, "Hamburguesa",
        new BigDecimal("28000"), "Carne ahumada, salsas de la casa",
        Categoria.HAMBURGUESAS);

    pedido.agregar(plato, 6);

    assertThatThrownBy(() -> pedido.quitar(plato2)).isInstanceOf(PlatoNoEncontradoException.class)
        .hasMessageContaining("El plato no está en el pedido");
  }

  @Test
  void calcularTotalConDiferentesPrecios() {
    Pedido pedido = new PedidoRecoger();
    Plato plato = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    Plato plato2 = new Plato(2L, "Hamburguesa",
        new BigDecimal("28000"), "Carne ahumada, salsas de la casa",
        Categoria.HAMBURGUESAS);

    pedido.agregar(plato, 2);
    pedido.agregar(plato2, 1);

    assertThat(pedido.subtotal()).isEqualByComparingTo("98000");
  }

  @Test
  void pedidoNuevoEmpiezaRecibido() {
    Pedido pedido = new PedidoRecoger();

    assertThat(pedido.getEstado()).isEqualTo(EstadoPedido.RECIBIDO);
  }

  @Test
  void avanzarUnaVezPasaAEnPreparacion() {
    Pedido pedido = new PedidoRecoger();

    pedido.avanzarEstado();

    assertThat(pedido.getEstado()).isEqualTo(EstadoPedido.EN_PREPARACION);
  }

  @Test
  void avanzarDosVecesPasaAEnviado() {
    Pedido pedido = new PedidoRecoger();

    pedido.avanzarEstado();
    pedido.avanzarEstado();

    assertThat(pedido.getEstado()).isEqualTo(EstadoPedido.ENVIADO);
  }

  @Test
  void lanzarErrorAlAvanzarDespuesDeEnviado() {
    Pedido pedido = new PedidoRecoger();

    pedido.avanzarEstado();
    pedido.avanzarEstado();

    assertThatThrownBy(() -> pedido.avanzarEstado()).isInstanceOf(IllegalStateException.class)
        .hasMessageContaining("El pedido ya fue enviado");

    assertThat(pedido.getEstado()).isEqualTo(EstadoPedido.ENVIADO);
  }
}
