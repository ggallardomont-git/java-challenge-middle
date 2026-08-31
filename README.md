# Reto Java: refactorización y corrección de errores

## Contexto
Una pequeña aplicación calcula el precio final y el nivel de prioridad de pedidos. El código funciona parcialmente, pero contiene errores funcionales, validaciones incompletas y problemas de diseño.

## Objetivo del candidato
En 45 minutos:

1. Ejecutar `mvn test`.
2. Corregir los errores hasta que todos los tests pasen.
3. Refactorizar el bloque extenso de `if/else` de `OrderService`.
4. Mejorar nombres, responsabilidades y manejo de errores sin cambiar el comportamiento esperado.
5. Si queda tiempo, añadir al menos un test que cubra un caso límite.

## Reglas

- Java 17 y Maven.
- Se puede modificar código productivo y tests, pero no se deben cambiar las expectativas de negocio descritas abajo solo para hacer pasar las pruebas.
- No es obligatorio usar ningún patrón. Se valorará una solución simple y justificable.
- No se requiere Spring ni base de datos.

## Reglas de negocio

### Descuento por tipo de cliente
- `REGULAR`: 0 %
- `PREMIUM`: 10 %
- `VIP`: 20 %

### Recargo por envío
- `STANDARD`: S/ 10,00
- `EXPRESS`: S/ 25,00
- `PICKUP`: S/ 0,00

### Descuento adicional
- Si el subtotal es mayor o igual a S/ 500,00, aplicar 5 % adicional después del descuento del cliente.

### Prioridad
- Pedido VIP con envío EXPRESS: `CRITICAL`
- Pedido con envío EXPRESS: `HIGH`
- Pedido PREMIUM: `MEDIUM`
- Cualquier otro: `LOW`

### Validaciones
- El pedido no puede ser nulo.
- Debe tener al menos un artículo.
- La cantidad debe ser mayor que cero.
- El precio unitario no puede ser negativo.
- El correo debe contener `@` y no puede comenzar ni terminar con `@`.

## Comandos

```bash
mvn test
```

## Qué se evaluará

- Diagnóstico y priorización.
- Corrección funcional.
- Legibilidad y diseño.
- Uso razonable de excepciones y `BigDecimal`.
- Calidad de tests añadidos.
- Capacidad para explicar decisiones y trade-offs.
