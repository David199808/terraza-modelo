package com.david;

import java.math.BigDecimal;

/**
 * No se cobra entrega porque el cliente recoge en el local.
 */
public class PedidoRecoger extends Pedido {
  @Override
  public BigDecimal costoEntrega() {
    return BigDecimal.ZERO;
  }
}
