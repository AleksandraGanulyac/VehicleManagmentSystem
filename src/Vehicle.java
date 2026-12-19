import java.util.ArrayList;
import java.util.List;

public class Vehicle {
    protected String brand;
    protected String model;
    protected int year;
    protected int maxSpeed;
    Vehicle(String brand, String model, int year, int maxSpeed){
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.maxSpeed = maxSpeed;
    }

    public void displayInfo(){
        System.out.println("Марка: " + brand);
        System.out.println("Модель: " + model);
        System.out.println("Год выпуска: " + year);
        System.out.println("Максимальная скорость: " + maxSpeed);
    }

    public void move(){
        System.out.println("Движение: транспорт едет");
        System.out.println();
    }
}
