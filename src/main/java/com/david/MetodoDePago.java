package com.david;

import java.math.BigDecimal;

/**
 * Es el contrato de toda forma de pago, agregar una nueva, como tarjeta, no
 * obliga a tocar el pedido.
 */
public interface MetodoDePago {

    String pagar(BigDecimal total);
}
