/*------------------------------------------
ESSA CLASSE RODA OS ALGORÍTIMOS DE ORDENAÇÃO
ESTÁVEIS, COM AUXILIO DE ESTRUTURAS DE DADOS
(SELECT + HASH, QUICK + AVL, HEAP + RN)
--------------------------------------------*/

import geradorBasePratica1.Commit;
import SelectSort_Hash.SelectSortHashCommit;
import QuickSort_AVL.QuickSortAVLCommit;
import HeapSort_RN.HeapSortRNCommit;
import java.time.Duration;
import java.util.Scanner;

public class App_Estavel {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int tamanho_arquivo[] = {1000, 10000, 100000};
        String algoritmo[] = {"SelectSort_Hash", "QuickSort_AVL", "HeapSort_RN"};

        System.out.println("============= BEM VINDO =============");
        System.out.println("Qual algoritmo deseja rodar?");
        System.out.println("0 - Select Sort + Hash Table");
        System.out.println("1 - Quick Sort + Arvore AVL");
        System.out.println("2 - Heap Sort + Arvore Rubro-Negra");
        System.out.print("=> ");
        int opcao_algoritimo = scanner.nextInt();

        System.out.println("=====================================");
        if (opcao_algoritimo < 0 || opcao_algoritimo > 2) {
            System.err.println("Opcao invalida!");
            System.exit(1);
        }

        System.out.println("Quantos commits deseja ordenar?");
        System.out.println("0 - 1000");
        System.out.println("1 - 10000");
        System.out.println("2 - 100000");
        System.out.println("3 - criticos");
        System.out.print("=> ");
        int opcao_arquivo = scanner.nextInt();

        System.out.println("=====================================");
        if (opcao_arquivo < 0 || opcao_arquivo > 3) {
            System.err.println("Opcao invalida!");
            System.exit(1);
        }

        scanner.close();

        // Caminhos
        String caminhoCarregar;
        String caminhoSalvar;
        if(opcao_arquivo == 3){
            caminhoCarregar = "dados_teste/commits_criticos.json";
            caminhoSalvar = algoritmo[opcao_algoritimo] + "/resultado_criticos.json";
        }
        else{
            caminhoCarregar = "dados_teste/commits_" + tamanho_arquivo[opcao_arquivo] + ".json";
            caminhoSalvar = algoritmo[opcao_algoritimo] + "/resultado_" + tamanho_arquivo[opcao_arquivo] + ".json";
        }
        
        System.out.println("Carregando: " + caminhoCarregar);
        System.out.println("Salvando em: " + caminhoSalvar);

        // Carregar commits
        Commit[] commits = GerenciadorDeArquivos.carregar(caminhoCarregar);

        // Executar o algoritmo
        long start = System.nanoTime();

        switch (opcao_algoritimo) {
            case 0: // Select Sort
                commits = SelectSortHashCommit.selectsort_estavel(commits);
                break;

            case 1: // Quick Sort
                commits = QuickSortAVLCommit.quicksort_estavel(commits);
                break;
                
            case 2:
                commits = HeapSortRNCommit.heapsort_estavel(commits); 
                break;

            default:
                throw new IllegalStateException("Erro inesperado.");
        }

        long end = System.nanoTime();

        // Salvar arquivo ordenado
        GerenciadorDeArquivos.salvar(commits, caminhoSalvar);

        // Tempo de execução
        Duration duracao = Duration.ofNanos(end - start);
        double segundos = duracao.toMillis() / 1000.0;

        System.out.printf("Tempo total: %.4f segundos%n", segundos);
    }
}
