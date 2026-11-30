package week2;

public interface Animal {
    public  static final String KINGDOM = "Animalia";

    public static String getKingdom() {
        return KINGDOM;
    }

    public abstract void speak();
}