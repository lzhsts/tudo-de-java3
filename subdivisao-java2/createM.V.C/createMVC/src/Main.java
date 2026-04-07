import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            CadastroView tela = new CadastroView();

            tela.setLocationRelativeTo(null);

            tela.setVisible(true);

                }
        );
    }
}
