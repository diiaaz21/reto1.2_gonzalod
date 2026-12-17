# Diseño: historial de préstamos — Biblioteca-FP v1.2

## Objetivo
Guardar el historial de préstamos de cada libro (quién lo cogió, cuándo y cuándo lo devolvió) y permitir consultarlo.

## Requisitos
- Cada préstamo genera un registro con el usuario y la fecha de préstamo.
- Al devolver el libro, el registro se completa con la fecha de devolución.
- El historial se conserva aunque el libro se devuelva y se vuelva a prestar.
- Los registros se guardan en orden, del más antiguo al más reciente.
- Un libro nunca prestado tiene el historial vacío.
- Consultar el historial de un ID inexistente se rechaza con un error claro.
- Los préstamos y devoluciones que ya se rechazaban siguen rechazándose y no generan registro.

## Diseño propuesto
- Se crea una clase sencilla para el registro (usuario, fecha de préstamo y fecha de devolución, vacía mientras el libro siga prestado).
- `Libro` guarda una lista de estos registros.
- `Biblioteca.prestar` añade un registro al prestar, y `Biblioteca.devolver` completa el último registro abierto.
- Se añade a `Biblioteca` un método para consultar el historial de un libro por su ID, por ejemplo `List<Registro> historial(int id)`.
- En `Main` se añade la opción de menú "Ver historial de un libro".

## Archivos afectados
| Archivo | Cambio |
|---------|--------|
| `src/main/java/biblioteca/Libro.java` | Lista de registros de préstamo |
| `src/main/java/biblioteca/Biblioteca.java` | Registro al prestar y devolver, y consulta del historial |
| `src/main/java/biblioteca/Main.java` | Nueva opción de menú |
| `tests/BibliotecaTest.java` | Pruebas del historial (Issue 6) |
| `README.md` | Enlace a este documento |
## Casos de uso
| Nº | Caso | Entrada | Resultado esperado |
|----|------|---------|--------------------|
| 1 | Préstamo genera registro | Prestar un libro a "Ana" | El historial tiene 1 registro con "Ana" y fecha de préstamo |
| 2 | Devolución completa el registro | Devolver ese libro | El registro tiene fecha de devolución |
| 3 | Varios préstamos | Prestar, devolver y prestar a "Luis" | El historial tiene 2 registros, en orden |
| 4 | Libro nunca prestado | Consultar un libro nuevo | Historial vacío |
| 5 | ID inexistente | Consultar el ID 999 | Se rechaza con un error claro |
| 6 | Préstamo rechazado | Prestar un libro ya prestado | No se añade ningún registro |

## Fuera de alcance
- Guardar el historial en un archivo entre ejecuciones.
- Estadísticas o informes sobre los préstamos.