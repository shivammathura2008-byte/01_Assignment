/*
 * DSA Practice Sheet
 * Topics: Time Complexity & Space Complexity
 *
 * This file contains Java solutions for the Time Complexity and
 * Space Complexity questions from the assignment.
 */

public class DSA_Time_Space_Complexity {

    // ============================================================
    // TC-1: LINEAR SEARCH
    // ============================================================

    /*
     * Linear Search checks elements one by one until the target is found
     * or the complete array has been searched.
     */
    static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /*
     * TC-1 Answers:
     *
     * Array: {8, 61, 2, 3, 4, 0}
     *
     * 1. BEST CASE:
     * Target = 8.
     * The target is at index 0, so only one comparison is required.
     *
     * Best Case Time Complexity = O(1)
     *
     * 2. WORST CASE:
     * Target = 0.
     * The target is at the last index, so all 6 elements are checked.
     * If the target is not present, all N elements are also checked.
     *
     * Worst Case Time Complexity = O(N)
     *
     * 3. AVERAGE CASE:
     * If the target is equally likely to be at any position, the average
     * number of comparisons is approximately:
     *
     * (1 + 2 + 3 + ... + N) / N
     * = N(N + 1) / (2N)
     * = (N + 1) / 2
     *
     * Therefore:
     * Average Case Time Complexity = O(N)
     */


    // ============================================================
    // TC-2: ITERATIVE BINARY SEARCH
    // ============================================================

    /*
     * Binary Search works only on a sorted array.
     * It repeatedly divides the search space into two halves.
     */
    static int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }

    /*
     * TC-2 Answers:
     *
     * Sorted Array: {0, 2, 3, 4, 8, 61}
     * Target = 4
     *
     * Step 1:
     * low = 0, high = 5
     * mid = (0 + 5) / 2 = 2
     * arr[2] = 3
     * Since 3 < 4, search the right half.
     * New range = indices 3 to 5 -> {4, 8, 61}
     *
     * Step 2:
     * low = 3, high = 5
     * mid = (3 + 5) / 2 = 4
     * arr[4] = 8
     * Since 8 > 4, search the left half.
     * New range = indices 3 to 3 -> {4}
     *
     * Step 3:
     * low = 3, high = 3
     * mid = 3
     * arr[3] = 4
     * Target found.
     *
     * Search range:
     * 6 elements -> 3 elements -> 1 element
     *
     * Worst-case derivation:
     * After 1 comparison: N / 2 elements remain.
     * After 2 comparisons: N / 2^2 elements remain.
     * After k comparisons: N / 2^k elements remain.
     *
     * In the worst case, the remaining search space becomes 1:
     *
     * N / 2^k = 1
     *
     * N = 2^k
     *
     * k = log2(N)
     *
     * More precisely, the maximum number of comparisons is
     * floor(log2(N)) + 1 for a typical iterative implementation.
     *
     * Worst Case Time Complexity = O(log N)
     */


    // ============================================================
    // TC-3: MERGE SORT
    // ============================================================

    /*
     * Merge Sort divides the array into smaller subarrays, recursively
     * sorts them, and then merges the sorted subarrays.
     */
    static void mergeSort(int[] arr, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;

        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);

        merge(arr, left, mid, right);
    }

    static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];

        for (int i = 0; i < n1; i++) {
            leftArray[i] = arr[left + i];
        }

        for (int j = 0; j < n2; j++) {
            rightArray[j] = arr[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < n1 && j < n2) {
            if (leftArray[i] <= rightArray[j]) {
                arr[k++] = leftArray[i++];
            } else {
                arr[k++] = rightArray[j++];
            }
        }

        while (i < n1) {
            arr[k++] = leftArray[i++];
        }

        while (j < n2) {
            arr[k++] = rightArray[j++];
        }
    }

    /*
     * TC-3 Answers:
     *
     * Array: {8, 61, 2, 3, 4, 0}
     *
     * Division/Split Tree:
     *
     *                         {8, 61, 2, 3, 4, 0}
     *                         /                 \
     *                 {8, 61, 2}             {3, 4, 0}
     *                  /       \               /       \
     *               {8}      {61, 2}        {3}      {4, 0}
     *                         /   \                    / \
     *                       {61}  {2}                {4} {0}
     *
     * The array is divided until every subarray contains one element.
     *
     * Recurrence relation:
     *
     * T(N) = 2T(N/2) + O(N)
     *
     * Recursion tree:
     *
     * Level 0: 1 subproblem of size N       -> work = N
     * Level 1: 2 subproblems of size N/2    -> work = N
     * Level 2: 4 subproblems of size N/4    -> work = N
     * ...
     * Level log2(N): N subproblems of size 1 -> work = N
     *
     * There are log2(N) + 1 levels.
     *
     * Total work:
     *
     * N + N + N + ... + N
     * (approximately log2(N) times)
     * = N log2(N)
     *
     * Therefore:
     * Merge Sort Time Complexity = O(N log N)
     *
     * Best Case  = O(N log N)
     * Average Case = O(N log N)
     * Worst Case = O(N log N)
     */


    // ============================================================
    // SC-1: LINEAR SEARCH SPACE COMPLEXITY
    // ============================================================

    /*
     * SC-1 Answer:
     *
     * Linear Search only uses a few variables such as i and target.
     * It does not create an additional array or data structure.
     *
     * Auxiliary Space Complexity = O(1)
     *
     * Important:
     * The input array itself occupies O(N) memory, but that is not counted
     * as auxiliary space because the array is the input.
     */


    // ============================================================
    // SC-2: ITERATIVE BINARY SEARCH SPACE COMPLEXITY
    // ============================================================

    /*
     * SC-2 Answer:
     *
     * Iterative Binary Search uses only a fixed number of variables:
     * low, high, mid, and target.
     *
     * No additional array or recursive call stack is created.
     *
     * Auxiliary Space Complexity = O(1)
     *
     * Note:
     * Recursive Binary Search would use O(log N) auxiliary stack space,
     * but this assignment specifically asks for Iterative Binary Search.
     */


    // ============================================================
    // SC-3: MERGE SORT SPACE COMPLEXITY
    // ============================================================

    /*
     * SC-3 Answers:
     *
     * Merge Sort requires temporary arrays while merging two sorted
     * subarrays. These temporary arrays store elements before they are
     * copied back into the original array.
     *
     * For N elements, the temporary arrays require O(N) extra memory.
     *
     * The recursive calls also use O(log N) stack space.
     *
     * Total auxiliary space is therefore:
     *
     * O(N) + O(log N) = O(N)
     *
     * Auxiliary Space Complexity of Merge Sort = O(N)
     *
     * Comparison with in-place sorting:
     *
     * Insertion Sort:
     * Auxiliary Space = O(1)
     *
     * Quick Sort:
     * Average auxiliary stack space = O(log N)
     * Worst-case auxiliary stack space = O(N)
     * (for a recursive implementation)
     *
     * Therefore, Merge Sort generally uses more extra memory than
     * Insertion Sort and typical in-place Quick Sort.
     *
     * Merge Sort gives predictable O(N) auxiliary memory usage because
     * merging requires temporary storage.
     */


    // ============================================================
    // MAIN METHOD
    // ============================================================

    public static void main(String[] args) {

        int[] linearArray = {8, 61, 2, 3, 4, 0};
        int[] sortedArray = {0, 2, 3, 4, 8, 61};

        System.out.println("Linear Search:");
        System.out.println("Index of 8 = " + linearSearch(linearArray, 8));
        System.out.println("Index of 0 = " + linearSearch(linearArray, 0));
        System.out.println("Index of 5 = " + linearSearch(linearArray, 5));

        System.out.println("\nBinary Search:");
        System.out.println("Index of 4 = " + binarySearch(sortedArray, 4));

        int[] mergeArray = {8, 61, 2, 3, 4, 0};
        mergeSort(mergeArray, 0, mergeArray.length - 1);

        System.out.println("\nMerge Sort:");
        for (int value : mergeArray) {
            System.out.print(value + " ");
        }
    }
}
