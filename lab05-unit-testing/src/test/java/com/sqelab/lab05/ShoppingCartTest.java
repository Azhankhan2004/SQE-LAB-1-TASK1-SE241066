package com.sqelab.lab05;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ShoppingCartTest {

    private ShoppingCart cart;

    @BeforeEach
    void setUp() {
        cart = new ShoppingCart();
    }

    @Test
    @DisplayName("TC-01 Adding an item stores its quantity and price")
    void addItemAddsItem() {
        cart.addItem("Pen", 50.0, 2);
        assertAll("one item added",
                () -> assertEquals(2, cart.getItemCount()),
                () -> assertEquals(100.0, cart.getTotal(), 0.001));
    }

    @Test
    @DisplayName("TC-02 Adding the same item again increases its quantity")
    void addingSameItemIncreasesQuantity() {
        cart.addItem("Pen", 50.0, 2);
        cart.addItem("Pen", 50.0, 3);
        assertAll("same item added twice",
                () -> assertEquals(5, cart.getItemCount()),
                () -> assertEquals(250.0, cart.getTotal(), 0.001));
    }

    @ParameterizedTest(name = "TC-03 addItem(\"{0}\", {1}, {2}) is rejected")
    @CsvSource({
        "'', 100.0, 1",
        "'   ', 100.0, 1",
        "Pen, 0.0, 1",
        "Pen, -10.0, 1",
        "Pen, 100.0, 0",
        "Pen, 100.0, -1"
    })
    void invalidItemThrowsException(String name, double price, int quantity) {
        assertThrows(IllegalArgumentException.class,
                () -> cart.addItem(name, price, quantity));
    }

    @Test
    @DisplayName("TC-04 A null item name is rejected")
    void nullNameThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> cart.addItem(null, 100.0, 1));
    }

    @Test
    @DisplayName("TC-05 Total is the sum of price x quantity")
    void totalIsSumOfPriceTimesQuantity() {
        cart.addItem("Pen", 100.0, 2);
        cart.addItem("Book", 50.0, 1);
        assertEquals(250.0, cart.getTotal(), 0.001);
    }

    @Test
    @DisplayName("TC-06 An empty cart has total 0 and count 0")
    void emptyCartHasZeroTotal() {
        assertAll("empty cart",
                () -> assertEquals(0.0, cart.getTotal(), 0.001),
                () -> assertEquals(0, cart.getItemCount()));
    }

    @ParameterizedTest(name = "TC-07 discount {0}% gives total {1}")
    @CsvSource({
        "0, 250.0",
        "1, 247.5",
        "25, 187.5",
        "49, 127.5",
        "50, 125.0"
    })
    void validDiscountReducesTotal(int percent, double expectedTotal) {
        cart.addItem("Pen", 100.0, 2);
        cart.addItem("Book", 50.0, 1);
        cart.applyDiscount(percent);
        assertEquals(expectedTotal, cart.getTotal(), 0.001);
    }

    @ParameterizedTest(name = "TC-08 discount {0}% is rejected")
    @CsvSource({
        "-1",
        "51",
        "100"
    })
    void invalidDiscountThrowsException(int percent) {
        assertThrows(IllegalArgumentException.class,
                () -> cart.applyDiscount(percent));
    }

    @Test
    @DisplayName("TC-09 Removing an item in the cart returns true")
    void removeExistingItemReturnsTrue() {
        cart.addItem("Pen", 100.0, 2);
        cart.addItem("Book", 50.0, 1);
        boolean removed = cart.removeItem("Pen");
        assertAll("item removed",
                () -> assertTrue(removed),
                () -> assertEquals(1, cart.getItemCount()),
                () -> assertEquals(50.0, cart.getTotal(), 0.001));
    }

    @Test
    @DisplayName("TC-10 Removing an item not in the cart returns false")
    void removeMissingItemReturnsFalse() {
        cart.addItem("Pen", 100.0, 2);
        assertAll("nothing removed",
                () -> assertFalse(cart.removeItem("Laptop")),
                () -> assertEquals(2, cart.getItemCount()));
    }

    @Test
    @DisplayName("TC-11 Item count is the total quantity of all items")
    void itemCountIsTotalQuantity() {
        cart.addItem("Pen", 100.0, 2);
        cart.addItem("Book", 50.0, 3);
        cart.addItem("Pen", 100.0, 1);
        assertEquals(6, cart.getItemCount());
    }
}
