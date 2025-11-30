package SelectSort_Hash;

import Original.SelectSort.SelectSortDate;
import geradorBasePratica1.Commit;
import SelectSort_Hash.Hash.HashTable;
import java.util.*;


public class SelectSortHashCommit {
    public static Commit[] selectsort_estavel(Commit[] commits){
        HashTable tabela = new HashTable(commits.length * 2); // Cria a tabela hash

        // Insere todos os commits na tabela
        for(Commit c : commits){
            tabela.inserir(c);
        }

        // Pega somente as chaves (é isso q vai ser ordenado)
        Date[] chaves = tabela.getChaves();

        // Ordena as chaves (selectsort por Date)
        SelectSortDate.selectsort(chaves);

        // Monta o resultado de forma estavel
        List<Commit> resultado = new ArrayList<>();
        for(Date t : chaves){
            resultado.addAll(tabela.getLista(t));
        }
        return resultado.toArray(new Commit[0]);
    }
}
