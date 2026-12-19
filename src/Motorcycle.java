public class Motorcycle extends Vehicle{
    private int engineVolume;
    private  boolean hasSidecar;

    Motorcycle(String brand, String model, int year, int maxSpeed, int engineVolume, boolean hasSidecar){
        this.engineVolume = engineVolume;
        this.hasSidecar = hasSidecar;

        super(brand, model, year, maxSpeed);
    }

    @Override
    public void displayInfo(){
        System.out.println("Марка: " + brand);
        System.out.println("Модель: " + model);
        System.out.println("Год выпуска: " + year);
        System.out.println("Максимальная скорость: " + maxSpeed);
        System.out.println("Объем двигателя: " + engineVolume);
        System.out.println("Наличие дополнительной корзинки: " + hasSidecar);
    }

    @Override
    public void move(){
        System.out.println("Мотоцикл едет");
    }
}
