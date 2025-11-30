package Original.HeapSort;
import java.util.Date;

public class HeapSortDate {
    public static void heapsort(Date[] arr) {
        int n = arr.length;
        buildMaxHeap(arr, n);
        for (int i = n - 1; i >= 1; i--) {
            Date temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            maxHeapfy(arr, 0, i);
        }
    }

    private static void buildMaxHeap(Date[] arr, int n) {
        for (int i = n / 2 - 1; i >= 0; i--) {
            maxHeapfy(arr, i, n);
        }
    }

    private static void maxHeapfy(Date[] arr, int i, int n) {
        int left = 2 * i + 1;   // filho esquerdo
        int right = 2 * i + 2;  // filho direito
        int largest = i;

        // compara com filho esquerdo
        if (left < n && arr[left].compareTo(arr[largest]) > 0) {
            largest = left;
        }

        // compara com filho direito
        if (right < n && arr[right].compareTo(arr[largest]) > 0) {
            largest = right;
        }

        // se o maior NÃO é o pai, troca e continua descendo
        if (largest != i) {
            Date temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            maxHeapfy(arr, largest, n);
        }
    }
}
