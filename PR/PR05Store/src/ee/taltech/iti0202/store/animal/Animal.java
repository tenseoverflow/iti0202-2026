package ee.taltech.iti0202.store.animal;

public abstract class Animal {
    private String color;

    protected Animal(final String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(final String color) {
        this.color = color;
    }

    public enum Type {
        HIROLA, TARANTULA, WOMBAT
    }
}
