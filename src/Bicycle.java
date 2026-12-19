public class Bicycle extends Vehicle{
    private int numberOfGears;
    private boolean hasBasket;

    Bicycle(String brand, String model, int year, int maxSpeed, int numberOfGears, boolean hasBasket){
        this.hasBasket = hasBasket;
        this.numberOfGears = numberOfGears;
        super(brand, model, year, maxSpeed);
    }

    @Override
    public void displayInfo(){
        System.out.println("Марка: " + brand);
        System.out.println("Модель: " + model);
        System.out.println("Год выпуска: " + year);
        System.out.println("Максимальная скорость: " + maxSpeed);
        System.out.println("Количество передач: " + numberOfGears);
        System.out.println("Наличие корзинки: " + hasBasket);
    }

    @Override
    public void move(){
        System.out.println("Велосипед едет");
        System.out.println();
    }
}
