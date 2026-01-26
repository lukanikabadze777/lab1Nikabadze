public class Motorcycle {
    private Brand brand;
    private String color;
    private double size;
    private Frame frame;
    private Wheel[] wheels;
    private Engin engine;

    public Motorcycle(Brand brand, String color, double size,
                      Material frameMaterial, double wheelSize,
                      int engineCc, int engineHp) {

        this.brand = brand;
        this.color = color;
        this.size = size;

        this.frame = new Frame(frameMaterial);

        this.wheels = new Wheel[2];
        this.wheels[0] = new Wheel(wheelSize);
        this.wheels[1] = new Wheel(wheelSize);

        this.engine = new Engin(engineCc, engineHp); }

    public Brand getBrand() { return brand; }

    public void setBrand(Brand brand) { this.brand = brand; }

    public String getColor() { return color; }

    public void setColor(String color) { this.color = color; }

    public double getSize() { return size; }

    public void setSize(double size) { this.size = size; }

    public Material getFrameMaterial() { return frame.getMaterial(); }

    public double getWheelSize() { return wheels[0].getSize(); }

    public int getEngineCc() { return engine.getCc(); }

    public int getEngineHp() { return engine.getHp(); }

    public void start() {
        System.out.println("Motorcycle started!"); }

    public void stop() {
        System.out.println("Motorcycle stopped."); }
}
