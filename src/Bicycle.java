public class Bicycle extends Vehicle{
    private int numberOfGears;
    private boolean hasBasket;

    Bicycle(String brand, String model, int year, int maxSpeed, int numberOfGears, boolean hasBasket){
        super(brand, model, year, maxSpeed);
        this.hasBasket = hasBasket;
        this.numberOfGears = numberOfGears;

    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Наличие корзинки: " + hasBasket);
        System.out.println();
    }

    @Override
    public void move(){
        System.out.println("Велосипед едет");
        System.out.println();
    }
}
