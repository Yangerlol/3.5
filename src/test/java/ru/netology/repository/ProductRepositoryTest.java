// src/test/java/ru/netology/repository/ProductRepositoryTest.java
package ru.netology.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.domain.Book;
import ru.netology.domain.Product;
import ru.netology.domain.Smartphone;
import ru.netology.exception.NotFoundException;

import static org.junit.jupiter.api.Assertions.*;

class ProductRepositoryTest {
    private ProductRepository repository = new ProductRepository();

    private Product book1 = new Book(1, "Война и мир", 1000, "Лев Толстой");
    private Product book2 = new Book(2, "Евгений Онегин", 500, "А. С. Пушкин");
    private Product smartphone1 = new Smartphone(3, "Galaxy S21", 70000, "Samsung");
    private Product product1 = new Product(4, "Наушники", 5000);

    @BeforeEach
    void setUp() {
        repository.save(book1);
        repository.save(book2);
        repository.save(smartphone1);
        repository.save(product1);
    }

    @Test
    void shouldFindAll() {
        Product[] expected = {book1, book2, smartphone1, product1};
        Product[] actual = repository.findAll();
        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldRemoveByIdExisting() {
        repository.removeById(3); // Удаляем Galaxy S21
        Product[] expected = {book1, book2, product1};
        Product[] actual = repository.findAll();
        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldRemoveByIdLastElement() {
        repository.removeById(4); // Удаляем Наушники
        Product[] expected = {book1, book2, smartphone1};
        Product[] actual = repository.findAll();
        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldThrowNotFoundExceptionIfIdNotExisting() {
        // Проверяем, что при попытке удалить несуществующий ID (99) бросается исключение
        assertThrows(NotFoundException.class, () -> repository.removeById(99));
    }

    @Test
    void shouldFindAllIfEmpty() {
        // Создаем новый пустой репозиторий
        ProductRepository emptyRepository = new ProductRepository();
        Product[] expected = {};
        Product[] actual = emptyRepository.findAll();
        assertArrayEquals(expected, actual);
    }
}