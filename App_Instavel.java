/* -----------------------------------------------
ESSA CLASSE É PRA RODAR OS ALGORITIMOS DE ORDENAÇÃ
NÃO ESTÁVEIS (SELECT, QUICK E HEAP)
----------------------------------------------------*/


import geradorBasePratica1.Commit;
import Original.SelectSort.SelectSortCommit;
import Original.QuickSort.QuickSortCommit;
import Original.HeapSort.HeapSortCommit;
import java.time.Duration;

import java.util.Scanner;
public class App_Instavel {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int tamanho_arquivo[] = {1000, 10000, 100000};
        String algoritmo[] = {"SelectSort", "QuickSort", "HeapSort"};

        System.out.println("============= BEM VINDO =============");
        System.out.println("Qual algoritmo deseja rodar?");
        System.out.println("0 - Select Sort");
        System.out.println("1 - Quick Sort");
        System.out.println("2 - Heap Sort");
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
            caminhoSalvar = "Original/" + algoritmo[opcao_algoritimo] + "/resultado_criticos.json";
        }
        else{
            caminhoCarregar = "dados_teste/commits_" + tamanho_arquivo[opcao_arquivo] + ".json";
            caminhoSalvar = "Original/" + algoritmo[opcao_algoritimo] + "/resultado_" + tamanho_arquivo[opcao_arquivo] + ".json";
        }
        
        System.out.println("Carregando: " + caminhoCarregar);
        System.out.println("Salvando em: " + caminhoSalvar);

        // Carregar commits
        Commit[] commits = GerenciadorDeArquivos.carregar(caminhoCarregar);

        // Executar o algoritmo
        long start = System.nanoTime();

        switch (opcao_algoritimo) {
            case 0: // Select Sort
                SelectSortCommit.selectsort(commits);
                break;

            case 1: // Quick Sort
                QuickSortCommit.quicksort(commits, 0, commits.length - 1);
                break;

            case 2: 
                HeapSortCommit.heapsort(commits);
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