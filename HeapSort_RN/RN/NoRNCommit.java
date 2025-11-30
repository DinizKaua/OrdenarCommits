package HeapSort_RN.RN;

import geradorBasePratica1.Commit;
import java.util.*;

public class NoRNCommit {
    public static final boolean RED = true;
    public static final boolean BLACK = false;
    
    public Date timestamp;
    List<Commit> commits;
    public boolean cor;
    public NoRNCommit esquerda;
    public NoRNCommit direita;
    public NoRNCommit pai;

    // Constrtutr
    public NoRNCommit(Date ts, Commit primeiro){
        this.timestamp = ts;
        this.commits = new ArrayList<Commit>();
        this.commits.add(primeiro);
        this.cor = RED;
        this.direita = null;
        this.esquerda = null;
        this.pai = null;
    }

    // agrupa commits iguais
    public void adicionarCommit(Commit c){
        this.commits.add(c);
    }
}
