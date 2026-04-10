import java.util.*;

class Asset {
    String name;
    double returnRate;
    double volatility;

    public Asset(String name, double returnRate, double volatility) {
        this.name = name;
        this.returnRate = returnRate;
        this.volatility = volatility;
    }

    @Override
    public String toString() {
        return name + ":" + returnRate + "(vol:" + volatility + ")";
    }
}

public class PortfolioReturn {

    // 🔹 MERGE SORT (Stable)
    public static void mergeSort(Asset[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(Asset[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Asset[] L = new Asset[n1];
        Asset[] R = new Asset[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i].returnRate <= R[j].returnRate) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // 🔹 QUICK SORT
    public static void quickSort(Asset[] arr, int low, int high) {
        if (high - low < 10) {
            insertionSort(arr, low, high);
            return;
        }

        if (low < high) {
            int pivotIndex = medianOfThree(arr, low, high);
            int pi = partition(arr, low, high, pivotIndex);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int compare(Asset a, Asset b) {
        if (a.returnRate != b.returnRate) {
            return Double.compare(b.returnRate, a.returnRate); // DESC
        }
        return Double.compare(a.volatility, b.volatility); // ASC
    }

    private static int partition(Asset[] arr, int low, int high, int pivotIndex) {
        Asset pivot = arr[pivotIndex];
        swap(arr, pivotIndex, high);

        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (compare(arr[j], pivot) < 0) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    private static int medianOfThree(Asset[] arr, int low, int high) {
        int mid = (low + high) / 2;

        if (arr[low].returnRate > arr[mid].returnRate) swap(arr, low, mid);
        if (arr[low].returnRate > arr[high].returnRate) swap(arr, low, high);
        if (arr[mid].returnRate > arr[high].returnRate) swap(arr, mid, high);

        return mid;
    }

    private static void insertionSort(Asset[] arr, int low, int high) {
        for (int i = low + 1; i <= high; i++) {
            Asset key = arr[i];
            int j = i - 1;

            while (j >= low && compare(arr[j], key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    private static void swap(Asset[] arr, int i, int j) {
        Asset temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of assets: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        Asset[] assets = new Asset[n];

        // 🔹 User Input
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Asset " + (i + 1));

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Return Rate: ");
            double returnRate = sc.nextDouble();

            System.out.print("Volatility: ");
            double volatility = sc.nextDouble();
            sc.nextLine(); // consume newline

            assets[i] = new Asset(name, returnRate, volatility);
        }

        // Clone arrays
        Asset[] mergeArr = assets.clone();
        Asset[] quickArr = assets.clone();

        // 🔹 Merge Sort
        mergeSort(mergeArr, 0, n - 1);
        System.out.println("\nMerge Sort (Ascending return):");
        System.out.println(Arrays.toString(mergeArr));

        // 🔹 Quick Sort
        quickSort(quickArr, 0, n - 1);
        System.out.println("\nQuick Sort (DESC return, ASC volatility):");
        System.out.println(Arrays.toString(quickArr));

        sc.close();
    }
}