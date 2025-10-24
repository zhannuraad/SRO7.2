package kz.dulatova.zhannur.sro7;

public class Truck extends Vehicle implements Serviceable {
    private double capacity;

    public Truck(String brand, String model, int year, double capacity) {
        super(brand, model, year);
        this.capacity = capacity;
    }

    @Override
    public void startEngine() {
        System.out.println(" Грузовик " + brand + " завёлся!");
    }

    public void service() {
        System.out.println(" Обслуживание грузовика " + brand);
    }
}

