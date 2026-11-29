package com.designpattern.behavioral.iterator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * 저장 구조(배열 / ArrayList)가 달라도 같은 Iterator 동작을 보장하는지 두 구현체에 동일하게 검증한다.
 */
class BookCollectionTest {

    // 책 목록을 받아 해당 구현체의 컬렉션을 만들어주는 팩토리
    static Stream<Function<List<Book>, BookCollection<Book>>> shelves() {
        return Stream.of(
                books -> {
                    BookShelf<Book> shelf = new BookShelf<>(books.size());
                    books.forEach(shelf::appendBook);
                    return shelf;
                },
                books -> {
                    BookShelfList<Book> shelf = new BookShelfList<>();
                    books.forEach(shelf::appendBook);
                    return shelf;
                }
        );
    }

    @ParameterizedTest
    @MethodSource("shelves")
    void 넣은_순서대로_순회한다(Function<List<Book>, BookCollection<Book>> factory) {
        Book a = new Book("A");
        Book b = new Book("B");
        Book c = new Book("C");
        BookCollection<Book> shelf = factory.apply(List.of(a, b, c));

        List<Book> visited = new ArrayList<>();
        for (Book book : shelf) {
            visited.add(book);
        }

        assertThat(visited).containsExactly(a, b, c);
    }

    @ParameterizedTest
    @MethodSource("shelves")
    void 빈_컬렉션은_hasNext가_false다(Function<List<Book>, BookCollection<Book>> factory) {
        BookCollection<Book> shelf = factory.apply(List.of());

        assertThat(shelf.iterator().hasNext()).isFalse();
    }

    @ParameterizedTest
    @MethodSource("shelves")
    void 끝에서_next를_호출하면_NoSuchElementException이_발생한다(Function<List<Book>, BookCollection<Book>> factory) {
        Iterator<Book> it = factory.apply(List.of(new Book("A"))).iterator();
        it.next();

        assertThatThrownBy(it::next).isInstanceOf(NoSuchElementException.class);
    }

    @ParameterizedTest
    @MethodSource("shelves")
    void iterator_두_개는_서로_독립적으로_움직인다(Function<List<Book>, BookCollection<Book>> factory) {
        Book a = new Book("A");
        Book b = new Book("B");
        BookCollection<Book> shelf = factory.apply(List.of(a, b));

        Iterator<Book> first = shelf.iterator();
        Iterator<Book> second = shelf.iterator();
        first.next();
        first.next();

        assertThat(first.hasNext()).isFalse();
        assertThat(second.next()).isSameAs(a);
    }

    @ParameterizedTest
    @MethodSource("shelves")
    void getLength는_넣은_개수를_반환한다(Function<List<Book>, BookCollection<Book>> factory) {
        BookCollection<Book> shelf = factory.apply(List.of(new Book("A"), new Book("B")));

        assertThat(shelf.getLength()).isEqualTo(2);
    }

    // Book 하위 타입 전용 책장에서 캐스팅 없이 하위 타입 그대로 꺼낼 수 있는지 확인한다
    static class Comic extends Book {
        Comic(String name) {
            super(name);
        }
    }

    @Test
    void 하위_타입_전용_책장에서_하위_타입으로_꺼낼_수_있다() {
        BookShelf<Comic> shelf = new BookShelf<>(2);
        Comic comic = new Comic("Slam Dunk");
        shelf.appendBook(comic);

        Comic found = shelf.iterator().next();

        assertThat(found).isSameAs(comic);
    }

    @Test
    void Book_책장에_하위_타입도_담을_수_있다() {
        BookShelfList<Book> shelf = new BookShelfList<>();
        Comic comic = new Comic("Slam Dunk");
        shelf.appendBook(comic);

        assertThat(shelf.iterator().next()).isInstanceOf(Comic.class);
    }
}
