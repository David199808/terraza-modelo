package com.david;

import java.math.BigDecimal;

public class Transferencia implements MetodoDePago {

  @Override

  public String pagar(BigDecimal total) {
    return "Esperando comprobante de Nequi por " + total;
  }

}
