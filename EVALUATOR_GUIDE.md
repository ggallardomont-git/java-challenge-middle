# Guía del evaluador

> No entregar este fichero al candidato si quieres evitar pistas.

## Defectos intencionales

1. `OrderValidator` accede a `order.items()` antes de comprobar `null`.
2. Acepta correos que empiezan o terminan con `@`.
3. Acepta cantidad cero.
4. No rechaza precio negativo.
5. `OrderService` ignora `quantity` al calcular subtotal.
6. PREMIUM + EXPRESS asigna prioridad `MEDIUM` en vez de `HIGH`.
7. VIP aplica 15 % en vez de 20 %.
8. El descuento adicional usa `> 500` en lugar de `>= 500`.
9. La elegibilidad del descuento adicional se evalúa sobre el total con envío, no sobre el subtotal.
10. El bloque de `if/else` mezcla descuentos, envíos y prioridad.

## Refactorización razonable esperada

No existe una única solución. Una solución simple puede separar:

- `calculateSubtotal`
- `customerDiscountRate`
- `shippingCost`
- `determinePriority`

También es válido mover comportamiento a enums o usar Strategy, siempre que no introduzca sobreingeniería.

## Señales positivas

- Ejecuta tests antes de modificar.
- Corrige primero comportamiento y después refactoriza.
- Usa constantes `BigDecimal` o tasas claramente nombradas.
- Evita `double` para dinero.
- Mantiene métodos pequeños y con una responsabilidad.
- Añade casos límite relevantes.
- Explica decisiones y reconoce trade-offs.

## Riesgos o señales de alerta

- Cambia los asserts para que coincidan con el código defectuoso.
- Elimina validaciones o tests.
- Usa `double` sin justificarlo.
- Añade frameworks innecesarios.
- Refactoriza mucho sin comprobar frecuentemente los tests.

## Puntuación sugerida, 20 puntos

- Diagnóstico y estrategia: 3
- Corrección funcional: 7
- Refactorización y legibilidad: 5
- Tests y casos límite: 3
- Comunicación técnica: 2

Interpretación sugerida:

- 17-20: sólido para Semi Senior.
- 13-16: nivel adecuado con aspectos a reforzar.
- 9-12: fundamentos presentes, poca autonomía.
- 0-8: no alcanza el nivel esperado para este ejercicio.
