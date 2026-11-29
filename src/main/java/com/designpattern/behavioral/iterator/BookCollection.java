package com.designpattern.behavioral.iterator;

public interface BookCollection<E extends Book> extends Iterable<E> {
    int getLength();
    E getBookAt(int index);
}
