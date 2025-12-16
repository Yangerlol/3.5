// src/main/java/ru/netology/repository/ProductRepository.java
package ru.netology.repository;

import ru.netology.domain.Product;
import ru.netology.exception.NotFoundException;

import java.util.Arrays;

public class ProductRepository {
    private Product[] items = new Product[0];

    public void save(Product item) {
        int length = items.length;
        Product[] tmp = new Product[length + 1];
        System.arraycopy(items, 0, tmp, 0, length);
        tmp[length] = item;
        items = tmp;
    }

    public Product[] findAll() {
        return items;
    }

    public void removeById(int id) {
        int length = items.length;
        // Переменная для проверки, найден ли элемент
        boolean found = false;

        // 1. Проверяем наличие элемента
        for (Product item : items) {
            if (item.getId() == id) {
                found = true;
                break;
            }
        }

        // 2. Если не найден, бросаем исключение
        if (!found) {
            throw new NotFoundException("Element with id: " + id + " not found");
        }

        // 3. Если найден, удаляем
        Product[] tmp = new Product[length - 1];
        int index = 0;
        for (Product item : items) {
            if (item.getId() != id) {
                tmp[index] = item;
                index++;
            }
        }
        items = tmp;
    }
}