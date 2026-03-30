public class SmartLight extends Appliance{
    private int brightness;

    public SmartLight(String brand, int initialBrightness){
        super(brand);
        setBrightness(initialBrightness);
    }
    public int getBrightness() {
        return brightness;
    }

    public void setBrightness(int value){
        if(value < 0 || value > 100){
            System.out.println("Error: Brightness must be between 0 and 100.");
        }else{
            brightness = value;
        }
    }
    @Override
    public void operate(){
        System.out.println("The " + brand + " smart light is shining at " + brightness + "% brightness.");
    }
}
