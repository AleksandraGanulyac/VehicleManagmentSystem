public class Car extends Vehicle{
    private int numberOfDoor;
    private String fuelType;
    private Engine engine;

    Car(String brand, String model, int year, int maxSpeed, int numberOfDoor, String fuelType, String TypeOFEngine, int Power, double Volume){
        super(brand, model, year, maxSpeed);
        this.numberOfDoor = numberOfDoor;
        this.fuelType = fuelType;

        this.engine = new Engine(TypeOFEngine, Power, Volume);
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Количество дверей: " + numberOfDoor);
        System.out.println("Тип топлива: " + fuelType);
        System.out.println();

        engine.displayInfo();
        System.out.println();
    }

    @Override
    public void move(){
        System.out.println("Машина едет");
        System.out.println();
    }
}
