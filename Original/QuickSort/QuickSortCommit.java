package Original.QuickSort;

import geradorBasePratica1.Commit;

public class QuickSortCommit {
    public static void quicksort(Commit[] commits, int inicio, int fim){
        if(inicio < fim){
            int posicaoPivo = particiona(commits, inicio, fim);

            quicksort(commits, inicio, posicaoPivo - 1);
            quicksort(commits, posicaoPivo + 1, fim);
        }
    }

    private static int particiona(Commit[] commits, int inicio, int fim){
        Commit pivo = commits[inicio];
        int i = inicio + 1;
        int f = fim;

        while(i <= f){
            if(commits[i].compareTo(pivo) <= 0){
                i++;
            }
            else if(pivo.compareTo(commits[f]) < 0){
                f--;
            }
            else{
                Commit troca = commits[i];
                commits[i] = commits[f];
                commits[f] = troca;
                i++;
                f--;
            }
        }
        commits[inicio] = commits[f];
        commits[f] = pivo;
        return f;
    }
}
