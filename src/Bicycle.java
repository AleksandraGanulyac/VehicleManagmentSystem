public class Bicycle extends Vehicle{
    private int numberOfGears;
    private boolean hasBasket;

    Bicycle(String brand, String model, int year, int maxSpeed, int numberOfGears, boolean hasBasket){
        this.hasBasket = hasBasket;
        this.numberOfGears = numberOfGears;
        super(brand, model, year, maxSpeed);
    }
}
