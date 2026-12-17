package com.david;

import java.math.BigDecimal;

/**
 * Calcula la devuelta y el montoEntregado llega en el constructor
 * ya que solo el efectivo lo necesita.
 */
public class Efectivo implements MetodoDePago {

  private BigDecimal montoEntregado;

  public Efectivo(BigDecimal montoEntregado) {
    if (montoEntregado == null || montoEntregado.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException("El monto entregado debe ser mayor que 0");
    }
    this.montoEntregado = montoEntregado;
  }

  @Override
  public String pagar(BigDecimal total) {
    if (montoEntregado.compareTo(total) < 0) {
      throw new IllegalArgumentException("El monto entregado no alcanza para pagar el total");
    }
    BigDecimal devuelta = montoEntregado.subtract(total);
    return "Devuelta: " + devuelta;
  }
}
