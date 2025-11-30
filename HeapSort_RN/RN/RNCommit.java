package HeapSort_RN.RN;

import geradorBasePratica1.Commit;
import java.util.*;

public class RNCommit {
    private NoRNCommit root;
    // o jardineiro é jesus, e as arveres somos nozes
    public RNCommit() {
        root = null;
    }

    // funcao de inserir
    public void insert(Commit c) {
        Date key = c.getTimestamp();

        if (root == null) {
            NoRNCommit no = new NoRNCommit(key, c);
            no.cor = NoRNCommit.BLACK;
            root = no;
            return;
        }

        NoRNCommit parent = null;
        NoRNCommit cur = root;

        while (cur != null) {
            int cmp = key.compareTo(cur.timestamp);
            if (cmp == 0) {
                cur.adicionarCommit(c);
                return;
            }
            parent = cur;
            cur = (cmp < 0) ? cur.esquerda : cur.direita;
        }

        // Cria novo nó vermelho
        NoRNCommit z = new NoRNCommit(key, c);
        z.pai = parent;

        if (key.compareTo(parent.timestamp) < 0)
            parent.esquerda = z;
        else
            parent.direita = z;

        fixInsert(z);
    }

    // fixUP da insercao
    private void fixInsert(NoRNCommit z) {

        while (z.pai != null && z.pai.cor == NoRNCommit.RED) {

            NoRNCommit p = z.pai;
            NoRNCommit g = p.pai;

            if (g == null) break;


            // CASO: PAI É FILHO ESQUERDO DO AVÔ
            if (p == g.esquerda) {

                NoRNCommit tio = g.direita;

                if (tio != null && tio.cor == NoRNCommit.RED) {
                    // Caso 1 — tio vermelho
                    p.cor = NoRNCommit.BLACK;
                    tio.cor = NoRNCommit.BLACK;
                    g.cor = NoRNCommit.RED;
                    z = g;
                } else {
                    if (z == p.direita) {
                        rotateLeft(p);
                        z = p;
                        p = z.pai;
                    }
                    p.cor = NoRNCommit.BLACK;
                    g.cor = NoRNCommit.RED;
                    rotateRight(g);
                }

            }

            // CASO: PAI É FILHO DIREITO DO AVÔ (simétrico)
            else {

                NoRNCommit tio = g.esquerda;

                if (tio != null && tio.cor == NoRNCommit.RED) {
                    p.cor = NoRNCommit.BLACK;
                    tio.cor = NoRNCommit.BLACK;
                    g.cor = NoRNCommit.RED;
                    z = g;
                } else {
                    if (z == p.esquerda) {
                        rotateRight(p);
                        z = p;
                        p = z.pai;
                    }
                    p.cor = NoRNCommit.BLACK;
                    g.cor = NoRNCommit.RED;
                    rotateLeft(g);
                }
            }
        }

        root.cor = NoRNCommit.BLACK;
    }


    // ROtacao a esquerda
    private void rotateLeft(NoRNCommit x) {
        if (x == null) return;
        NoRNCommit y = x.direita;
        if (y == null) return;

        x.direita = y.esquerda;
        if (y.esquerda != null) {
            y.esquerda.pai = x;
        }

        y.pai = x.pai;
        if (x.pai == null)
            root = y;
        else if (x == x.pai.esquerda)
            x.pai.esquerda = y;
        else
            x.pai.direita = y;

        y.esquerda = x;
        x.pai = y;
    }


    // Rotacao a direita
    private void rotateRight(NoRNCommit x) {
        if (x == null) return;
        NoRNCommit y = x.esquerda;
        if (y == null) return;

        x.esquerda = y.direita;
        if (y.direita != null) {
            y.direita.pai = x;
        }

        y.pai = x.pai;
        if (x.pai == null)
            root = y;
        else if (x == x.pai.direita)
            x.pai.direita = y;
        else
            x.pai.esquerda = y;

        y.direita = x;
        x.pai = y;
    }


    // preorder (pro o Heap)
    public Date[] getChavesPreOrderArray() {
        List<Date> lista = new ArrayList<>();
        preOrder(root, lista);
        return lista.toArray(new Date[0]);
    }

    private void preOrder(NoRNCommit node, List<Date> out) {
        if (node == null) return;
        out.add(node.timestamp);
        preOrder(node.esquerda, out);
        preOrder(node.direita, out);
    }


    // busca lista de comits
    public List<Commit> getLista(Date ts) {
        List<Commit> r = buscaLista(root, ts);
        return (r == null) ? Collections.emptyList() : r;
    }

    private List<Commit> buscaLista(NoRNCommit node, Date ts) {
        if (node == null) return null;

        int cmp = ts.compareTo(node.timestamp);
        if (cmp == 0) return node.commits;
        if (cmp < 0) return buscaLista(node.esquerda, ts);
        return buscaLista(node.direita, ts);
    }

    public NoRNCommit getRoot() {
        return root;
    }
}
