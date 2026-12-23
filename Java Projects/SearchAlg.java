// Searches an integer array for the value 67 using linear search.
// Returns whether the value was found and its index.

public class FindSixtySeven {

    public static class SearchResult {
        public final boolean found;
        public final int index;

        public SearchResult(boolean found, int index) {
            this.found = found;
            this.index = index;
        }
    }

    public static SearchResult findSixtySeven(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 67) {
                return new SearchResult(true, i);
            }
        }

        return new SearchResult(false, -1);
    }

    public static void main(String[] args) {
        int[] numbers = {12, 34, 56, 67, 89};

        SearchResult result = findSixtySeven(numbers);

        System.out.println("Found: " + result.found);
        System.out.println("Index: " + result.index);
    }
}
