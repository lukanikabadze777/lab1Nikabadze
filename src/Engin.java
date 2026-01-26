/**
 * Project: Lab 1
 * Purpose Details: Motorcycle engine
 * Course: IST 242
 */
class Engin {
    private int cc;
    private int hp;

    public Engin(int cc, int hp) {
        this.cc = cc;
        this.hp = hp;
    }

    public int getCc() {
        return cc;
    }

    public void setCc(int cc) {
        this.cc = cc;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }
}
