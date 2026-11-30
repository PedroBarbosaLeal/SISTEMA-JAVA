package service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import control.Cliente;
import control.Fornecedor;
import control.Funcionario;
import control.Produto;
import org.junit.jupiter.api.Test;

// Não usa o banco: as validações barram o registro antes de chamar o DAO.
class ValidacaoServiceTest {

    private static final String CPF_VAZIO = "   .   .   -  ";
    private static final String CNPJ_VAZIO = "  .   .   /    -  ";
    private static final String DATA_VAZIA = "  /  /    ";

    private Cliente cliente(String nome, String cpf) {
        return new Cliente(0, nome, cpf, null, null, null, null, null, null, null, null, null, null, null);
    }

    private Funcionario funcionario(String nome, String cpf) {
        return new Funcionario(0, nome, cpf, null, null, null, null, null, null, null, null, null, null, null);
    }

    private Produto produto(String nome, String data) {
        return new Produto(0, null, nome, null, null, null, null, null, null, null, data, null);
    }

    @Test
    void clienteSemNomeOuSemCpfNaoECadastrado() {
        ClienteService service = new ClienteService();

        ValidacaoException semNome = assertThrows(ValidacaoException.class,
                () -> service.cadastrar(cliente("", "111.111.111-11")));
        assertEquals("Nome ou CPF não inserido.", semNome.getMessage());
        assertThrows(ValidacaoException.class, () -> service.atualizar(cliente("Cliente A", CPF_VAZIO)));
    }

    @Test
    void fornecedorSemCnpjNaoECadastrado() {
        FornecedorService service = new FornecedorService();
        Fornecedor semCnpj = new Fornecedor(0, "Fornecedor A", CNPJ_VAZIO, null, null, null, null, null, null,
                null, null, null, null);

        assertThrows(ValidacaoException.class, () -> service.cadastrar(semCnpj));
    }

    @Test
    void funcionarioSemNomeNaoECadastrado() {
        FuncionarioService service = new FuncionarioService();

        assertThrows(ValidacaoException.class, () -> service.cadastrar(funcionario("", "111.111.111-11")));
        assertThrows(ValidacaoException.class, () -> service.cadastrar(funcionario("Funcionario A", CPF_VAZIO)));
    }

    @Test
    void produtoPrecisaDeNomeEDataParaCadastrarESoDeNomeParaAtualizar() {
        ProdutoService service = new ProdutoService();

        assertThrows(ValidacaoException.class, () -> service.cadastrar(produto("", "01/02/2020")));
        assertThrows(ValidacaoException.class, () -> service.cadastrar(produto("ARROZ", DATA_VAZIA)));
        assertThrows(ValidacaoException.class, () -> service.atualizar(produto("", "01/02/2020")));
    }
}
