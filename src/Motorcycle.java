public class Motorcycle extends Vehicle{
    private int engineVolume;
    private  boolean hasSidecar;

    Motorcycle(String brand, String model, int year, int maxSpeed, int engineVolume, boolean hasSidecar){
        this.engineVolume = engineVolume;
        this.hasSidecar = hasSidecar;

        super(brand, model, year, maxSpeed);
    }
}
