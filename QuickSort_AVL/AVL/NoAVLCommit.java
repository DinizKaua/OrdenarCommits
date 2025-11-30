package QuickSort_AVL.AVL;

import java.util.*;
import geradorBasePratica1.Commit;

public class NoAVLCommit {
    Date timestamp;
    List<Commit> commits; // commits com timestamps iguais
    NoAVLCommit esquerda; // filho esquerda
    NoAVLCommit direita; // filho direito
    int altura;

    // Cria o nó
    public NoAVLCommit(Date timestamp, Commit first){
        this.timestamp = timestamp;
        this.commits = new ArrayList<>();
        this.commits.add(first);
        this.esquerda = null;
        this.direita = null;
        this.altura = 0;
    }

    // Adiciona um commit a um no (timestamps iguais)
    public void addCommit(Commit c){
        this.commits.add(c);
    }

    public Date getTimestamp() { return timestamp; }
    public List<Commit> getCommits() { return commits; }
    public NoAVLCommit getEsquerda() { return esquerda; }
    public NoAVLCommit getDireita() { return direita; }
    public int getAltura() { return altura; }

    public void setEsquerda(NoAVLCommit n) { this.esquerda = n; }
    public void setDireita(NoAVLCommit n) { this.direita = n; }
    public void setAltura(int h) { this.altura = h; }
}
