
public class Main {

    public static void main(String[] args) {

        // Create five pets
        Pet[] shelter = {
            new Pet("Rex", 2),
            new Pet("Bella", 3),
            new Pet("Charlie", 1),
            new Pet("Max", 4),
            new Pet("Luna", 2)
        };

        // Display all pets
        System.out.println("===== PET SHELTER =====");

        for (Pet pet : shelter) {
            System.out.println(pet);
        }

        // Find the hungriest pet
        Pet hungryPet = Shelter.hungriest(shelter);

        System.out.println("\nHungriest pet: " + hungryPet.getName());

        // Calculate average happiness
        double average = Shelter.averageHappiness(shelter);

        System.out.println("Average happiness: " + average);

        // Feed the hungriest pet
        hungryPet.feed();

        System.out.println("\nAfter feeding " + hungryPet.getName() + ":");
        System.out.println(hungryPet);

        // Search for a pet
        int index = Shelter.findByName(shelter, "Luna");

        if (index != -1) {
            System.out.println("\nFound Luna at index " + index);
        } else {
            System.out.println("\nPet not found.");
        }
    }
}
