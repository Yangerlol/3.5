// src/test/java/ru/netology/manager/ProductManagerTest.java
package ru.netology.manager;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.netology.domain.Book;
import ru.netology.domain.Product;
import ru.netology.domain.Smartphone;
import ru.netology.repository.ProductRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

// Активируем Mockito для JUnit 5
@ExtendWith(MockitoExtension.class)
class ProductManagerTest {

    // Создаем заглушку репозитория
    @Mock
    ProductRepository mockRepository;

    // Внедряем заглушку в менеджер (создастся новый менеджер с этим репозиторием)
    @InjectMocks
    ProductManager manager;

    private Product book1 = new Book(1, "Война и мир", 1000, "Лев Толстой");
    private Product book2 = new Book(2, "Евгений Онегин", 500, "А. С. Пушкин");
    private Product smartphone1 = new Smartphone(3, "Galaxy S21", 70000, "Samsung");
    private Product smartphone2 = new Smartphone(4, "IPhone 15", 150000, "Apple");
    private Product product1 = new Product(5, "Наушники Sony", 5000);

    private Product[] allProducts = {book1, book2, smartphone1, smartphone2, product1};


    @Test
    void shouldAddProduct() {
        // Проверяем, что метод add вызывает метод save репозитория ровно 1 раз
        manager.add(book1);
        verify(mockRepository).save(book1);
    }

    // ТЕСТЫ НА ПОИСК searchBy

    @Test
    void shouldSearchByExistingNamePart() {
        // Настраиваем мок: при вызове findAll() вернуть наш тестовый массив
        doReturn(allProducts).when(mockRepository).findAll();

        Product[] expected = {smartphone1};
        Product[] actual = manager.searchBy("Galaxy");

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldSearchByMultipleMatches() {
        // Ищем "и" - должно найти "Война и мир", "Евгений Онегин", "Наушники Sony"
        doReturn(allProducts).when(mockRepository).findAll();

        Product[] expected = {book1, book2, product1};
        Product[] actual = manager.searchBy("и");

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldSearchByNoMatches() {
        // Ищем то, чего нет
        doReturn(allProducts).when(mockRepository).findAll();

        Product[] expected = {};
        Product[] actual = manager.searchBy("Xiaomi");

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldSearchByEmptyRepository() {
        // Ищем в пустом репозитории
        doReturn(new Product[]{}).when(mockRepository).findAll();

        Product[] expected = {};
        Product[] actual = manager.searchBy("Book");

        assertArrayEquals(expected, actual);
    }

    // ТЕСТЫ НА matches (для 100% покрытия бранчей)

    @Test
    void matchesShouldReturnTrueIfContains() {
        assertTrue(manager.matches(book1, "Война"));
    }

    @Test
    void matchesShouldReturnFalseIfNotContains() {
        assertFalse(manager.matches(book1, "Пушкин"));
    }

    @Test
    void matchesShouldBeCaseSensitive() {
        // Проверка на чувствительность к регистру (contains обычно чувствителен)
        assertFalse(manager.matches(smartphone1, "galaxy")); // Ищем "galaxy" в "Galaxy S21"
    }
}