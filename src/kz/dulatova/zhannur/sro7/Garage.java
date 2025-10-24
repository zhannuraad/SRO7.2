package kz.dulatova.zhannur.sro7;

import java.util.*;

public class Garage<T extends Vehicle> {
    private List<T> vehicles = new ArrayList<>();

    public void addVehicle(T vehicle) throws GarageFullException {
        if (vehicles.size() >= 10) {
            throw new GarageFullException("Гараж переполнен! Нельзя добавить больше 10 машин.");
        }
        vehicles.add(vehicle);
        System.out.println(" Добавлено: " + vehicle);
    }

    public void removeVehicle(T vehicle) {
        vehicles.remove(vehicle);
        System.out.println(" Удалено: " + vehicle);
    }

    public void printAll() {
        if (vehicles.isEmpty()) {
            System.out.println("Гараж пуст.");
            return;
        }
        System.out.println(" Содержимое гаража:");
        for (T v : vehicles) {
            System.out.println(v);
        }
    }
}

