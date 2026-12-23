// Checks whether every element in an integer array is even.
// Returns false immediately if an odd element is found.

public class AllElementsEven {

    public static boolean allElementsEven(int[] arr) {
        for (int num : arr) {
            if (num % 2 != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int[] numbers = {2, 4, 6, 8, 10};

        System.out.println("All elements even: " + allElementsEven(numbers));
    }
}
