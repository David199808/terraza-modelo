package com.david;

import java.math.BigDecimal;

public class PedidoDomicilio extends Pedido {

  private String direccion;
  private BigDecimal costoEnvio;

  public PedidoDomicilio(String direccion, BigDecimal costoEnvio) {

    if (direccion == null || direccion.isBlank()) {
      throw new IllegalArgumentException("La dirección no puede estar vacía");
    }

    // Se acepta el 0 por las promociones de envío gratis.
    if (costoEnvio == null || costoEnvio.compareTo(BigDecimal.ZERO) < 0) {

      throw new IllegalArgumentException("El costo del envío es obligatorio y no puede ser negativo");
    }

    this.direccion = direccion;
    this.costoEnvio = costoEnvio;
  }

  @Override
  public BigDecimal costoEntrega() {
    return costoEnvio;
  }

  public String getDireccion() {
    return direccion;
  }
}
