package Original.HeapSort;

import geradorBasePratica1.Commit; 

public class HeapSortCommit {
    public static void heapsort(Commit [] commits){
        int n = commits.length;
        buildMaxHeap(commits, n);

        for(int i = n -1; i >= 1; i--){
            // joga o maior commit pra raiz
            Commit temp = commits[0];
            commits[0] = commits[i];
            commits[i] = temp;

            // reconstroi o heap
            maxHeapfy(commits, 0, i);
        } 
    }

    private static void buildMaxHeap(Commit [] commits, int n){
        for(int i = n / 2-1; i >= 0; i--)
            maxHeapfy(commits, i, n);
    }
    
    private static void maxHeapfy(Commit [] commits, int i, int n){
        int left = 2 * i + 1; // filho esquerdo
        int right = 2 * i + 2; // filho direito
        int largest = i;

        // Verificando se os nós filhos são maiores que o atual
        if(left < n && commits[left].compareTo(commits[largest])> 0 ) largest = left; 
        if(right < n && commits[right].compareTo(commits[largest])>0) largest = right;

        // Se o maior n é raiz, troca e continua o heapfy
        if(largest != i){
            Commit temp = commits[i];
            commits[i] = commits[largest];
            commits[largest] = temp;

            maxHeapfy(commits, largest, n);
        }
    }
}

