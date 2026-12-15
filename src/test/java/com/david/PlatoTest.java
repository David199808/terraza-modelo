package com.david;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class PlatoTest {

    @Test
    void crearPlatoValidoGuardaSusDatos() {
        Plato plato = new Plato(1L, "Brocheta de camarón", new BigDecimal("35000"), "Camarones en salsa de la casa",
                Categoria.DEL_MAR);

        assertThat(plato.getNombre()).isEqualTo("Brocheta de camarón");
        assertThat(plato.getPrecio()).isEqualByComparingTo("35000");
    }

    @Test
    void crearPlatoConPrecioEnUno() {
        Plato plato = new Plato(1L, "Brocheta de camarón", new BigDecimal("1"), "Camarones en salsa de la casa",
                Categoria.DEL_MAR);

        assertThat(plato.getPrecio()).isEqualByComparingTo("1");
    }

    @Test
    void lanzarErrorConPrecioEnCero() {
        assertThatThrownBy(
                () -> new Plato(1L, "Brocheta de camarón", new BigDecimal("0"), "Camarones en salsa de la casa",
                        Categoria.DEL_MAR))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("El precio del plato debe ser mayor a 0");
    }

    @Test
    void lanzarErrorConPrecioEnNegativo() {
        assertThatThrownBy(
                () -> new Plato(1L, "Brocheta de camarón", new BigDecimal("-5000"), "Camarones en salsa de la casa",
                        Categoria.DEL_MAR))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("El precio del plato debe ser mayor a 0");
    }

    @Test
    void lanzarErrorConElNombreEnBlanco() {
        assertThatThrownBy(
                () -> new Plato(1L, "  ", new BigDecimal("35000"), "Camarones en salsa de la casa", Categoria.DEL_MAR))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("El nombre del plato no puede estar vacío");
    }

    @Test
    void lanzarErrorConElNombreEnNull() {
        assertThatThrownBy(
                () -> new Plato(1L, null, new BigDecimal("35000"), "Camarones en salsa de la casa", Categoria.DEL_MAR))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("El nombre del plato no puede estar vacío");
    }

    @Test
    void lanzarErrorConCategoriaEnNull() {
        assertThatThrownBy(() -> new Plato(1L, "Brocheta de camarón", new BigDecimal("35000"),
                "Camarones en salsa de la casa", null)).isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("La categoría del plato es obligatoria");
    }
}
