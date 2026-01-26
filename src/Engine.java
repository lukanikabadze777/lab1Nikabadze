/**
 * Project: Lab 1
 * Purpose Details: Motorcycle engine
 * Course: IST 242
 */
public class Engine {

    /**
     * Engine size in CC
     */
    private int cc;

    /**
     * Engine horsepower
     */
    private int hp;

    /**
     * Constructor that sets engine details
     *
     * @param cc engine size in CC
     * @param hp engine horsepower
     */
    public Engine(int cc, int hp) {
        this.cc = cc;
        this.hp = hp;
    }

    /**
     * Returns engine CC
     *
     * @return engine CC
     */
    public int getCc() {
        return cc;
    }

    /**
     * Sets engine CC
     *
     * @param cc new engine CC
     */
    public void setCc(int cc) {
        this.cc = cc;
    }

    /**
     * Returns engine horsepower
     *
     * @return engine horsepower
     */
    public int getHp() {
        return hp;
    }

    /**
     * Sets engine horsepower
     *
     * @param hp new horsepower value
     */
    public void setHp(int hp) {
        this.hp = hp;
    }
}
