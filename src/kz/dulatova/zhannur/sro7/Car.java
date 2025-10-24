package kz.dulatova.zhannur.sro7;

public class Car extends Vehicle implements Serviceable {
    private String fuelType;

    public Car(String brand, String model, int year, String fuelType) {
        super(brand, model, year);
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(" Машина " + brand + " завелась!");
    }

    public void service() {
        System.out.println("Обслуживание машины " + brand);
    }
}

