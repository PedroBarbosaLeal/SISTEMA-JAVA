package tablemodel;


import control.Cliente;
import java.util.ArrayList;
import java.util.List;


public class ClienteTM extends GenericTM<Cliente> {


    private static final String[] COLUNAS = {"Nome", "CPF", "Fixo", "Idade", "Cidade", "Sexo", "Celular",
            "E-mail", "CEP", "Estado", "Bairro", "Número", "Rua"};


    public ClienteTM() {
        this(new ArrayList<>());
    }


    public ClienteTM(List<Cliente> lista) {
        super(lista, COLUNAS, List.of(
                Cliente::nome, Cliente::cpf, Cliente::fone, Cliente::idade, Cliente::cidade,
                Cliente::sexo, Cliente::celular, Cliente::email, Cliente::cep, Cliente::estado,
                Cliente::bairro, Cliente::numero, Cliente::rua));
    }


    public Cliente getCliente(int indice) {
        return getLinha(indice);
    }
}