/*
 * Aluno: Jonathan Rodrigues Feitosa
 * Prontuário: CB3030822
 * Matéria: CBTSWE1 – ADS 571
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Banco {

    private static List<Produto> lista = new ArrayList<>();
    private static int chaveSequencial = 1;

    // Produtos iniciais para popular o banco em memória
    static {
        Produto p1 = new Produto();
        p1.setId(chaveSequencial++);
        p1.setNome("Caneta Azul");
        p1.setUnidadeCompra(100);
        p1.setDescricao("Caneta esferográfica azul");
        p1.setQtdPrevistoMes(200.0);
        p1.setPrecoMaxComprado(1.50);
        lista.add(p1);

        Produto p2 = new Produto();
        p2.setId(chaveSequencial++);
        p2.setNome("Papel A4");
        p2.setUnidadeCompra(500);
        p2.setDescricao("Resma de papel A4 75g");
        p2.setQtdPrevistoMes(50.0);
        p2.setPrecoMaxComprado(25.90);
        lista.add(p2);
    }

    public void adiciona(Produto produto) {
        produto.setId(chaveSequencial++);
        lista.add(produto);
    }

    public List<Produto> getProdutos() {
        return lista;
    }

    public void removeProduto(int id) {
        Iterator<Produto> it = lista.iterator();
        while (it.hasNext()) {
            Produto p = it.next();
            if (p.getId() == id) {
                it.remove();
            }
        }
    }

    public Produto buscaProdutoPeloId(int id) {
        for (Produto p : lista) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
}