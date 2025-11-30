package QuickSort_AVL.AVL;

import java.util.*;
import geradorBasePratica1.Commit;

public class AVLCommit {
    private NoAVLCommit root;

    public AVLCommit() {
        root = null;
    }

    // Verifica se a árvore está vazia 
    public boolean isEmpty() {
        return root == null;
    }

    // Esvaziar a árvore 
    public void makeEmpty() {
        root = null;
    }

    // Inserção pública
    public void insert(Commit c) {
        root = insert(c, root);
    }

    // Altura do nó 
    private int height(NoAVLCommit t) {
        return (t == null) ? -1 : t.altura;
    }

    // Maior entre dois números 
    private int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // Inserção recursiva 
    private NoAVLCommit insert(Commit c, NoAVLCommit t) {

        Date key = c.getTimestamp();

        if (t == null) {
            return new NoAVLCommit(key, c);
        }

        int cmp = key.compareTo(t.timestamp);

        if (cmp < 0) {
            t.esquerda = insert(c, t.esquerda);

            if (height(t.esquerda) - height(t.direita) == 2) {
                if (key.compareTo(t.esquerda.timestamp) < 0)
                    t = rotateWithLeftChild(t);
                else
                    t = doubleWithLeftChild(t);
            }
        }
        else if (cmp > 0) {
            t.direita = insert(c, t.direita);

            if (height(t.direita) - height(t.esquerda) == 2) {
                if (key.compareTo(t.direita.timestamp) > 0)
                    t = rotateWithRightChild(t);
                else
                    t = doubleWithRightChild(t);
            }
        }
        else {
            // Mesma chave, agrupa commits
            t.addCommit(c);
            return t;
        }

        // Atualiza altura
        t.altura = max(height(t.esquerda), height(t.direita)) + 1;
        return t;
    }

    // Rotação simples à esquerda
    private NoAVLCommit rotateWithLeftChild(NoAVLCommit k2) {
        NoAVLCommit k1 = k2.esquerda;
        k2.esquerda = k1.direita;
        k1.direita = k2;

        k2.altura = max(height(k2.esquerda), height(k2.direita)) + 1;
        k1.altura = max(height(k1.esquerda), k2.altura) + 1;

        return k1;
    }

    // Rotação simples à direita 
    private NoAVLCommit rotateWithRightChild(NoAVLCommit k1) {
        NoAVLCommit k2 = k1.direita;
        k1.direita = k2.esquerda;
        k2.esquerda = k1;

        k1.altura = max(height(k1.esquerda), height(k1.direita)) + 1;
        k2.altura = max(height(k2.direita), k1.altura) + 1;

        return k2;
    }

    // Rotação dupla esquerda-direita 
    private NoAVLCommit doubleWithLeftChild(NoAVLCommit k3) {
        k3.esquerda = rotateWithRightChild(k3.esquerda);
        return rotateWithLeftChild(k3);
    }

    // Rotação dupla direita-esquerda
    private NoAVLCommit doubleWithRightChild(NoAVLCommit k1) {
        k1.direita = rotateWithLeftChild(k1.direita);
        return rotateWithRightChild(k1);
    }

    // Pega os valores chaves em PreOrder (desordenado propositalmente)
    public Date[] getChavesPreOrderArray() {
        List<Date> lista = new ArrayList<>();
        preOrder(root, lista);
        return lista.toArray(new Date[0]);
    }

    private void preOrder(NoAVLCommit no, List<Date> saida) {
        if (no == null) return;

        saida.add(no.timestamp);
        preOrder(no.esquerda, saida);
        preOrder(no.direita, saida);
    }

    // Retorna o root (para uso no QuickSort) 
    public NoAVLCommit getRoot() {
        return root;
    }

    // Busca lista de commits de um timestamp
    public List<Commit> getLista(Date ts) {
        return buscaLista(root, ts);
    }

    private List<Commit> buscaLista(NoAVLCommit no, Date ts) {
        if (no == null) return null;

        int cmp = ts.compareTo(no.timestamp);

        if (cmp == 0)
            return no.commits;  
        else if (cmp < 0)
            return buscaLista(no.esquerda, ts);  
        else
            return buscaLista(no.direita, ts);  
    }
}
