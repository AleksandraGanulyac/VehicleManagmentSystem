public class Car extends Vehicle{
    private int numberOfDoor;
    private String fuelType;

    Car(String brand, String model, int year, int maxSpeed, int numberOfDoor, String fuelType){
        this.numberOfDoor = numberOfDoor;
        this.fuelType = fuelType;

        super(brand, model, year, maxSpeed);
    }

    @Override
    public void displayInfo(){
        System.out.println("Марка: " + brand);
        System.out.println("Модель: " + model);
        System.out.println("Год выпуска: " + year);
        System.out.println("Максимальная скорость: " + maxSpeed);
        System.out.println("Количество дверей: " + numberOfDoor);
        System.out.println("Тип топлива: " + fuelType);
    }

    @Override
    public void move(){
        System.out.println("Машина едет");
    }
}
