public class Motorcycle extends Vehicle{
    private int engineVolume;
    private  boolean hasSidecar;

    Motorcycle(String brand, String model, int year, int maxSpeed, int engineVolume, boolean hasSidecar){
        super(brand, model, year, maxSpeed);
        this.engineVolume = engineVolume;
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Объем двигателя: " + engineVolume);
        System.out.println("Наличие дополнительной корзинки: " + hasSidecar);
        System.out.println();
    }

    @Override
    public void move(){
        System.out.println("Мотоцикл едет");
    }
}
