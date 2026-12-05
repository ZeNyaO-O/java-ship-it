package ru.yandex.practicum.delivery;

public abstract class Parcel {
    private final String description;
    private final String deliveryAddress;
    private final int weight;
    private final int sendDay;

    protected Parcel(String description, String deliveryAddress, int weight, int sendDay) {
        this.description = description;
        this.deliveryAddress = deliveryAddress;
        this.weight = weight;
        this.sendDay = sendDay;
    }

    public String getDescription() {
        return description;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public int getWeight() {
        return weight;
    }

    public int getSendDay() {
        return sendDay;
    }

    public void packageItem() {
        System.out.println("Посылка " + getDescription() + " упакована");
    }

    public void deliver() {
        System.out.println("Посылка " + getDescription() + " доставлена по адресу " + getDeliveryAddress());
    }

    public int calculateDeliveryCost() {
        return getBaseCost() * getWeight();
    }

    protected abstract int getBaseCost();
}
