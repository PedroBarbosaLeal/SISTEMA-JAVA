package dao;


import control.Cliente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;


public class ClienteDAO extends GenericDAO<Cliente> {


	private static final String COLUNAS =
			"nome, cpf, fixo, idade, cidade, sexo, celular, email, cep, estado, bairro, numero, rua";


	public List<Cliente> listar() {
		return consultar("SELECT id, " + COLUNAS + " FROM cliente ORDER BY id");
	}


	public boolean cpfEmUso(String cpf, int idIgnorado) {
		List<Cliente> iguais = consultar(
				"SELECT id, " + COLUNAS + " FROM cliente WHERE cpf = ? AND id <> ?", cpf, idIgnorado);
		return !iguais.isEmpty();
	}


	public void inserir(Cliente c) {
		executar("INSERT INTO cliente (" + COLUNAS + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
				c.nome(), c.cpf(), c.fone(), c.idade(), c.cidade(), c.sexo(), c.celular(),
				c.email(), c.cep(), c.estado(), c.bairro(), c.numero(), c.rua());
	}


	public void atualizar(Cliente c) {
		executar("UPDATE cliente SET nome = ?, cpf = ?, fixo = ?, idade = ?, cidade = ?, sexo = ?, celular = ?,"
						+ " email = ?, cep = ?, estado = ?, bairro = ?, numero = ?, rua = ? WHERE id = ?",
				c.nome(), c.cpf(), c.fone(), c.idade(), c.cidade(), c.sexo(), c.celular(),
				c.email(), c.cep(), c.estado(), c.bairro(), c.numero(), c.rua(), c.id());
	}


	public void excluir(int id) {
		executar("DELETE FROM cliente WHERE id = ?", id);
	}


	public void excluirTodos() {
		executar("DELETE FROM cliente");
	}


	@Override
	protected Cliente mapear(ResultSet rs) throws SQLException {
		return new Cliente(rs.getInt("id"), rs.getString("nome"), rs.getString("cpf"), rs.getString("fixo"),
				rs.getString("idade"), rs.getString("cidade"), rs.getString("sexo"), rs.getString("celular"),
				rs.getString("email"), rs.getString("cep"), rs.getString("estado"), rs.getString("bairro"),
				rs.getString("numero"), rs.getString("rua"));
	}
}