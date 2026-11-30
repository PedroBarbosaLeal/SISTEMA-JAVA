package control;

// Campos na mesma ordem das colunas da tabela produtos; codigo_produto é gerado pelo banco.
public record Produto(int id, String codigo_produto, String nome, String valor_da_compra, String marca,
        String valor_da_venda, String categoria, String descricao, String fornecedor, String prateleira,
        String data_da_compra, String quant) {
}
