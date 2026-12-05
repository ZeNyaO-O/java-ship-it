package ru.yandex.practicum.delivery;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParcelBoxTest {
    private ParcelBox<StandardParcel> parcelBox;
    private final StandardParcel standardParcel = new StandardParcel("Книга", "Москва", 5, 1);

    @BeforeEach
    public void setUp() {
        parcelBox = new ParcelBox<>(10);
    }

    @Test
    public void shouldAddParcelBelowWeightLimit() {
        parcelBox.addParcel(standardParcel);
        assertEquals(1, parcelBox.getAllParcels().size());
    }

    @Test
    public void shouldAddParcelAtWeightLimit() {
        parcelBox.addParcel(standardParcel);
        parcelBox.addParcel(standardParcel);
        assertEquals(2, parcelBox.getAllParcels().size());
    }

    @Test
    public void shouldNotAddParcelAboveWeightLimit() {
        parcelBox.addParcel(standardParcel);
        parcelBox.addParcel(standardParcel);
        parcelBox.addParcel(standardParcel);
        assertEquals(2, parcelBox.getAllParcels().size());
    }
}
