package kz.dulatova.zhannur.sro7;

public class MainAutoPark {
    public static void main(String[] args) {
        try {
            Garage<Car> carGarage = new Garage<>();
            Garage<Truck> truckGarage = new Garage<>();

            Car car1 = new Car("Toyota", "Camry", 2020, "Бензин");
            Car car2 = new Car("Tesla", "Model 3", 2022, "Электро");
            Truck truck1 = new Truck("Volvo", "FH16", 2019, 20000);

            carGarage.addVehicle(car1);
            carGarage.addVehicle(car2);
            truckGarage.addVehicle(truck1);

            System.out.println("\n=== Автопарк ===");
            carGarage.printAll();
            truckGarage.printAll();

            System.out.println("\n=== Обслуживание ===");
            car1.service();
            truck1.service();

        } catch (GarageFullException e) {
            System.out.println(" Ошибка: " + e.getMessage());
        }
    }
}

