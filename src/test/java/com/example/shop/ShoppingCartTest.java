package com.example.shop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {
    private ShoppingCart cart;

    @BeforeEach
    void setUp() {
        cart = new ShoppingCart();
        cart.addProductToCatalog(new Product("prod_102", "Смартфон", 30000.0, 5));
        cart.addProductToCatalog(new Product("prod_103", "Наушники", 5000.0, 10));
    }

    @Test
    void testAddProductSuccess() {
        cart.addProduct("prod_102", 2);
        assertEquals(Map.of("prod_102", 2), cart.getItems());
    }

    @Test
    void testAddExistingProductIncreasesQty() {
        cart.addProduct("prod_102", 2);
        cart.addProduct("prod_102", 1);
        assertEquals(3, cart.getItems().get("prod_102"));
    }

    @Test
    void testAddZeroOrNegative() {
        assertThrows(IllegalArgumentException.class, () -> cart.addProduct("prod_102", 0));
        assertThrows(IllegalArgumentException.class, () -> cart.addProduct("prod_102", -2));
    }

    @Test
    void testAddUnknownProduct() {
        assertThrows(IllegalArgumentException.class, () -> cart.addProduct("unknown", 1));
    }

    @Test
    void testAddExceedsStock() {
        assertThrows(IllegalArgumentException.class, () -> cart.addProduct("prod_102", 6));
        cart.addProduct("prod_102", 3);
        assertThrows(IllegalArgumentException.class, () -> cart.addProduct("prod_102", 3));
    }

    @Test
    void testRemovePartial() {
        cart.addProduct("prod_102", 4);
        boolean removed = cart.removeProduct("prod_102", 2);
        assertFalse(removed);
        assertEquals(2, cart.getItems().get("prod_102"));
    }

    @Test
    void testRemoveFull() {
        cart.addProduct("prod_102", 3);
        boolean removed = cart.removeProduct("prod_102", 3);
        assertTrue(removed);
        assertFalse(cart.getItems().containsKey("prod_102"));
    }

    @Test
    void testRemoveInvalidCases() {
        assertThrows(IllegalArgumentException.class, () -> cart.removeProduct("prod_102", 0));
        assertThrows(IllegalArgumentException.class, () -> cart.removeProduct("prod_102", 1));
        cart.addProduct("prod_102", 2);
        assertThrows(IllegalArgumentException.class, () -> cart.removeProduct("prod_102", 3));
    }

    @Test
    void testCalculateTotalWithoutPromo() {
        cart.addProduct("prod_102", 2);
        cart.addProduct("prod_103", 1);
        assertEquals(65000.0, cart.calculateTotal(null));
    }

    @Test
    void testCalculateTotalWithPromos() {
        cart.addProduct("prod_102", 2);
        assertEquals(54000.0, cart.calculateTotal("SALE10"));
        assertEquals(48000.0, cart.calculateTotal("SALE20"));
        assertEquals(42000.0, cart.calculateTotal("VIP30"));
    }

    @Test
    void testCalculateTotalInvalidPromo() {
        cart.addProduct("prod_102", 1);
        assertThrows(IllegalArgumentException.class, () -> cart.calculateTotal("INVALID"));
    }

    @Test
    void testFindInCatalog() {
        Optional<Product> found = cart.findInCatalog("prod_102");
        assertTrue(found.isPresent());
        assertEquals("Смартфон", found.get().getName());

        Optional<Product> notFound = cart.findInCatalog("nonexistent");
        assertTrue(notFound.isEmpty());
    }
}