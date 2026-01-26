/**
 * Project: Lab 1
 * Purpose Details: Motorcycle frame
 * Course: IST 242
 */
public class Frame {

    /**
     * Material of the frame
     */
    private Material material;

    /**
     * Constructor that sets the frame material
     *
     * @param material material used for the frame
     */
    public Frame(Material material) {
        this.material = material;
    }

    /**
     * Returns the frame material
     *
     * @return frame material
     */
    public Material getMaterial() {
        return material;
    }

    /**
     * Sets the frame material
     *
     * @param material new frame material
     */
    public void setMaterial(Material material) {
        this.material = material;
    }
}
