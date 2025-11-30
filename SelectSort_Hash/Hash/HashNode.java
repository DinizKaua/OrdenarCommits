package SelectSort_Hash.Hash;

import java.util.*;
import geradorBasePratica1.Commit;

public class HashNode {
    public Date key; // Timestamps
    public List<Commit> lista;
    public HashNode next;

    // Usando o metodo de encadeamento
    public HashNode(Date key, Commit primeiro){
        this.key = key;
        this.lista = new ArrayList<>();
        this.lista.add(primeiro);
        this.next = null;
    }
}
