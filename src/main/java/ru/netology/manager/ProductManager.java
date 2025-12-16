// src/main/java/ru/netology/manager/ProductManager.java
package ru.netology.manager;

import ru.netology.domain.Product;
import ru.netology.repository.ProductRepository;

public class ProductManager {
    private ProductRepository repository;

    public ProductManager(ProductRepository repository) {
        this.repository = repository;
    }

    public void add(Product product) {
        repository.save(product);
    }

    /**
     * Осуществляет поиск товаров, у которых название содержит заданный текст.
     * @param text Поисковый запрос.
     * @return Массив найденных товаров.
     */
    public Product[] searchBy(String text) {
        Product[] result = new Product[0];
        for (Product product : repository.findAll()) {
            if (matches(product, text)) {
                // Добавляем в конец массива result продукт product
                Product[] tmp = new Product[result.length + 1];
                System.arraycopy(result, 0, tmp, 0, result.length);
                tmp[tmp.length - 1] = product;
                result = tmp;
            }
        }
        return result;
    }

    /**
     * Метод определения соответствия товара product запросу search.
     * Проверяет вхождение запроса в текст названия товара.
     * @param product Товар для проверки.
     * @param search Поисковый запрос.
     * @return true, если название товара содержит поисковый запрос, иначе false.
     */
    public boolean matches(Product product, String search) {
        // Мы ищем только по полю name, как указано в задании
        return product.getName().contains(search);
    }
}