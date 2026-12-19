public class Main {
    public static void main(String[] args){
        Car car = new Car("Toyota", "camry", 2026, 250, 4, "Топливо", "Двигатель внутреннего сгорания", 1000, 600);
        car.displayInfo();
        car.move();

        Bicycle bicycle = new Bicycle("sfs", "sd", 2026, 35, 12, false);
        bicycle.displayInfo();
        bicycle.move();

        Motorcycle motorcycle = new Motorcycle("dfgd", "sdf", 2025, 233, 132, false);
        motorcycle.displayInfo();
        motorcycle.move();
    }
}
