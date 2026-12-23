// Divides a double array into non-overlapping groups of three elements.
// Prints the sum of each group, including any remaining groups of one or two elements.

public class PrintNonOverlappingTripleSums {

    public static void printNonOverlappingTripleSums(double[] array) {
        for (int i = 0; i < array.length; i += 3) {
            if (i + 2 < array.length) {
                double sum = array[i] + array[i + 1] + array[i + 2];

                System.out.println(array[i] + " + " + array[i + 1] + " + "
                        + array[i + 2] + " = " + sum);

            } else if (i + 1 < array.length) {
                double sum = array[i] + array[i + 1];

                System.out.println(array[i] + " + " + array[i + 1]
                        + " = " + sum);

            } else {
                System.out.println(array[i] + " = " + array[i]);
            }
        }
    }

    public static void main(String[] args) {
        double[] numbers = {1.5, 2.5, 3.0, 4.0, 5.0, 6.0, 7.5};

        printNonOverlappingTripleSums(numbers);
    }
}
