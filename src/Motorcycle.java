/**
 * Project: Lab 1
 * Purpose Details: Motorcycle
 * Course: IST 242
 */
public class Motorcycle {

    /**
     * Brand of the motorcycle
     */
    private Brand brand;

    /**
     * Color of the motorcycle
     */
    private String color;

    /**
     * Size of the motorcycle
     */
    private double size;

    /**
     * Frame of the motorcycle
     */
    private Frame frame;

    /**
     * Wheels of the motorcycle
     */
    private Wheel[] wheels;

    /**
     * Engine of the motorcycle
     */
    private Engine engine;

    /**
     * Constructor that builds a motorcycle
     *
     * @param brand motorcycle brand
     * @param color motorcycle color
     * @param size motorcycle size
     * @param frameMaterial frame material
     * @param wheelSize wheel size
     * @param engineCc engine CC
     * @param engineHp engine horsepower
     */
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

        this.engine = new Engine(engineCc, engineHp);
    }

    /**
     * Returns the motorcycle brand
     *
     * @return brand
     */
    public Brand getBrand() {
        return brand;
    }

    /**
     * Returns the motorcycle color
     *
     * @return color
     */
    public String getColor() {
        return color;
    }

    /**
     * Returns the frame material
     *
     * @return frame material
     */
    public Material getFrameMaterial() {
        return frame.getMaterial();
    }

    /**
     * Returns the wheel size
     *
     * @return wheel size
     */
    public double getWheelSize() {
        return wheels[0].getSize();
    }

    /**
     * Starts the motorcycle
     */
    public void start() {
        System.out.println("Motorcycle started!");
    }

    /**
     * Stops the motorcycle
     */
    public void stop() {
        System.out.println("Motorcycle stopped.");
    }
}
