// Calculates the sum of all elements in a double array using an enhanced for loop.

public class SumDoubles {

    public static double sumDoubles(double[] arr) {
        double sum = 0.0;

        for (double num : arr) {
            sum += num;
        }

        return sum;
    }

    public static void main(String[] args) {
        double[] numbers = {2.5, 4.5, 3.0, 7.0};

        System.out.println("Sum: " + sumDoubles(numbers));
    }
}
