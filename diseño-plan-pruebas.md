## ¿Qué documento hay que crear o modificar?
Crear el documento `docs/diseno-plan-pruebas.md` con el diseño del plan de pruebas de Biblioteca-FP v1.3. Además, enlazarlo desde el `README.md`.

## ¿Qué información debe incluir?
- **Objetivo:** qué se quiere comprobar con las pruebas y por qué.
- **Requisitos:** funcionalidades a probar (alta de libros, préstamos, devoluciones), datos de prueba necesarios y cómo se ejecutarán las pruebas.
- **Archivos afectados:** `src/main/java/biblioteca/Biblioteca.java`, `src/main/java/biblioteca/Libro.java`, `tests/BibliotecaTest.java` y `tests/resultados.md`.
- **Casos de prueba:** tabla con caso, entrada y resultado esperado (válidos, inválidos y límite).

## ¿Cuándo estará terminada?
Fecha límite: 31/07/2027 (mes 7)
- [ ] El archivo `docs/diseno-plan-pruebas.md` existe en la rama `docs/1-plan-pruebas`.
- [ ] El documento incluye objetivo, requisitos y archivos afectados.
- [ ] Hay al menos 10 casos de prueba descritos con entrada y resultado esperado.
- [ ] El `README.md` enlaza con el documento.
## Archivos afectados

| Archivo | Cambio |
|---------|--------|
| `src/main/java/biblioteca/Biblioteca.java` | Se prueba (sin modificar) |
| `src/main/java/biblioteca/Libro.java` | Se prueba (sin modificar) |
| `tests/BibliotecaTest.java` | Se amplía con los nuevos casos de prueba |
| `tests/resultados.md` | Nuevo: registro de resultados (Issue #3) |
| `README.md` | Se añade el enlace a este documento |

## Casos de prueba

| Nº | Tipo | Caso | Entrada | Resultado esperado |
|----|------|------|---------|--------------------|
| 1 | Válido | Añadir un libro | Título y autor correctos | El libro aparece en el catálogo |
| 2 | Válido | Buscar un libro existente | Título que está en el catálogo | Se devuelve el libro |
| 3 | Válido | Prestar un libro disponible | Libro disponible | El libro pasa a estar prestado |
| 4 | Válido | Devolver un libro prestado | Libro prestado | El libro vuelve a estar disponible |
| 5 | Inválido | Añadir un libro sin título | Título vacío | Se rechaza con un mensaje de error |
| 6 | Inválido | Buscar un libro inexistente | Título que no está en el catálogo | No se encuentra nada y no falla |
| 7 | Inválido | Prestar un libro ya prestado | Libro no disponible | Se rechaza con un mensaje claro |
| 8 | Inválido | Devolver un libro no prestado | Libro disponible | Se rechaza con un mensaje claro |
| 9 | Límite | Catálogo vacío | Listar sin libros añadidos | Lista vacía, sin errores |
| 10 | Límite | Título muy largo | Título de más de 200 caracteres | Se acepta o se rechaza de forma controlada |

## Cómo se ejecutarán las pruebas
- Las pruebas están en `tests/BibliotecaTest.java`.
- Cada caso comprueba el resultado esperado y muestra por consola si se supera o falla.
- Los resultados se registrarán en `tests/resultados.md` (Issue #3).