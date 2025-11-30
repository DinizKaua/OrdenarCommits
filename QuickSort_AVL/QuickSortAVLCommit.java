package QuickSort_AVL;

import geradorBasePratica1.Commit;
import java.util.*;
import Original.QuickSort.QuickSortDate;
import QuickSort_AVL.AVL.AVLCommit;

public class QuickSortAVLCommit {
    public static Commit[] quicksort_estavel(Commit[] commits){
        // monta a AVL
        AVLCommit avl = new AVLCommit();
        for(Commit c : commits){
            avl.insert(c);
        }

        // extrai os timestamps de forma nao ordenada
        Date[] chaves = avl.getChavesPreOrderArray();

        // ordena
        QuickSortDate.quicksort(chaves, 0, chaves.length - 1);

        // Reconstoi commits
        List<Commit> resultado = new ArrayList<>();
        for(Date ts : chaves){
            resultado.addAll(avl.getLista(ts));
        }

        return resultado.toArray(new Commit[0]);
    }
}
