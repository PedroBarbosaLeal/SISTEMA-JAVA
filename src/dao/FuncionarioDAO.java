package dao;


import control.Funcionario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;


public class FuncionarioDAO extends GenericDAO<Funcionario> {


	private static final String COLUNAS =
			"nome, cpf, email, fixo, idade, salario, celular, numero, data1, departamento, funcao, observacao, sexo";


	public List<Funcionario> listar() {
		return consultar("SELECT id, " + COLUNAS + " FROM funcionarios ORDER BY id");
	}


	public boolean cpfEmUso(String cpf, int idIgnorado) {
		List<Funcionario> iguais = consultar(
				"SELECT id, " + COLUNAS + " FROM funcionarios WHERE cpf = ? AND id <> ?", cpf, idIgnorado);
		return !iguais.isEmpty();
	}


	public void inserir(Funcionario f) {
		executar("INSERT INTO funcionarios (" + COLUNAS + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
				f.nome(), f.cpf(), f.email(), f.fone(), f.idade(), f.salario(), f.celular(), f.numero(), f.data(),
				f.departamento(), f.funcao(), f.observacao(), f.sexo());
	}


	public void atualizar(Funcionario f) {
		executar("UPDATE funcionarios SET nome = ?, cpf = ?, email = ?, fixo = ?, idade = ?, salario = ?,"
						+ " celular = ?, numero = ?, data1 = ?, departamento = ?, funcao = ?, observacao = ?,"
						+ " sexo = ? WHERE id = ?",
				f.nome(), f.cpf(), f.email(), f.fone(), f.idade(), f.salario(), f.celular(), f.numero(), f.data(),
				f.departamento(), f.funcao(), f.observacao(), f.sexo(), f.id());
	}


	public void excluir(int id) {
		executar("DELETE FROM funcionarios WHERE id = ?", id);
	}


	public void excluirTodos() {
		executar("DELETE FROM funcionarios");
	}


	@Override
	protected Funcionario mapear(ResultSet rs) throws SQLException {
		return new Funcionario(rs.getInt("id"), rs.getString("nome"), rs.getString("cpf"), rs.getString("email"),
				rs.getString("fixo"), rs.getString("idade"), rs.getString("salario"), rs.getString("celular"),
				rs.getString("numero"), rs.getString("data1"), rs.getString("departamento"),
				rs.getString("funcao"), rs.getString("observacao"), rs.getString("sexo"));
	}
}