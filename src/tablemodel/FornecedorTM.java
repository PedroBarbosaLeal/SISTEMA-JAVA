package tablemodel;


import control.Fornecedor;
import java.util.ArrayList;
import java.util.List;


public class FornecedorTM extends GenericTM<Fornecedor> {


    private static final String[] COLUNAS = {"Nome", "CNPJ", "E-mail", "Fone", "Numero", "Descricao",
            "Celular", "CEP", "Bairro", "Estado", "Cidade", "Rua"};


    public FornecedorTM() {
        this(new ArrayList<>());
    }


    public FornecedorTM(List<Fornecedor> lista) {
        super(lista, COLUNAS, List.of(
                Fornecedor::nome, Fornecedor::cnpj, Fornecedor::email, Fornecedor::fone,
                Fornecedor::numero, Fornecedor::descricao, Fornecedor::fonec, Fornecedor::cep,
                Fornecedor::bairro, Fornecedor::estado, Fornecedor::cidade, Fornecedor::rua));
    }


    public Fornecedor getFornecedor(int indice) {
        return getLinha(indice);
    }
}