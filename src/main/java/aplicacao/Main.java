package aplicacao;

import javax.swing.UIManager;
import visao.TelaPrincipal;

/**
 * Classe de entrada do sistema (camada de aplicação).
 */
public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new javax.swing.plaf.nimbus.NimbusLookAndFeel());
        } catch (Exception e) {
            // Se o Nimbus não estiver disponível, mantém o visual padrão.
        }
        java.awt.EventQueue.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }
}
