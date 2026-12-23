// Counts the number of odd elements in an integer array.
// Returns the total odd element count.

public class CountOddElements {

    public static int countOddElements(int[] arr) {
        int oddCount = 0;

        for (int num : arr) {
            if (num % 2 != 0) {
                oddCount++;
            }
        }

        return oddCount;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7};

        System.out.println("Number of odd elements: " + countOddElements(numbers));
    }
}
