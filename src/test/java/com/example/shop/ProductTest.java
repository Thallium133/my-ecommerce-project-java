package com.example.shop;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void testProductCreationSuccess() {
        Product p = new Product("prod_102", "Смартфон", 50000.0, 10);
        assertEquals("prod_102", p.getId());
        assertEquals("Смартфон", p.getName());
        assertEquals(50000.0, p.getPrice());
        assertEquals(10, p.getStock());
        assertTrue(p.toString().contains("prod_102"));
    }

    @Test
    void testNegativePrice() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new Product("prod_1", "Чехол", -100, 5)
        );
        assertEquals("Цена товара не может быть отрицательной", ex.getMessage());
    }

    @Test
    void testNegativeStock() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new Product("prod_1", "Чехол", 500, -1)
        );
        assertEquals("Количество на складе не может быть отрицательным", ex.getMessage());
    }

    @Test
    void testEmptyIdOrName() {
        assertThrows(IllegalArgumentException.class, () -> new Product("", "Чехол", 500, 5));
        assertThrows(IllegalArgumentException.class, () -> new Product(null, "Чехол", 500, 5));
        assertThrows(IllegalArgumentException.class, () -> new Product("prod_1", "", 500, 5));
        assertThrows(IllegalArgumentException.class, () -> new Product("prod_1", null, 500, 5));
    }
}