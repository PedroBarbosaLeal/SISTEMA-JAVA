package control;

// Campos na mesma ordem das colunas da tabela funcionarios.
public record Funcionario(int id, String nome, String cpf, String email, String fone, String idade, String salario,
        String celular, String numero, String data, String departamento, String funcao, String observacao,
        String sexo) {
}
