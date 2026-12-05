package ru.yandex.practicum.delivery;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DeliveryCostTest {
    private final StandardParcel standardParcel = new StandardParcel("Книга", "Москва", 5, 1);
    private final FragileParcel fragileParcel = new FragileParcel("Ваза", "Клин", 5, 1);
    private final PerishableParcel perishableParcel = new PerishableParcel("Молоко", "Тверь", 5, 1, 3);


    @Test
    public void shouldCalculateStandardParcelCost() {
        assertEquals(10, standardParcel.calculateDeliveryCost());
    }

    @Test
    public void shouldCalculateFragileParcelCost() {
        assertEquals(20, fragileParcel.calculateDeliveryCost());
    }

    @Test
    public void shouldCalculatePerishableParcelCost() {
        assertEquals(15, perishableParcel.calculateDeliveryCost());
    }


}
