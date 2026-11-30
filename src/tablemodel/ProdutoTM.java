package tablemodel;


import control.Produto;
import java.util.ArrayList;
import java.util.List;


public class ProdutoTM extends GenericTM<Produto> {


    private static final String[] COLUNAS = {"Nome", "Marca", "Data da compra", "Valor da venda", "Categoria",
            "Descrição", "Fornecedor", "Prateleira", "Quantidade"};


    public ProdutoTM() {
        this(new ArrayList<>());
    }


    public ProdutoTM(List<Produto> lista) {
        super(lista, COLUNAS, List.of(
                Produto::nome, Produto::marca, Produto::dataCompra, Produto::valorVenda,
                Produto::categoria, Produto::descricao, Produto::fornecedor, Produto::prateleira,
                Produto::quantidade));
    }


    public Produto getProduto(int indice) {
        return getLinha(indice);
    }
}