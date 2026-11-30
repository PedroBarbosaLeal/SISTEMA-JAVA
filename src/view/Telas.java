package view;

import db.DataAccessException;
import java.awt.Color;
import java.awt.Component;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.text.JTextComponent;
import service.ValidacaoException;

/**
 * Rotinas comuns nas telas de cadastro.
 */
final class Telas {

    // Cor da linha selecionada enquanto o registro está sendo editado.
    static final Color COR_EDICAO = Color.ORANGE;

    private Telas() {
    }

    static void habilitar(boolean ligado, JComponent... componentes) {
        for (JComponent componente : componentes) {
            componente.setEnabled(ligado);
        }
    }

    static void limpar(JTextComponent... campos) {
        for (JTextComponent campo : campos) {
            campo.setText("");
        }
    }

    static void definirLarguras(JTable tabela, int... larguras) {
        for (int i = 0; i < larguras.length; i++) {
            tabela.getColumnModel().getColumn(i).setPreferredWidth(larguras[i]);
        }
    }

    static void avisar(Component tela, ValidacaoException e) {
        JOptionPane.showMessageDialog(tela, e.getMessage(), "Não é possível salvar", JOptionPane.ERROR_MESSAGE);
    }

    static void erroBanco(Component tela, DataAccessException e) {
        JOptionPane.showMessageDialog(tela, e.getMessage(), "Erro no banco de dados", JOptionPane.ERROR_MESSAGE);
    }

    static boolean confirmarLimpeza(Component tela, String registros) {
        int resposta = JOptionPane.showConfirmDialog(tela,
                "Apagar TODOS os " + registros + " do banco? Essa ação não pode ser desfeita.",
                "Limpar tabela", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        return resposta == JOptionPane.YES_OPTION;
    }
}

