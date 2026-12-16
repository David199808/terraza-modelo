package com.david;

import java.math.BigDecimal;

public class PedidoRecoger extends Pedido {
  @Override

  public BigDecimal costoEntrega() {
    return BigDecimal.ZERO;
  }
}
