/**
 * Project: Lab 1
 * Purpose Details: Brand of the motorcycle
 * Course: IST 242
 */
// Brand.java
public class Brand {
    private String name;
    /**
     * Name of the motorcycle brand
     */
    public Brand(String name) {
        this.name = name;
    }
/**
 * Constructor that sets the brand name
 **
 @param name the name of the brand
 *      */
    public String getName() {
        return name;
    }
    /**
     * Returns the brand name
     *
     * @return brand name
     */
    public void setName(String name) {
        this.name = name;
    }
}
