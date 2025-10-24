package kz.dulatova.zhannur.sro7;

public class Bus extends Vehicle implements Serviceable {
    private int seats;

    public Bus(String brand, String model, int year, int seats) {
        super(brand, model, year);
        this.seats = seats;
    }

    @Override
    public void startEngine() {
        System.out.println("🚌 Автобус " + brand + " завёлся!");
    }

    public void service() {
        System.out.println("🔧 Обслуживание автобуса " + brand);
    }
}

