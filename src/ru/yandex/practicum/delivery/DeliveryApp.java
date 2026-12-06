package ru.yandex.practicum.delivery;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static final int BOX_MAX_WEIGHT = 100;

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<Trackable> trackableParcels = new ArrayList<>();

    private static ParcelBox<StandardParcel> standardBox = new ParcelBox<>(BOX_MAX_WEIGHT);
    private static ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(BOX_MAX_WEIGHT);
    private static ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(BOX_MAX_WEIGHT);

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
                    reportStatuses();
                    break;
                case 5:
                    showBoxContent();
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
        System.out.println("4 — Обновить местоположение отслеживаемых посылок");
        System.out.println("5 — Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    private static void addParcel() {
        System.out.println("Тип посылки: 1 — стандартная, 2 — хрупкая, 3 — скоропортящаяся");
        int type = Integer.parseInt(scanner.nextLine());
        if (type < 1 || type > 3) {
            System.out.println("Неверный тип посылки.");
            return;
        }

        System.out.println("Описание:");
        String description = scanner.nextLine();
        System.out.println("Вес:");
        int weight = Integer.parseInt(scanner.nextLine());
        System.out.println("Адрес доставки:");
        String address = scanner.nextLine();
        System.out.println("День отправки:");
        int sendDay = Integer.parseInt(scanner.nextLine());

        boolean added;
        switch (type) {
            case 1:
                StandardParcel sp = new StandardParcel(description, weight, address, sendDay);
                added = standardBox.addParcel(sp);
                if (added) {
                    allParcels.add(sp);
                }
                break;
            case 2:
                FragileParcel fp = new FragileParcel(description, weight, address, sendDay);
                added = fragileBox.addParcel(fp);
                if (added) {
                    allParcels.add(fp);
                    trackableParcels.add(fp);
                }
                break;
            default:
                System.out.println("Срок хранения (дней):");
                int ttl = Integer.parseInt(scanner.nextLine());
                PerishableParcel pp = new PerishableParcel(description, weight, address, sendDay, ttl);
                added = perishableBox.addParcel(pp);
                if (added) {
                    allParcels.add(pp);
                }
        }

        if (added) {
            System.out.println("Посылка добавлена.");
        }
    }

    private static void sendParcels() {
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        int total = 0;
        for (Parcel parcel : allParcels) {
            total += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость доставки: " + total);
    }

    private static void reportStatuses() {
        if (trackableParcels.isEmpty()) {
            System.out.println("Нет посылок с трекингом.");
            return;
        }
        System.out.println("Новое местоположение:");
        String location = scanner.nextLine();
        for (Trackable t : trackableParcels) {
            t.reportStatus(location);
        }
    }

    private static void showBoxContent() {
        System.out.println("Коробка: 1 — стандартные, 2 — хрупкие, 3 — скоропортящиеся");
        int type = Integer.parseInt(scanner.nextLine());
        List<? extends Parcel> list;
        switch (type) {
            case 1: list = standardBox.getAllParcels(); break;
            case 2: list = fragileBox.getAllParcels(); break;
            case 3: list = perishableBox.getAllParcels(); break;
            default:
                System.out.println("Неверный выбор.");
                return;
        }
        if (list.isEmpty()) {
            System.out.println("Коробка пуста.");
            return;
        }
        for (Parcel p : list) {
            System.out.println("- " + p.getDescription());
        }
    }
}