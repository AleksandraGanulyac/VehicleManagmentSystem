public class Car extends Vehicle{
    private int numberOfDoor;
    private String fuelType;

    Car(String brand, String model, int year, int maxSpeed, int numberOfDoor, String fuelType){
        this.numberOfDoor = numberOfDoor;
        this.fuelType = fuelType;

        super(brand, model, year, maxSpeed);
    }
}
