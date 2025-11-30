package Original.SelectSort;
import geradorBasePratica1.Commit;
// Ordena por Commit
public class SelectSortCommit {
    public static void selectsort(Commit [] commits){ 
        int n = commits.length;
        int i, j, min;
        for(i = 0; i < n; i++){
            min = i;
            for(j = i+1; j < n; j++)
                if(commits[j].getTimestamp().compareTo(commits[min].getTimestamp()) < 0) // A funcao retorna um valor < 0 se commits[j] < commits[min]
                    min = j;

            // Realiza a Troca
            Commit temp = commits[i];
            commits[i] = commits[min];
            commits[min] = temp;
        }
    }
}
