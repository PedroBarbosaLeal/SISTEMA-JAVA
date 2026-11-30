package control;

// Campos na mesma ordem das colunas da tabela cliente.
public record Cliente(int id, String nome, String cpf, String fone, String idade, String cidade, String sexo,
        String celular, String email, String cep, String estado, String bairro, String numero, String rua) {
}
