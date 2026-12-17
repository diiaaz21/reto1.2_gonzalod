# Diseño: búsqueda de libros — Biblioteca-FP v1.1

## Objetivo
Permitir al usuario buscar libros del catálogo por título o autor, sin importar mayúsculas ni minúsculas, para localizarlos con más rapidez que recorriendo el listado completo.

## Requisitos
- La búsqueda se hace por título o por autor.
- Basta con escribir una parte del texto. Por ejemplo, "prin" encuentra "El Principito".
- No distingue mayúsculas de minúsculas.
- Devuelve todos los libros que coinciden, y una lista vacía si no hay ninguno.
- Un texto vacío o solo con espacios se rechaza con `IllegalArgumentException`.
- No modifica el catálogo: es una operación de solo lectura.

## Diseño propuesto
Se añade a `Biblioteca` un método de búsqueda, por ejemplo `List<Libro> buscar(String texto)`:
1. Valida que `texto` no esté vacío.
2. Pasa `texto` y los campos del libro a minúsculas.
3. Recorre el catálogo y devuelve los libros cuyo título o autor contienen el texto.

En `Main` se añade la opción de menú "Buscar libro", que pide el texto, llama a `buscar` y muestra los resultados o un aviso si no hay ninguno.

## Archivos afectados
| Archivo | Cambio |
|---------|--------|
| `src/main/java/biblioteca/Biblioteca.java` | Nuevo método de búsqueda |
| `src/main/java/biblioteca/Main.java` | Nueva opción de menú |
| `tests/BibliotecaTest.java` | Pruebas de la búsqueda (Issue 3) |
| `README.md` | Enlace a este documento |

## Casos de uso
| Nº | Caso | Entrada | Resultado esperado |
|----|------|---------|--------------------|
| 1 | Título completo | "Libro A" | Devuelve "Libro A" |
| 2 | Texto parcial | "libro" | Devuelve todos los libros cuyo título lo contiene |
| 3 | Por autor | "Autor B" | Devuelve los libros de ese autor |
| 4 | Mayúsculas y minúsculas | "LIBRO a" | Mismo resultado que "Libro A" |
| 5 | Sin coincidencias | "zzz" | Lista vacía, sin error |
| 6 | Texto vacío | "" o "   " | Se lanza `IllegalArgumentException` |

## Fuera de alcance
- Filtros combinados, ordenación de resultados y búsqueda por ISBN o año.
## Archivos afectados
| Archivo | Cambio |
|---------|--------|
| `src/main/java/biblioteca/Biblioteca.java` | Nuevo método de búsqueda |
| `src/main/java/biblioteca/Main.java` | Nueva opción de menú |
| `tests/BibliotecaTest.java` | Pruebas de la búsqueda (Issue 3) |
| `README.md` | Enlace a este documento |

## Casos de uso
| Nº | Caso | Entrada | Resultado esperado |
|----|------|---------|--------------------|
| 1 | Título completo | "Libro A" | Devuelve "Libro A" |
| 2 | Texto parcial | "libro" | Devuelve todos los libros cuyo título lo contiene |
| 3 | Por autor | "Autor B" | Devuelve los libros de ese autor |
| 4 | Mayúsculas y minúsculas | "LIBRO a" | Mismo resultado que "Libro A" |
| 5 | Sin coincidencias | "zzz" | Lista vacía, sin error |
| 6 | Texto vacío | "" o "   " | Se lanza `IllegalArgumentException` |

## Fuera de alcance
- Filtros combinados, ordenación de resultados y búsqueda por ISBN o año