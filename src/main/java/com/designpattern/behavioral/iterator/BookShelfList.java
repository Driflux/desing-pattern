package com.designpattern.behavioral.iterator;

import java.util.ArrayList;
import java.util.Iterator;

public class BookShelfList<E extends Book> implements BookCollection<E> {
    private ArrayList<E> books;

    public BookShelfList() {
        this.books = new ArrayList<>();
    }

    public void appendBook(E book) {
        books.add(book);
    }

    public int getLength() {
        return books.size();
    }

    public E getBookAt(int index) {
        return books.get(index);
    }

    @Override
    public Iterator<E> iterator() {
        return new BookShelfIterator<>(this);
    }
}
