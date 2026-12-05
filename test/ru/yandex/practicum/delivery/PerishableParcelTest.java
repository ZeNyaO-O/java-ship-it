package ru.yandex.practicum.delivery;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class PerishableParcelTest {
    private final PerishableParcel perishableParcel = new PerishableParcel("Молоко", "Тверь", 5, 1, 3);

    @Test
    public void shouldNotBeExpiredBeforeDeadline() {
        assertFalse(perishableParcel.isExpired(3));
    }

    @Test
    public void shouldNotBeExpiredOnDeadline() {
        assertFalse(perishableParcel.isExpired(4));
    }

    @Test
    public void shouldBeExpiredAfterDeadline() {
        assertTrue(perishableParcel.isExpired(5));
    }
}
