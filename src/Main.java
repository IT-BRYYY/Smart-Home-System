public class Main {
    public static void main(String[]args){
        // MARK BRYAN PRIETO / ITM6M3
        SmartLight light = new SmartLight("Samsung", 50);
        light.plugin();
        light.setBrightness(120);
        light.setBrightness(75);
        light.operate();

        System.out.println("---");

        Refrigerator fridge = new Refrigerator("LG", 4);
        fridge.plugin();
        fridge.operate();
    }
}