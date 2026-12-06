package ru.yandex.practicum.delivery;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParcelBoxTest {
    private ParcelBox<StandardParcel> parcelBox;

    @BeforeEach
    public void setUp() {
        parcelBox = new ParcelBox<>(10);
    }

    @Test
    public void shouldAddParcelBelowWeightLimit() {
        StandardParcel standardParcel = new StandardParcel("Книга", "Москва", 9, 1);
        parcelBox.addParcel(standardParcel);
        assertEquals(1, parcelBox.getAllParcels().size());
    }

    @Test
    public void shouldAddParcelAtWeightLimit() {
        StandardParcel standardParcel = new StandardParcel("Книга", "Москва", 10, 1);
        parcelBox.addParcel(standardParcel);
        assertEquals(1, parcelBox.getAllParcels().size());
    }

    @Test
    public void shouldNotAddParcelAboveWeightLimit() {
        StandardParcel standardParcel = new StandardParcel("Книга", "Москва", 11, 1);
        parcelBox.addParcel(standardParcel);
        assertEquals(0, parcelBox.getAllParcels().size());
    }
}
