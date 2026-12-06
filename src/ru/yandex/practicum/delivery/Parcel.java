package ru.yandex.practicum.delivery;

public abstract class Parcel {
    private String description;
    private String deliveryAddress;
    private int weight;
    private int sendDay;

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

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public void setSendDay(int sendDay) {
        this.sendDay = sendDay;
    }
}
