package control;

// Campos na mesma ordem das colunas da tabela produtos; codigoProduto é gerado pelo banco.
public record Produto(int id, String codigoProduto, String nome, String valorCompra, String marca,
        String valorVenda, String categoria, String descricao, String fornecedor, String prateleira,
        String dataCompra, String quantidade) {
}
