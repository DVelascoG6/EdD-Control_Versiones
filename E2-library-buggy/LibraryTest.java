public class LibraryTest {
    // Ejemplo: Test para bug de duplicados
@Test
public void testAddDuplicateBook() {
 Library lib = new Library();
 Book b1 = new Book("Titulo", "Autor", "ISBN-123");
 Book b2 = new Book("Titulo", "Autor", "ISBN-123");

 lib.addBook(b1);
 lib.addBook(b2);

 // ¿Cómo verificar que no se permiten duplicados?
 // Debug aquí para ver el estado interno
}

}
