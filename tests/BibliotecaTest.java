import biblioteca.Biblioteca;
import biblioteca.Libro;

public class BibliotecaTest {
        private static void pruebasPrestamos() {
        Biblioteca b = new Biblioteca();
        Libro x = b.agregar("Libro X", "Autor X");
        comprobar(!b.devolver(x.id()), "No devolver un libro que no está prestado");
        comprobar(b.prestar(x.id(), "Ana"), "Préstamo a Ana");
        comprobar(!b.prestar(x.id(), "Luis"), "Libro prestado no disponible para otro usuario");
        comprobar(b.devolver(x.id()), "Devolución tras el préstamo");
        comprobar(b.prestar(x.id(), "Luis"), "Préstamo a Luis tras la devolución");
        comprobar(!b.eliminar(x.id()), "No eliminar un libro prestado");
        comprobar(b.devolver(x.id()) && b.eliminar(x.id()) && b.listar().isEmpty(),
                "Devolver y eliminar deja el catálogo vacío");
    }
    private static int pruebas = 0;
        private static void pruebasAlta() {
        Biblioteca b = new Biblioteca();
        comprobar(b.listar().isEmpty(), "Catálogo vacío al inicio");
        b.agregar("Libro 1", "Autor 1");
        b.agregar("Libro 2", "Autor 2");
        Libro tercero = b.agregar("Libro 3", "Autor 3");
        comprobar(b.listar().size() == 3, "Alta de tres libros");
        comprobar(tercero.disponible(), "Libro nuevo disponible");
        boolean vacio = false;
        try { b.agregar("", "Autor"); } catch (IllegalArgumentException ex) { vacio = true; }
        comprobar(vacio && b.listar().size() == 3, "Rechazar título vacío sin añadirlo");
    }

    private static void comprobar(boolean condicion, String nombre) {
        if (!condicion) throw new AssertionError(nombre);
        pruebas++;
        System.out.println("PASS: " + nombre);
    }

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        Libro a = b.agregar("Libro A", "Autor A");
        Libro c = b.agregar("Libro B", "Autor B");
        comprobar(a.id() != c.id() && b.listar().size() == 2, "Alta e identificadores únicos");
        comprobar(a.disponible(), "Disponibilidad inicial");
        comprobar(b.prestar(a.id(), "Ana") && !b.listar().get(0).disponible(), "Préstamo");
        comprobar(!b.prestar(a.id(), "Luis"), "Rechazar préstamo duplicado");
        comprobar(!b.eliminar(a.id()), "No eliminar un libro prestado");
        comprobar(b.devolver(a.id()) && b.listar().get(0).disponible(), "Devolución");
        comprobar(!b.devolver(a.id()), "Rechazar devolución duplicada");
        comprobar(b.eliminar(a.id()) && b.listar().size() == 1, "Eliminar libro disponible");
        comprobar(!b.prestar(999, "Ana") && !b.devolver(999) && !b.eliminar(999), "ID inexistente");
        boolean invalido = false;
        try { b.agregar(" ", "Autor"); } catch (IllegalArgumentException ex) { invalido = true; }
        comprobar(invalido && b.listar().size() == 1, "Validación de título vacío");
        System.out.println(pruebas + " pruebas superadas.");
        System.out.println(pruebas + "pruebas alta");
         pruebasAlta();
                pruebasPrestamos();
    }
}
