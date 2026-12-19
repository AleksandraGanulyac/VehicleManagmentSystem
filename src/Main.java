import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        Car car = new Car("Toyota", "camry", 2026, 250, 4, "Топливо", "Двигатель внутреннего сгорания", 1000, 600);
        Bicycle bicycle = new Bicycle("sfs", "sd", 2026, 35, 12, false);
        Motorcycle motorcycle = new Motorcycle("dfgd", "sdf", 2025, 233, 132, false);

        List<Vehicle> vehicles = new ArrayList<>();

        vehicles.add(car);
        vehicles.add(bicycle);
        vehicles.add(motorcycle);

        for(Vehicle vehicle:vehicles){
            vehicle.displayInfo();
            vehicle.move();
        }

    }
}
