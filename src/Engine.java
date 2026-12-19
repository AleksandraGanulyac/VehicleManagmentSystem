public class Engine {
    private String type;
    private int power;
    double volume;

    Engine(String type, int Power, double Volume){
        this.type = type;
        this.power = Power;
        this.volume = Volume;
    }

    public void displayInfo(){
        System.out.println("Тип: " + type);
        System.out.println("Мощность: " + power);
        System.out.println("Объем: " + volume);
    }
}
