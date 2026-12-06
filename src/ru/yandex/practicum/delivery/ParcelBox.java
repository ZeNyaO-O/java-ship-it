package ru.yandex.practicum.delivery;

import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    private int maxWeight;
    private int currentWeight;

    private final List<T> parcels = new ArrayList<>();

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public void addParcel(T parcel) {
        int weight = parcel.getWeight();
        if (maxWeight >= (weight + currentWeight)) {
            currentWeight += weight;
            parcels.add(parcel);
            System.out.println("Посылка помещена в коробку");
        } else {
            System.out.println("Превышен максимальный вес коробки. Посылка не помещена в нее");
        }
    }

    public List<T> getAllParcels() {
        return parcels;
    }

    public void setMaxWeight(int maxWeight) {
        this.maxWeight = maxWeight;
    }
}
