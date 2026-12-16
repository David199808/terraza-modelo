package com.david;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class MetodoDePagoTest {

  @Test
  void cadaMetodoDePagoPagaASuManera() {
    BigDecimal total = new BigDecimal("98000");

    MetodoDePago pago = new Efectivo(new BigDecimal("100000"));
    assertThat(pago.pagar(total)).isEqualTo("Devuelta: 2000");

    pago = new Transferencia();
    assertThat(pago.pagar(total)).isEqualTo("Esperando comprobante de Nequi por 98000");
  }

  @Test
  void pagarElTotalConElValorExactoDevuelveCero() {
    BigDecimal total = new BigDecimal("98000");

    MetodoDePago pago = new Efectivo(new BigDecimal("98000"));

    assertThat(pago.pagar(total)).isEqualTo("Devuelta: 0");
  }

  @Test
  void lanzarErrorAlPagarAlLimiteConMenosDelValorDelTotal() {
    BigDecimal total = new BigDecimal("98000");

    assertThatThrownBy(() -> new Efectivo(new BigDecimal("97999")).pagar(total))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("El monto entregado no alcanza para pagar el total");
  }

  @Test
  void lanzarErrorAlPagarConEfectivoNull() {
    assertThatThrownBy(() -> new Efectivo(null)).isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("El monto entregado debe ser mayor que 0");
  }

  @Test
  void lanzarErrorAlPagarConValorCero() {

    assertThatThrownBy(() -> new Efectivo(new BigDecimal(0))).isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("El monto entregado debe ser mayor que 0");
  }
}
