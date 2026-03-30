public class Refrigerator extends Appliance{
    private int temperature;

    public Refrigerator(String brand, int temperature) {
        super(brand);
        this.temperature = temperature;

    }
    @Override
    public void operate(){
        System.out.println("The " + brand + " refrigerator is now cooling the food items");
    }
}
