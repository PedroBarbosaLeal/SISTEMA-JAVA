package service;

import control.Funcionario;
import dao.FuncionarioDAO;
import java.util.List;

public class FuncionarioService {

    private static final String CPF_VAZIO = "   .   .   -  ";

    private final FuncionarioDAO dao = new FuncionarioDAO();

    public List<Funcionario> listar() {
        return dao.listar();
    }

    public void cadastrar(Funcionario f) {
        validar(f);
        dao.inserir(f);
    }

    public void atualizar(Funcionario f) {
        validar(f);
        dao.atualizar(f);
    }

    public void excluir(int id) {
        dao.excluir(id);
    }

    public void excluirTodos() {
        dao.excluirTodos();
    }

    private void validar(Funcionario f) {
        if (f.nome().isEmpty() || CPF_VAZIO.equals(f.cpf())) {
            throw new ValidacaoException("Nome ou CPF não inserido.");
        }
        if (dao.cpfEmUso(f.cpf(), f.id())) {
            throw new ValidacaoException("O CPF já existe na lista de registros.");
        }
    }
}
