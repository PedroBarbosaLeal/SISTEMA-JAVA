package service;

import control.Cliente;
import dao.ClienteDAO;
import java.util.List;

public class ClienteService {

    private static final String CPF_VAZIO = "   .   .   -  ";

    private final ClienteDAO dao = new ClienteDAO();

    public List<Cliente> listar() {
        return dao.listar();
    }

    public void cadastrar(Cliente c) {
        validar(c);
        dao.inserir(c);
    }

    public void atualizar(Cliente c) {
        validar(c);
        dao.atualizar(c);
    }

    public void excluir(int id) {
        dao.excluir(id);
    }

    public void excluirTodos() {
        dao.excluirTodos();
    }

    private void validar(Cliente c) {
        if (c.nome().isEmpty() || CPF_VAZIO.equals(c.cpf())) {
            throw new ValidacaoException("Nome ou CPF não inserido.");
        }
        if (dao.cpfEmUso(c.cpf(), c.id())) {
            throw new ValidacaoException("O CPF já existe na lista de registros.");
        }
    }
}
