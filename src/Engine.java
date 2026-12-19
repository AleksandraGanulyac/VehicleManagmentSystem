public class Engine {
    private String Type;
    private int Power;
    double Volume;

    Engine(String type, int Power, double Volume){
        this.Type = type;
        this.Power = Power;
        this.Volume = Volume;
    }

    public void displayInfo(){
        System.out.println("Тип: " + Type);
        System.out.println("Мощность: " + Power);
        System.out.println("Объем: " + Volume);
    }
}
