# Modelo de La Terraza

Modelo de dominio en Java para el sistema de pedidos de La Terraza, un restaurante de comidas rápidas. Es la base del futuro backend con Spring Boot.

## Clases

| Clase                        | Tipo                | Qué representa                                                    |
| ---------------------------- | ------------------- | ----------------------------------------------------------------- |
| `Plato`                      | `class`             | Un plato de la carta: id, nombre, precio, descripción y categoría |
| `Categoria`                  | `enum`              | Las categorías de la carta                                        |
| `ItemPedido`                 | `record`            | Una línea del pedido: un plato y su cantidad                      |
| `EstadoPedido`               | `enum`              | `RECIBIDO`, `EN_PREPARACION` y `ENVIADO`                          |
| `Pedido`                     | `abstract class`    | Lo común a todo pedido: ítems, subtotal, total y estado           |
| `PedidoDomicilio`            | `class`             | Pedido con dirección y costo de envío                             |
| `PedidoRecoger`              | `class`             | Pedido que se recoge en el local, sin costo de entrega            |
| `MetodoDePago`               | `interface`         | Contrato de toda forma de pago                                    |
| `Efectivo`                   | `class`             | Pago en efectivo que calcula la devuelta                          |
| `Transferencia`              | `class`             | Pago por Nequi, confirmado a mano con el comprobante              |
| `PlatoNoEncontradoException` | `class` (excepción) | Error propio cuando un plato no está en el pedido                 |
| `Repositorio<T>`             | `class` (genérica)  | CRUD genérico en memoria con un `HashMap`                         |

## Reglas de negocio

- El precio de un plato debe ser mayor que 0, y el nombre no puede estar vacío.
- La categoría del plato es obligatoria.
- La cantidad de un ítem debe ser mayor que 0.
- Agregar un plato que ya está en el pedido suma la cantidad en la misma línea.
- No se puede restar más de lo que hay. Si se resta todo, la línea desaparece.
- El pedido solo avanza al estado siguiente, y no puede avanzar después de `ENVIADO`.
- El pedido a domicilio necesita una dirección. El costo del envío no puede ser negativo, pero sí cero, por las promociones de envío gratis.
- El efectivo entregado debe ser mayor que 0 y alcanzar para pagar el total.
- No se puede eliminar del repositorio un elemento que no existe.

## Decisiones de diseño

- **Validación dentro de las clases:** las reglas viven en los constructores y los setters, así no se pueden saltar.
- **`BigDecimal`** para el dinero, para evitar errores de redondeo.
- **`ItemPedido` como `record`:** es inmutable, así que para cambiar la cantidad se reemplaza el ítem y las validaciones vuelven a correr.
- **`getItems()` devuelve una copia que no se puede modificar**, para que nadie se salte las reglas desde afuera.
- **`Pedido` abstracto:** arma el total con `subtotal()` más `costoEntrega()`, y cada hijo responde cuánto cobra de entrega. Un nuevo tipo de pedido no obliga a tocar el código que ya funciona.
- **`MetodoDePago` como interfaz:** cada forma de pago implementa `pagar` a su manera (polimorfismo). Agregar una tarjeta no cambia el pedido.
- **Excepción propia `PlatoNoEncontradoException`:** hereda de `RuntimeException` y dice exactamente qué falló. En Spring Boot servirá para responder un 404.
- **Repositorio genérico `Repositorio<T>`:** el mismo código guarda platos aquí y gastos en el proyecto `gestor-gastos`, sin cambiar una letra. Es la idea del `JpaRepository` de Spring Boot.

## Pruebas

41 pruebas unitarias con JUnit 5 y AssertJ, con casos normales, límite y de error.

```
mvn test
```

## Tecnologías

Java 25 · Maven · JUnit 5 · AssertJ

## Próximos pasos

- Categorías iguales a la carta real del restaurante.
- Backend con Spring Boot y SQL Server.
