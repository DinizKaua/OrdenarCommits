package SelectSort_Hash.Hash;

import java.util.*;

import geradorBasePratica1.Commit;

public class HashTable {
    private HashNode[] tabela;
    private int capacidade;
    
    public HashTable(int capacidade){
        this.capacidade = capacidade;
        this.tabela = new HashNode[capacidade];
    }

    // Funcao hash simples usando o hashCode de date
    private int hash(Date key){
        return Math.abs(key.hashCode()) % capacidade;
    }

    // Inserir Commit na hash
    public void inserir(Commit c){
        Date key = c.getTimestamp();
        int indice = hash(key);

        HashNode atual = tabela[indice];

        // Se o espaco esta vazio, cria o no
        if(atual == null){
            tabela[indice] = new HashNode(key, c);
            return;
        }

        // Se nao, percorre a lista ate achar a chave
        HashNode anterior = null;
        while(atual != null){
            if(atual.key.equals(key)){ // Metodo da classe commit
                atual.lista.add(c);
                return;
            }
            anterior = atual;
            atual = atual.next;
        }

        // Se nao achar a chave, cria um novo no (encadeamento)
        anterior.next = new HashNode(key, c);
    }

    // Retorna um array com todas as chaves (timestamps diferentes)
    public Date[] getChaves(){
        List<Date> chaves = new ArrayList<>();
        for(HashNode no : tabela){
            HashNode atual = no;
            while(atual != null){
                chaves.add(atual.key);
                atual = atual.next;
            }
        }
        return chaves.toArray(new Date[0]);
    }

    // Obter lista associada a um time stamp (ou seja, Commits iguais na ordem que foram inseridos)
    public List<Commit> getLista(Date key){
        int indice = hash(key);
        HashNode atual = tabela[indice];
        while(atual != null){
            if(atual.key.equals(key)){
                return atual.lista;
            }
            atual = atual.next;
        }
        return new ArrayList<>();
    }
}
