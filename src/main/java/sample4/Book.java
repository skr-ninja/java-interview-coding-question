package sample4;

import java.util.Objects;

public class Book {
    String name;

    Book(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Book book = (Book) object;
        return Objects.equals(name, book.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    public static void main(String[] args) {
        Book book = new Book("Book");
        Book book2 = new Book("Book");

        int min = Integer.MAX_VALUE;

        System.out.println(book.equals(book2));

       // if (book.equals(book2)) {
          //  System.out.println("==========="+book.name +":  "+book.hashCode() + ": "+book2.hashCode());
       // }

        String s = new String("Book").intern();

        String s2 = "Book";

        System.out.println(s==s2);
    }
}
