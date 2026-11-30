package tablemodel;


import control.Funcionario;
import java.util.ArrayList;
import java.util.List;


public class FuncionarioTM extends GenericTM<Funcionario> {


    private static final String[] COLUNAS = {"Nome", "CPF", "E-mail", "Fone", "Idade", "Salário", "Celular",
            "Número", "Data de entrega", "Departamento", "Função", "Observação", "Sexo"};


    public FuncionarioTM() {
        this(new ArrayList<>());
    }


    public FuncionarioTM(List<Funcionario> lista) {
        super(lista, COLUNAS, List.of(
                Funcionario::nome, Funcionario::cpf, Funcionario::email, Funcionario::fone,
                Funcionario::idade, Funcionario::salario, Funcionario::celular, Funcionario::numero,
                Funcionario::data, Funcionario::departamento, Funcionario::funcao,
                Funcionario::observacao, Funcionario::sexo));
    }


    public Funcionario getFuncionario(int indice) {
        return getLinha(indice);
    }
}