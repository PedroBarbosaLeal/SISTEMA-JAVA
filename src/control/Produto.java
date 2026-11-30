package control;


public class Produto {

    public int id;
    public String codigo_produto;
    public String nome;
    public String valor_da_compra;
    public String marca;
    public String data_da_compra;
    public String valor_da_venda;
    public String categoria;
    public String descricao;
    public String fornecedor;
    public String prateleira;
    public String quant;

    public Produto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMarca() {
        return marca;
    }

    public String getData_da_compra() {
        return data_da_compra;
    }

    public String getValor_da_venda() {
        return valor_da_venda;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getFornecedor() {
        return fornecedor;
    }

    public String getPrateleira() {
        return prateleira;
    }

    public String getQuant() {
        return quant;
    }
}