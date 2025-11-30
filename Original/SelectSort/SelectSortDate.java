package Original.SelectSort;

import java.util.Date;
// Ordena por timestamp (Date)
public class SelectSortDate {
    public static void selectsort(Date[] vet) {
        for (int i = 0; i < vet.length; i++) {
            int min = i;

            for (int j = i + 1; j < vet.length; j++) {
                if (vet[j].compareTo(vet[min]) < 0)
                    min = j;
            }

            // troca
            Date aux = vet[i];
            vet[i] = vet[min];
            vet[min] = aux;
        }
    }
}
