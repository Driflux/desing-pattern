package com.designpattern.behavioral.iterator;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class BookShelfIterator<E extends Book> implements Iterator<E> {
    private final BookCollection<E> bookShelf;
    private int index;

    public BookShelfIterator(BookCollection<E> bookShelf) {
        this.bookShelf = bookShelf;
        this.index = 0;
    }


    @Override
    public boolean hasNext() {
        return index < bookShelf.getLength();
    }

    @Override
    public E next() {
        if(!hasNext()) {
            throw new NoSuchElementException();
        }
        return bookShelf.getBookAt(index++);
    }

}
