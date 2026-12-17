# Plan de pruebas — Biblioteca-FP v1.3

## Objetivo
Comprobar de forma sistemática que Biblioteca-FP funciona correctamente: alta, listado, préstamo, devolución y eliminación de libros, incluidos los casos inválidos. Las pruebas son automáticas y se pueden repetir en cualquier momento.

## Requisitos
- Java instalado y el código compilable con `javac`.
- Las pruebas se ejecutan con `java -cp out BibliotecaTest`.
- Cada caso se registra como `PASS` o `FAIL` y se muestra un resumen al final.
- Los resultados se guardan en `tests/resultados.md`, con una captura de la ejecución.

## Archivos afectados
| Archivo | Cambio |
|---------|--------|
| `src/main/java/biblioteca/Biblioteca.java` | Se prueba (sin modificar) |
| `src/main/java/biblioteca/Libro.java` | Se prueba (sin modificar) |
| `tests/BibliotecaTest.java` | Se amplía con nuevos casos |
| `tests/resultados.md` | Nuevo: resultados de la ejecución |
| `tests/captura-pruebas.png` | Nuevo: evidencia de la ejecución |

## Casos de prueba
| Nº | Tipo | Caso | Entrada | Resultado esperado |
|----|------|------|---------|--------------------|
| 1 | Válido | Catálogo vacío al inicio | Biblioteca nueva | `listar()` devuelve una lista vacía |
| 2 | Válido | Alta de libros | Tres libros con título y autor | El catálogo tiene 3 libros |
| 3 | Válido | Disponibilidad inicial | Libro recién añadido | El libro está disponible |
| 4 | Inválido | Título vacío | Título `""` | Se lanza `IllegalArgumentException` y no se añade |
| 5 | Válido | Préstamo | Libro disponible | `prestar` devuelve `true` |
| 6 | Inválido | Préstamo duplicado | Libro ya prestado | `prestar` devuelve `false` |
| 7 | Válido | Devolución | Libro prestado | `devolver` devuelve `true` |
| 8 | Inválido | Devolución sin préstamo | Libro no prestado | `devolver` devuelve `false` |
| 9 | Válido | Eliminar libro disponible | Libro disponible | `eliminar` devuelve `true` |
| 10 | Inválido | Eliminar libro prestado | Libro prestado | `eliminar` devuelve `false` |
| 11 | Límite | ID inexistente | ID 999 | `prestar`, `devolver` y `eliminar` devuelven `false` |