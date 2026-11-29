package com.designpattern.behavioral.iterator;

import java.util.Iterator;

public class BookShelf<E extends Book> implements BookCollection<E> {
    private final E[] books;

    private int last = 0;

    @SuppressWarnings("unchecked")
    public BookShelf(int maxsize) {
        this.books = (E[]) new Book[maxsize];
    }

    public void appendBook(E book) {
        this.books[last++] = book;
    }

    public int getLength() {
        return last;
    }

    public E getBookAt(int index) {
        return books[index];
    }

    @Override
    public Iterator<E> iterator() {
        return new BookShelfIterator<>(this);
    }
}
