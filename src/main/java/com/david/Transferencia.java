package com.david;

import java.math.BigDecimal;

/**
 * Cuando el dueño revisa el comprobante el pago se confirma.
 */
public class Transferencia implements MetodoDePago {

  @Override
  public String pagar(BigDecimal total) {
    return "Esperando comprobante de Nequi por " + total;
  }

}
