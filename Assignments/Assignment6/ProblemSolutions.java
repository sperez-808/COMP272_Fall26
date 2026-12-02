/******************************************************************
 *
 *   Shú Perez - 002
 *
 *   This java file contains the problem solutions of isSubSet, findKthLargest,
 *   and sort2Arrays methods. You should utilize the Java Collection Framework for
 *   these methods.
 *
 ******************************************************************/

import java.util.*;

class ProblemSolutions {

    /**
     * Method: isSubset()
     *
     * Given two arrays of integers, A and B, return whether
     * array B is a subset of array A. Example:
     *      Input: [1,50,55,80,90], [55,90]
     *      Output: true
     *      Input: [1,50,55,80,90], [55,90, 99]
     *      Output: false
     *
     * The solution time complexity must NOT be worse than O(n + m), where
     * n and m are the lengths of arrays A and B respectively.
     * For the solution, use a Hash Table.
     *
     * @param list1 - Input array A
     * @param list2 - input array B
     * @return      - returns boolean value B is a subset of A.
     */

    public boolean isSubset(int list1[], int list2[]) {
        // Create a HashMap to store the elements of list1
        // The integer is the key, and true indicates its presence
        HashMap<Integer, Boolean> hashTable = new HashMap<>();
        // Iterate through list1 and insert each element into the HashMap
        // Duplicate keys do not need separate entries for a subset check
        for (int value : list1) {
            hashTable.put(value, true);
        }
        // Iterate through list2 to check whether every element is also present in list1 or not
        for (int value : list2) {
            // containsKey() checks whether the value exists as a key
            // HashMap lookup will take an average of O(1) time
            if (!hashTable.containsKey(value)) {
                // If even one element is missing, list2 is not a subset.
                return false;
            }
        }
        // If all elements are found, list2 is a subset of list1
            // An empty list2 is also considered a subset
        return true;
    }


    /**
     * Method: findKthLargest
     *
     * Given an Array A and integer K, return the k-th maximum element in the array.
     * Example:
     *      Input: [1,7,3,10,34,5,8], 4
     *      Output: 7
     *
     * You may assume that 1 <= k <= array.length. Duplicate values are
     * counted separately, e.g., for [5,5,3] and k = 2, the output is 5.
     * For the solution, use a Priority Queue.
     *
     * @param array - Array of integers
     * @param k     - the kth maximum element
     * @return      - the value in the array which is the kth maximum value
     */

    public int findKthLargest(int[] array, int k) {
        // Create a PriorityQueue, which uses a min-heap by default
        // The smallest element is always going to be at the front of the queue
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        // Iterate through every element in the input array
        for (int value : array) {
            // Insert the current element into the priority queue
            minHeap.offer(value);
            // Keep only the k largest elements in the queue
            // If the queue contains more than k elements then remove smallest element
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        // The queue now contains the k largest elements
        // The smallest of these elements is the kth largest element of the original array
            // peek() retrieves the smallest element without removing it
        return minHeap.peek();
    }

    /**
     * Method: sort2Arrays
     *
     * Given two arrays A and B with n and m integers respectively, return
     * a single array of all the elements in A and B in sorted order. Example:
     *      Input: [4,1,5], [3,2]
     *      Output: 1 2 3 4 5
     *
     * Either array may be empty. Duplicate values are kept in the output.
     * For the solution, use a Priority Queue.
     *
     * @param array1    - Input array 1
     * @param array2    - Input array 2
     * @return          - Sorted array with all elements in A and B.
     */

    public int[] sort2Arrays(int[] array1, int[] array2) {
        // Create a min-heap to store elements from both arrays
        // The smallest element will always be at the front
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        // Insert every element from the first array
        for (int value : array1) {
            minHeap.offer(value);
        }
        // Insert every element from the second array
            // PriorityQueue allows duplicate values to be stored
        for (int value : array2) {
            minHeap.offer(value);
        }
        // Create an output array large enough to contain every element from both input arrays
        int[] sorted = new int[array1.length + array2.length];
        // Repeatedly remove the smallest element from the queue
            // Place it into the next position in the output array
        for (int i = 0; i < sorted.length; i++) {
            // poll() retrieves and removes the smallest element
            // Repeating this operation produces ascending order
            sorted[i] = minHeap.poll();
        }
        // Return the combined and sorted array
            // Neither of the original input arrays is modified
        return sorted;
    }

}
