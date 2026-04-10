import java.util.*;

public class RiskThreshold {

    // 🔹 Linear Search (Unsorted)
    public static void linearSearch(int[] arr, int target) {
        int comparisons = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                System.out.println("Linear Search: Found at index " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Linear Search: Not Found");
        }

        System.out.println("Comparisons: " + comparisons);
    }

    // 🔹 Binary Search Floor & Ceiling
    public static void binaryFloorCeil(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int floor = -1, ceil = -1;
        int comparisons = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;

            if (arr[mid] == target) {
                floor = ceil = arr[mid];
                break;
            } else if (arr[mid] < target) {
                floor = arr[mid];   // possible floor
                low = mid + 1;
            } else {
                ceil = arr[mid];    // possible ceiling
                high = mid - 1;
            }
        }

        System.out.println("\nBinary Search Results:");
        System.out.println("Floor (<= target): " + (floor == -1 ? "None" : floor));
        System.out.println("Ceiling (>= target): " + (ceil == -1 ? "None" : ceil));
        System.out.println("Comparisons: " + comparisons);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 🔹 Input size
        System.out.print("Enter number of risk values: ");
        int n = sc.nextInt();

        int[] risks = new int[n];

        // 🔹 Input array
        System.out.println("Enter risk values:");
        for (int i = 0; i < n; i++) {
            risks[i] = sc.nextInt();
        }

        // 🔹 Input target
        System.out.print("Enter target threshold: ");
        int target = sc.nextInt();

        // 🔹 Linear Search (unsorted)
        linearSearch(risks, target);

        // 🔹 Sort for Binary Search
        Arrays.sort(risks);
        System.out.println("\nSorted Risks: " + Arrays.toString(risks));

        // 🔹 Binary Search Floor & Ceiling
        binaryFloorCeil(risks, target);

        sc.close();
    }
}
