package com.designpattern.behavioral.iterator;

import java.util.Iterator;

public class Main {
    static void main() {
        var bookShelf = new BookShelf<Book>(4);
        bookShelf.appendBook(new Book("Around the World in 80 Days"));
        bookShelf.appendBook(new Book("Bible"));
        bookShelf.appendBook(new Book("Cinderella"));
        bookShelf.appendBook(new Book("Daddy-Long-Legs"));

        Iterator<Book> it = bookShelf.iterator();
        while(it.hasNext()) {
            Book book = it.next();
            System.out.println("book.getName() = " + book.getName());
        }
        System.out.println();

        for (Book book : bookShelf) {
            System.out.println("book.getName() = " + book.getName());
        }
        System.out.println();
    }
}
