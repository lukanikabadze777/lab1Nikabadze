/**
 * Project: Lab 1
 * Purpose Details: Motorcycle wheel
 * Course: IST 242
 */
public class Wheel {

    /**
     * Size of the wheel
     */
    private double size;

    /**
     * Constructor that sets the wheel size
     *
     * @param size wheel size
     */
    public Wheel(double size) {
        this.size = size;
    }

    /**
     * Returns the wheel size
     *
     * @return wheel size
     */
    public double getSize() {
        return size;
    }

    /**
     * Sets the wheel size
     *
     * @param size new wheel size
     */
    public void setSize(double size) {
        this.size = size;
    }
}
