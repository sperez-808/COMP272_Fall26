import java.util.Arrays;

public class Solutions {

    /**
     * Exercise 1: Return true if the planet can destroy all asteroids
     * in some collision order; otherwise return false.
     */
    public static boolean canDestroyAll(int mass, int[] asteroids) {

        // Create a copy so sorting does not change the original array
        int[] sorted = asteroids.clone();
        
        // Sort the asteroids in ascending order
            // Will let the planet to destroy smaller asteroids first and accumulate enough mass to destroy larger ones
        Arrays.sort(sorted);

        // Use long not int
            // The accumulated mass could eventually exceed the maximum value of an integer
        long planetMass = mass;

        // Iterate through each asteroid in ascending order
        for (int asteroid : sorted) {

            // Check whether the planet has enough mass to destroy the current asteroid
            if (planetMass < asteroid) {

                // Since this is the smallest remaining asteroid the planet cannot destroy any remaining asteroids
                return false;
            }

            // Ifn the collision suucceeds, add the asteroid's mass to the planet's current mass
            planetMass += asteroid;
        }

        // If the loop finishes without returning false, every asteroid was successfully destroyed
        return true;
    }

    /**
     * Exercise 2: Modify values in place using a modified merge sort.
     * Numbers divisible by k must come first in ascending order,
     * followed by the remaining numbers in ascending order.
     */
    public static void modifiedMergeSort(int[] values, int k) {

        // Create a temporary array to store elements during merging
            // Its size matches the size of the original array
        int[] temp = new int[values.length];

        // Begin the recursive sorting process
            // Start at index 0 and end at the last index of the array
            // Pass k so that divisibility can be checked during merging
        mergeSort(values, temp, 0, values.length - 1, k);
    }

    // Helper method that recursively divides the array into smaller sections
    private static void mergeSort(int[] values, int[] temp,
                                  int left, int right, int k) {

        // Base case: a section containing one or no element is already sorted
            // Doesn't need further division
        if (left >= right) {
            return;
        }

        // Calculate the middle index of the current section
            // Helps avoid potential integer overflow
        int mid = left + (right - left) / 2;

        // Recursively sort the left half of the current section
        mergeSort(values, temp, left, mid, k);

        // Recursively sort the right half of the current section
        mergeSort(values, temp, mid + 1, right, k);

        // Once both halves are sorted, merge them together according to the modified sorting rules
        merge(values, temp, left, mid, right, k);
    }

    // Helper method 
        // Combines two sorted sections into one
    private static void merge(int[] values, int[] temp,
                              int left, int mid, int right, int k) {

        // i tracks the current element in the left half
        int i = left;

        // j tracks the current element in the right half
        int j = mid + 1;

        // Index tracks where the next element will be placed in the temporary array
        int index = left;

        // Continue comparing elements while both halves still contain elements that have not been merged
        while (i <= mid && j <= right) {

            // Use the modified comparison method to determine which element should appear first
            if (comesFirst(values[i], values[j], k)) {

                // Copy the element from the left half
                    // Increment index and i after the assignment
                temp[index++] = values[i++];

            } else {

                // Copy the element from the right half
                    // Increment index and j after the assignment
                temp[index++] = values[j++];
            }
        }

        // If right half runs out of elements first, copy all remaining elements from the left half
        while (i <= mid) {
            temp[index++] = values[i++];
        }

        // If left half runs out of elements first, copy all remaining elements from the right half
        while (j <= right) {
            temp[index++] = values[j++];
        }

        // Copy the merged section from the temporary array back into the original array
            // Makes sure the original array is modified
                // Wont return a separate sorted array
        for (int p = left; p <= right; p++) {
            values[p] = temp[p];
        }
    }

    // Helper method
        // Replaces the standard Merge Sort comparison
            // Returns true if a should appear before or be chosen ahead of b
    private static boolean comesFirst(int a, int b, int k) {

        boolean aDivisible = a % k == 0;
        boolean bDivisible = b % k == 0;

        // Case 1: a is divisible by k, but b is not
            // Since divisible numbers must appear first, choose a.
        if (aDivisible && !bDivisible) {
            return true;
        }

        // Case 2: b is divisible by k, but a is not
            // Choose b because it belongs to the higher priority group
        if (!aDivisible && bDivisible) {
            return false;
        }

        // Case 3: Both numbers are divisible by k, or neither number is divisible by k
        // Since they belong to the same group, compare their values normally to maintain ascending order
        return a <= b;
    }

    // Helper method
        // Testing Exercise 1
            // Accepts the initial mass, asteroid array, and expected result
    private static void testAsteroids(int mass, int[] asteroids,
                                      boolean expected) {

        // Call the asteroid algorithm and store its returned result
        boolean actual = canDestroyAll(mass, asteroids);

        // Display the initial planet mass
        System.out.println("Mass: " + mass);

        // Convert the asteroid array into a readable string
        System.out.println("Asteroids: " + Arrays.toString(asteroids));

        // Display the expected and actual results for comparison
        System.out.println("Expected: " + expected);
        System.out.println("Actual: " + actual);

        // Use the ternary operator to print PASS if the results match
            // Or FAIL if the actual result differs from the expected result
        System.out.println("Result: " +
                (actual == expected ? "PASS" : "FAIL"));

        // Print an empty line to separate each test
        System.out.println();
    }

    // Helper method
        // Testing Exercise 2
            // Accepts the original array, divisor k, and expected sorted array
    private static void testMergeSort(int[] values, int k,
                                      int[] expected) {

        // Display the original array before sorting changes it
        System.out.println("Input: " + Arrays.toString(values));

        // Display the divisor used to determine sorting priority
        System.out.println("k: " + k);

        // Call the modified Merge Sort algorithm
            // The original values array will be modified directly
        modifiedMergeSort(values, k);

        // Display the expected ordering
        System.out.println("Expected: " + Arrays.toString(expected));

        // Display the actual ordering after sorting
        System.out.println("Actual: " + Arrays.toString(values));

        // Arrays.equals() compares the contents of both arrays
            // Including the values and their positions
            // Print PASS if the arrays match exactly
                // Otherwise print FAIL
        System.out.println("Result: " +
                (Arrays.equals(values, expected) ? "PASS" : "FAIL"));

        // Print an empty line to separate each test
        System.out.println();
    }

    public static void main(String[] args) {
        // Exercise 1: Design and run tests for all of the following:
        // 1. Example 1: mass=10, asteroids={3, 9, 19, 5, 21}; expected true.
        // 2. Example 2: mass=5, asteroids={4, 9, 23, 4}; expected false.
        // 3. Planet can destroy every asteroid immediately.
        // 4. Initial planet mass is smaller than every asteroid.
        // 5. Planet mass becomes exactly equal to an asteroid mass.
        // 6. Duplicate asteroid masses.
        // For each test, print the input, expected result, actual result,
        // and whether the test passed.

        // Display a heading for the Exercise 1 test results
        System.out.println("===== Exercise 1: Destroying Asteroids =====");
        System.out.println();

        // Test 1: Example 1
            // Destroying smaller asteroids increases the planet's mass
                // Eventually can destroy every asteroid.
        testAsteroids(10, new int[]{3, 9, 19, 5, 21}, true);

        // Test 2: Example 2
        // The planet reaches a maximum mass of 22 before encountering the asteroid with a mass of 23
        testAsteroids(5, new int[]{4, 9, 23, 4}, false);

        // Test 3: Planet can destroy every asteroid immediately
            // Every asteroid has a mass less than or equal to 20
        testAsteroids(20, new int[]{5, 10, 15, 20}, true);

        // Test 4: Initial mass is smaller than every asteroid
            // The planet cannot survive its first collision
        testAsteroids(2, new int[]{3, 4, 5}, false);

        // Test 5: Planet mass becomes exactly equal to an asteroid
            // After destroying the asteroid of mass 3, the planet's mass becomes 8
        testAsteroids(5, new int[]{3, 8}, true);

        // Test 6: Duplicate asteroid masses
            // Verify that repeated asteroid masses are handled correctly
            // Also that each successful collision increases the planet's mass
        testAsteroids(4, new int[]{4, 4, 4, 4}, true);


        // Exercise 2: Design and run tests for all of the following:
        // 1. values={10, 3, 25, 8, 6}, k=5;
        //    expected {10, 25, 3, 6, 8}.
        // 2. values={30, 45, 22, 9, 18, 39, 6, 12}, k=6;
        //    expected {6, 12, 18, 30, 9, 22, 39, 45}.
        // 3. No values are divisible by k.
        // 4. All values are divisible by k.
        // 5. Duplicate values.
        // 6. An already sorted array.
        // For each test, print the input, expected array, actual array,
        // and whether the test passed. Arrays.equals(...) may help.

        // Display a heading for the Exercise 2 test results
        System.out.println("===== Exercise 2: Modified Merge Sort =====");
        System.out.println();

        // Test 1: Example 1
        // Multiples of 5 should appear first in ascending order, followed by the remaining numbers in ascending order
        testMergeSort(
                new int[]{10, 3, 25, 8, 6},
                5,
                new int[]{10, 25, 3, 6, 8}
        );

        // Test 2: Example 2
        // Make sure multiples of 6 are prioritized even when they are scattered throughout the original array
        testMergeSort(
                new int[]{30, 45, 22, 9, 18, 39, 6, 12},
                6,
                new int[]{6, 12, 18, 30, 9, 22, 39, 45}
        );

        // Test 3: No values are divisible by k
        // Since every number belongs to the non-divisible group, the result should be a normal ascending sort
        testMergeSort(
                new int[]{7, 3, 1, 5},
                2,
                new int[]{1, 3, 5, 7}
        );

        // Test 4: All values are divisible by k
        // Since every number belongs to the divisible group, the result should also be a normal ascending sort
        testMergeSort(
                new int[]{20, 5, 15, 10},
                5,
                new int[]{5, 10, 15, 20}
        );

        // Test 5: Duplicate values
        // Make sure that duplicate elements aren't removed and both groups are sorted correctly
        testMergeSort(
                new int[]{6, 3, 6, 2, 3, 2},
                3,
                new int[]{3, 3, 6, 6, 2, 2}
        );

        // Test 6: An already sorted array
        // The input is already correct, so make sure that the algorithm maintains correct ordering
        testMergeSort(
                new int[]{2, 4, 6, 1, 3, 5},
                2,
                new int[]{2, 4, 6, 1, 3, 5}
        );
    }
}
            
 
