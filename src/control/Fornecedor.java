package control;

// Campos na mesma ordem das colunas da tabela fornecedores.
public record Fornecedor(int id, String nome, String cnpj, String email, String fone, String numero, String descricao,
        String celular, String cep, String bairro, String estado, String cidade, String rua) {
}
