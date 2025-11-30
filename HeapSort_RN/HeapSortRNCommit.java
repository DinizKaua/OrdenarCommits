package HeapSort_RN;

import HeapSort_RN.RN.RNCommit;
import Original.HeapSort.HeapSortDate;
import geradorBasePratica1.Commit;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class HeapSortRNCommit {
    public static Commit[] heapsort_estavel(Commit[] commits){
        // Monta a estrutura Rubro-Negra
        RNCommit rn = new RNCommit();
        for (Commit c : commits) {
            rn.insert(c);
        }

        Date[] chaves = rn.getChavesPreOrderArray(); // extrai timestamps diferentes
        HeapSortDate.heapsort(chaves);               // ordena
        // monta
        List<Commit> resultado = new ArrayList<>(); 
        
        for (Date ts : chaves) {
            List<Commit> grupo = rn.getLista(ts);
            resultado.addAll(grupo); // preserva a ordem original
        }

        return resultado.toArray(new Commit[0]);
    }
}
