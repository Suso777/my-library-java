package org.example;

public class Main {
    static void main() {
        Book book1 = new Book("El Código Da Vinci", "Un thriller sobre secretos ocultos en el arte.", 9780307474278L, "Dan Brown", 18.95);
        Book book2 = new Book("Cien años de soledad", "La historia de la familia Buendía en Macondo.", 9780307474728L, "Gabriel García Márquez", 21.50);
        Book book3 = new Book("1984", "Una novela distópica sobre un régimen totalitario.", 9780451524935L, "George Orwell", 15.99);
        Book book4 = new Book("La sombra del viento", "Un misterio literario ambientado en Barcelona.", 9788408172177L, "Carlos Ruiz Zafón", 19.90);
        Book book5 = new Book("El nombre del viento", "La historia de un joven con talentos extraordinarios.", 9788401352836L, "Patrick Rothfuss", 24.00);


        System.out.println(book1.register());
        System.out.println(book2.register());
        System.out.println(book3.register());
        System.out.println(book4.register());
        System.out.println(book5.register());


        book5.setTitle("El nombre del viento - Edición Especial");

        book5.setPrice(29.95);

        System.out.println("-------Datos modificados--------");
        System.out.println("Nuevo Título: " + book5.getTitle());
        System.out.println("Nuevo Precio: " + book5.getPrice() + "€");
    }
}


