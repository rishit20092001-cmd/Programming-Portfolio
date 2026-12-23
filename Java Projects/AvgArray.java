// Calculates the average of all elements in an integer array.
// Returns 0.0 if the array is empty.

public class AverageInts {

    public static double averageInts(int[] arr) {
        if (arr.length == 0) {
            return 0.0;
        }

        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        return (double) sum / arr.length;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Average: " + averageInts(numbers));
    }
}
