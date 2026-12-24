
public class Shelter {

    public static Pet hungriest(Pet[] shelter) {

        if (shelter.length == 0) {
            return null;
        }

        Pet hungriestPet = shelter[0];

        for (int i = 1; i < shelter.length; i++) {

            if (shelter[i].getHunger() > hungriestPet.getHunger()) {
                hungriestPet = shelter[i];
            }
        }

        return hungriestPet;
    }

    public static double averageHappiness(Pet[] shelter) {

        if (shelter.length == 0) {
            return 0.0;
        }

        int total = 0;

        for (Pet pet : shelter) {
            total += pet.getHappiness();
        }

        return (double) total / shelter.length;
    }

    public static int findByName(Pet[] shelter, String name) {

        for (int i = 0; i < shelter.length; i++) {

            if (shelter[i].getName().equals(name)) {
                return i;
            }
        }

        return -1;
    }
}
