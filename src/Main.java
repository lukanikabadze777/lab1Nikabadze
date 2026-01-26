/**
 * Project: Lab 1
 * Purpose Details: Main test class
 * Course: IST 242
 */
public class Main {

        /**
         * Program entry point
         *
         * @param args command-line arguments
         */
    public static void main(String[] args) {

        Motorcycle motorcycle1 =
                new Motorcycle(new Brand("BMW"), "Red", 31.0,
                        Material.STAINLESS_STEEL, 17.0, 600, 100);

        Motorcycle motorcycle2 =
                new Motorcycle(new Brand("Harley"), "Black", 32.5,
                        Material.CHROMOLY_STEEL, 18.0, 1200, 180);

        Motorcycle motorcycle3 =
                new Motorcycle(new Brand("Indian"), "Blue", 30.0,
                        Material.CARBON_STEEL, 19.0, 1000, 150);

        Motorcycle motorcycle4 =
                new Motorcycle(new Brand("BMW"), "White", 29.5,
                        Material.HIGH_CARBON_STEEL, 16.5, 800, 120);

        System.out.println("Brand: " + motorcycle1.getBrand().getName());
        System.out.println("Color: " + motorcycle1.getColor());
        System.out.println("Frame Material: " + motorcycle1.getFrameMaterial());
        System.out.println("Wheel Size: " + motorcycle1.getWheelSize());
        System.out.println();

        System.out.println("Brand: " + motorcycle2.getBrand().getName());
        System.out.println("Color: " + motorcycle2.getColor());
        System.out.println("Frame Material: " + motorcycle2.getFrameMaterial());
        System.out.println("Wheel Size: " + motorcycle2.getWheelSize());
        System.out.println();

        System.out.println("Brand: " + motorcycle3.getBrand().getName());
        System.out.println("Color: " + motorcycle3.getColor());
        System.out.println("Frame Material: " + motorcycle3.getFrameMaterial());
        System.out.println("Wheel Size: " + motorcycle3.getWheelSize());
        System.out.println();

        System.out.println("Brand: " + motorcycle4.getBrand().getName());
        System.out.println("Color: " + motorcycle4.getColor());
        System.out.println("Frame Material: " + motorcycle4.getFrameMaterial());
        System.out.println("Wheel Size: " + motorcycle4.getWheelSize());

        motorcycle1.start();
        motorcycle1.stop();
    }
}
