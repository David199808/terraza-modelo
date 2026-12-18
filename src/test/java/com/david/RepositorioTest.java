package com.david;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class RepositorioTest {

  @Test
  void guardarYBuscarUnPlato() {
    Repositorio<Plato> repo = new Repositorio<>();
    Plato brocheta = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    repo.guardar(1L, brocheta);

    assertThat(repo.buscar(1L)).contains(brocheta);
  }

  @Test
  void buscarUnElementoQueNoSeGuardo() {
    Repositorio<Plato> repo = new Repositorio<>();
    Plato brocheta = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    repo.guardar(1L, brocheta);

    assertThat(repo.buscar(99L)).isEmpty();
  }

  @Test
  void guardarYlistar() {
    Repositorio<Plato> repo = new Repositorio<>();
    Plato brocheta = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);
    Plato hamburguesa = new Plato(2L, "Hamburguesa",
        new BigDecimal("28000"), "Carne ahumada, salsas de la casa",
        Categoria.HAMBURGUESAS);

    repo.guardar(2L, hamburguesa);
    repo.guardar(1L, brocheta);

    assertThat(repo.listar()).containsExactlyInAnyOrder(brocheta, hamburguesa);
  }

  @Test
  void guardarConElMismoIdActualiza() {
    Repositorio<Plato> repo = new Repositorio<>();
    Plato brocheta = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);
    Plato brochetaNueva = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("40000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    repo.guardar(1L, brocheta);
    repo.guardar(1L, brochetaNueva);

    assertThat(repo.listar()).hasSize(1);
    assertThat(repo.buscar(1L)).contains(brochetaNueva);
  }

  @Test
  void eliminarUnPlatoGuardado() {
    Repositorio<Plato> repo = new Repositorio<>();
    Plato brocheta = new Plato(1L, "Brocheta de camarón",
        new BigDecimal("35000"), "Camarones en salsa de la casa",
        Categoria.DEL_MAR);

    repo.guardar(1L, brocheta);
    repo.eliminar(1L);

    assertThat(repo.buscar(1L)).isEmpty();
  }

  @Test
  void lanzarErrorAlEliminarUnIdQueNoExiste() {
    Repositorio<Plato> repo = new Repositorio<>();

    assertThatThrownBy(() -> repo.eliminar(99L)).isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("No existe un elemento con id 99");
  }
}
