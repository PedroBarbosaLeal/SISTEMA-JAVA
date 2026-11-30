package service;

import control.Fornecedor;
import dao.FornecedorDAO;
import java.util.List;

public class FornecedorService {

    private static final String CNPJ_VAZIO = "  .   .   /    -  ";

    private final FornecedorDAO dao = new FornecedorDAO();

    public List<Fornecedor> listar() {
        return dao.listar();
    }

    public void cadastrar(Fornecedor f) {
        validar(f);
        dao.inserir(f);
    }

    public void atualizar(Fornecedor f) {
        validar(f);
        dao.atualizar(f);
    }

    public void excluir(int id) {
        dao.excluir(id);
    }

    public void excluirTodos() {
        dao.excluirTodos();
    }

    private void validar(Fornecedor f) {
        if (f.nome().isEmpty() || CNPJ_VAZIO.equals(f.cnpj())) {
            throw new ValidacaoException("Nome ou CNPJ não inserido.");
        }
        if (dao.cnpjEmUso(f.cnpj(), f.id())) {
            throw new ValidacaoException("O CNPJ já existe na lista de registros.");
        }
    }
}
