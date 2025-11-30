package Original.QuickSort;

import java.util.*;

public class QuickSortDate {
    public static void quicksort(Date[] v, int inicio, int fim) {
        if (inicio < fim) {
            int pivo = particiona(v, inicio, fim);
            quicksort(v, inicio, pivo - 1);
            quicksort(v, pivo + 1, fim);
        }
    }

    private static int particiona(Date[] v, int inicio, int fim) {
        Date pivo = v[inicio];
        int i = inicio + 1;
        int f = fim;

        while (i <= f) {
            if (v[i].compareTo(pivo) <= 0) {
                i++;
            } else if (v[f].compareTo(pivo) > 0) {
                f--;
            } else {
                Date tmp = v[i];
                v[i] = v[f];
                v[f] = tmp;
                i++;
                f--;
            }
        }

        v[inicio] = v[f];
        v[f] = pivo;

        return f;
    }
}
