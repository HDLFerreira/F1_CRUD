package src;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import src.service.PilotoService;
import src.service.EquipeService;
import src.view.TelaPrincipal;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Mantém o visual padrão do Swing caso o tema do sistema não esteja disponível.
            }

            PilotoService pilotoService = new PilotoService();
            EquipeService equipeService = new EquipeService();
            TelaPrincipal tela = new TelaPrincipal(pilotoService, equipeService);
            tela.setVisible(true);
        });
    }
}