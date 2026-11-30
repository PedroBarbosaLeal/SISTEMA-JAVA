package service;

import control.Produto;
import dao.ProdutoDAO;
import java.util.List;

public class ProdutoService {

    private static final String DATA_VAZIA = "  /  /    ";

    private final ProdutoDAO dao = new ProdutoDAO();

    public List<Produto> listar() {
        return dao.listar();
    }

    public List<Produto> pesquisar(String campo, String termo) {
        return dao.pesquisar(campo, termo);
    }

    public void cadastrar(Produto p) {
        if (p.nome().isEmpty() || DATA_VAZIA.equals(p.data_da_compra())) {
            throw new ValidacaoException("Nome ou Data da compra não inserido.");
        }
        dao.inserir(p);
    }

    public void atualizar(Produto p) {
        if (p.nome().isEmpty()) {
            throw new ValidacaoException("Nome não inserido.");
        }
        dao.atualizar(p);
    }

    public void excluir(int id) {
        dao.excluir(id);
    }

    public void excluirTodos() {
        dao.excluirTodos();
    }

    public String gerarTxt() {
        return dao.gerarTxt();
    }
}
