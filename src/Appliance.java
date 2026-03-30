public abstract class Appliance {
    protected String brand;

    public Appliance(String brand) {
        this.brand = brand;
    }
    public void plugin(){
        System.out.println(brand + " appliance is now plugged into the power outlet");
    }
    public abstract void operate();
}
