package view;

import java.util.List;
import javax.swing.JComponent;

/**
 * Rotinas comuns nas telas de cadastro.
 */
final class Telas {

    static final List<String> MODOS = List.of("Novo", "Editar", "Excluir", "Selecao");

    private Telas() {
    }

    static void habilitar(boolean ligado, JComponent... componentes) {
        for (JComponent componente : componentes) {
            componente.setEnabled(ligado);
        }
    }
}

