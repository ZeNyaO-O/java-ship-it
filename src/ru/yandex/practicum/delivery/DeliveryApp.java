package ru.yandex.practicum.delivery;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final List<Trackable> trackables = new ArrayList<>();
    private static final ParcelBox<StandardParcel> standardParcelBox = new ParcelBox<>(10);
    private static final ParcelBox<FragileParcel> fragileParcelBox = new ParcelBox<>(13);
    private static final ParcelBox<PerishableParcel> perishableParcelBox = new ParcelBox<>(15);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    updateLocation();
                    break;
                case 5:
                    showBoxContents();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 - Отслеживание посылок");
        System.out.println("5 - Просмотр содержимого коробок");
        System.out.println("0 — Завершить");
    }

    private static void typeParcelMenu() {
        System.out.println("Выберите тип посылки:");
        System.out.println("1 - Стандартная");
        System.out.println("2 - Хрупкая");
        System.out.println("3 - Скоропортящаяся");
        System.out.println();
        System.out.println("Введите номер:");
    }

    private static void addParcel() {
        int typeParcel;
        typeParcelMenu();
        while (true) {
            typeParcel = Integer.parseInt(scanner.nextLine());
            if (typeParcel >= 1 && typeParcel <= 3) {
                break;
            }
            System.out.println("Неизвестный тип посылки. Выберите еще раз:");
        }
        System.out.println("Введите описание посылки:");
        String description = scanner.nextLine();
        System.out.println("Введите адрес доставки:");
        String deliveryAddress = scanner.nextLine();
        System.out.println("Укажите вес посылки:");
        int weight = Integer.parseInt(scanner.nextLine());
        System.out.println("Укажите день отправления (число месяца):");
        int sendDay = Integer.parseInt(scanner.nextLine());
        Parcel parcel = null;
        switch (typeParcel) {
            case 1 -> {
                StandardParcel standardParcel = new StandardParcel(description, deliveryAddress, weight, sendDay);
                parcel = standardParcel;
                standardParcelBox.addParcel(standardParcel);
            }
            case 2 -> {
                FragileParcel fragileParcel = new FragileParcel(description, deliveryAddress, weight, sendDay);
                parcel = fragileParcel;
                trackables.add(fragileParcel);
                fragileParcelBox.addParcel(fragileParcel);
            }
            case 3 -> {
                System.out.println("Введите срок в днях, за который посылка испортится:");
                int timeToLive = Integer.parseInt(scanner.nextLine());
                PerishableParcel perishableParcel = new PerishableParcel(description, deliveryAddress, weight, sendDay, timeToLive);
                parcel = perishableParcel;
                perishableParcelBox.addParcel(perishableParcel);
            }
        }
        allParcels.add(parcel);
    }

    private static void sendParcels() {
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        int totalCosts = 0;
        for (Parcel parcel : allParcels) {
            totalCosts += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость всех доставок: " + totalCosts);
    }

    private static void updateLocation() {
        System.out.println("Введите новое местоположение посылок");
        String newLocation = scanner.nextLine();
        for (Trackable trackable : trackables) {
            trackable.reportStatus(newLocation);
        }
    }

    private static void showBoxContents() {
        List<? extends Parcel> selectedParcels;
        System.out.println("В какую коробку желаете заглянуть?");
        System.out.println("1 - Стандартную");
        System.out.println("2 - Хрупкую");
        System.out.println("3 - Скоропортящуюся");
        System.out.println();
        System.out.println("Введите номер:");
        int typeParcelBox = Integer.parseInt(scanner.nextLine());
        switch (typeParcelBox) {
            case 1 -> selectedParcels = standardParcelBox.getAllParcels();
            case 2 -> selectedParcels = fragileParcelBox.getAllParcels();
            case 3 -> selectedParcels = perishableParcelBox.getAllParcels();
            default -> {
                System.out.println("Нет такой коробки");
                return;
            }
        }
        for (Parcel parcel : selectedParcels) {
            System.out.println(parcel.getDescription());
        }
    }
}

