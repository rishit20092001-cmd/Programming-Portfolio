// Checks whether an integer array contains at least one even element.
// Returns true if an even element exists and false otherwise.

public class HasEvenElement {

    public static boolean hasEvenElement(int[] arr) {
        for (int num : arr) {
            if (num % 2 == 0) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        int[] numbers = {3, 7, 9, 12, 15};

        System.out.println("Contains even element: " + hasEvenElement(numbers));
    }
}
