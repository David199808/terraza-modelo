# Modelo de La Terraza

Modelo de dominio en Java para el sistema de pedidos de La Terraza, un restaurante de comidas rápidas. Es la base del futuro backend con Spring Boot.

## Clases

| Clase          | Tipo     | Qué representa                                                    |
| -------------- | -------- | ----------------------------------------------------------------- |
| `Plato`        | `class`  | Un plato de la carta: id, nombre, precio, descripción y categoría |
| `Categoria`    | `enum`   | Las categorías de la carta                                        |
| `ItemPedido`   | `record` | Una línea del pedido: un plato y su cantidad                      |
| `EstadoPedido` | `enum`   | `RECIBIDO`, `EN_PREPARACION` y `ENVIADO`                          |
| `Pedido`       | `class`  | Junta los ítems, calcula el total y avanza de estado              |

## Reglas de negocio

- El precio de un plato debe ser mayor que 0, y el nombre no puede estar vacío.
- La categoría del plato es obligatoria.
- La cantidad de un ítem debe ser mayor que 0.
- Agregar un plato que ya está en el pedido suma la cantidad en la misma línea.
- No se puede restar más de lo que hay. Si se resta todo, la línea desaparece.
- El pedido solo avanza al estado siguiente, y no puede avanzar después de `ENVIADO`.

## Decisiones de diseño

- **Validación dentro de las clases:** las reglas viven en los constructores y los setters, así no se pueden saltar.
- **`BigDecimal`** para el dinero, para evitar errores de redondeo.
- **`ItemPedido` como `record`:** es inmutable, así que para cambiar la cantidad se reemplaza el ítem y las validaciones vuelven a correr.
- **`getItems()` devuelve una copia que no se puede modificar**, para que nadie se salte las reglas desde afuera.

## Pruebas

24 pruebas unitarias con JUnit 5 y AssertJ, con casos normales, límite y de error.

```
mvn test
```

## Tecnologías

Java 25 · Maven · JUnit 5 · AssertJ

## Próximos pasos

- Pedidos para domicilio y para recoger, con herencia.
- Métodos de pago con una interfaz.
- Backend con Spring Boot y SQL Server.
