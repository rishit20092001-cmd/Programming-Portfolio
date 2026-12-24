
public class Pet {

    private String name;
    private int age;
    private int hunger;
    private int happiness;

    public Pet(String name, int age) {
        this.name = name;
        this.age = age;
        this.hunger = 50;
        this.happiness = 50;
    }

    public Pet(String name) {
        this(name, 0);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getHunger() {
        return hunger;
    }

    public int getHappiness() {
        return happiness;
    }

    public void feed() {
        hunger -= 20;

        if (hunger < 0) {
            hunger = 0;
        }
    }

    public void play() {
        happiness += 15;
        hunger += 10;

        if (happiness > 100) {
            happiness = 100;
        }

        if (hunger > 100) {
            hunger = 100;
        }
    }

    public String toString() {
        return name + " (age " + age + ") hunger:" + hunger + " mood:" + happiness;
    }
}
