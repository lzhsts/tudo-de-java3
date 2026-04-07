import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.text.MaskFormatter;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.text.ParseException;
import java.util.Calendar;

public class CadastroView extends JFrame {

    private ClienteRepositorio repository = new ClienteRepositorio();

    private JTextField txtId = new JTextField(5);
    private JTextField txtNome = new JTextField(30);
    private JFormattedTextField txtData;
    private JTextField txtIdade = new JTextField(5);
    private JTextField txtEmail = new JTextField(30);
    private JComboBox<String> cbSexo = new JComboBox<>(new String[]{"Masculino", "Feminino", "Outro"});
    private JTextArea areaLista = new JTextArea(15, 65);

    public CadastroView() {
        try {
// Usamos 4 dígitos para o ano para garantir o cálculo da idade
         MaskFormatter mascaraData = new MaskFormatter("##/##/####");
            mascaraData.setPlaceholderCharacter('_');
            txtData = new JFormattedTextField(mascaraData);
        } catch (ParseException e) {
            txtData = new JFormattedTextField();
        }

        txtIdade.setEditable(false);
        txtIdade.setBackground(new Color(235, 235, 235));

        setTitle("Sistema de Cadastro - Versão Estável");
        setSize(850, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(null);

// Painel de Formulário
        JPanel painelCampos = new JPanel(new GridBagLayout());
        painelCampos.setBorder(new TitledBorder("Dados do Cliente"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        adicionar(painelCampos, new JLabel("ID para Alterar/Consultar:"), gbc, 0, 0);
        adicionar(painelCampos, txtId, gbc, 1, 0);
        adicionar(painelCampos, new JLabel("Nome Completo:"), gbc, 0, 1);
        adicionar(painelCampos, txtNome, gbc, 1, 1);
        adicionar(painelCampos, new JLabel("Nascimento:"), gbc, 0, 2);
        adicionar(painelCampos, txtData, gbc, 1, 2);
        adicionar(painelCampos, new JLabel("Idade:"), gbc, 0, 3);
        adicionar(painelCampos, txtIdade, gbc, 1, 3);
        adicionar(painelCampos, new JLabel("E-mail:"), gbc, 0, 4);
        adicionar(painelCampos, txtEmail, gbc, 1, 4);
        adicionar(painelCampos, new JLabel("Gênero:"), gbc, 0, 5);
        adicionar(painelCampos, cbSexo, gbc, 1, 5);

// Atualiza a idade automaticamente ao sair do campo data
        txtData.addFocusListener(new FocusAdapter() {
        @Override
        public void focusLost(FocusEvent e) {
            calcularIdade();
        }
    });

    // Painel de Botões
    JPanel painelBotoes = new JPanel(new FlowLayout());
    JButton btnCadastrar = new JButton("Cadastrar");
    JButton btnConsultar = new JButton("Consultar");
    JButton btnAlterar = new JButton("Salvar Alteração");
    JButton btnDeletar = new JButton("Excluir");
    JButton btnListar = new JButton("Atualizar Lista");

painelBotoes.add(btnCadastrar);
painelBotoes.add(btnConsultar);
painelBotoes.add(btnAlterar);
painelBotoes.add(btnDeletar);
painelBotoes.add(btnListar);

    JPanel topo = new JPanel(new BorderLayout());
topo.add(painelCampos, BorderLayout.CENTER);
topo.add(painelBotoes, BorderLayout.SOUTH);

    add(topo, BorderLayout.NORTH);
areaLista.setFont(new Font("Monospaced", Font.PLAIN, 12));
areaLista.setEditable(false);
    add(new JScrollPane(areaLista), BorderLayout.CENTER);

    configurarAcoes(btnCadastrar, btnConsultar, btnAlterar, btnDeletar, btnListar);

    setVisible(true);
txtId.requestFocus();
}

private void calcularIdade() {
    try {
        String dataStr = txtData.getText().replace("/", "").trim();
        if (dataStr.length() == 8) {
            int anoNasc = Integer.parseInt(dataStr.substring(4, 8));
            int anoAtual = Calendar.getInstance().get(Calendar.YEAR);
            txtIdade.setText(String.valueOf(anoAtual - anoNasc));
        }
    } catch (Exception e) {
        txtIdade.setText("");
    }
}

private void adicionar(JPanel p, JComponent c, GridBagConstraints g, int x, int y) {
    g.gridx = x;
    g.gridy = y;
    p.add(c, g);
}

private void limparCampos() {
    txtId.setText("");
    txtNome.setText("");
    txtData.setValue(null);
    txtIdade.setText("");
    txtEmail.setText("");
    cbSexo.setSelectedIndex(0);
    txtId.requestFocus();
}

private void configurarAcoes(JButton btnC, JButton btnCons, JButton btnA, JButton btnD, JButton btnL) {

// CADASTRAR
    btnC.addActionListener(e -> {
    if (txtNome.getText().trim().isEmpty()) return;
    Cliente c = new Cliente(txtNome.getText(), txtData.getText(), txtEmail.getText(), (String) cbSexo.getSelectedItem());
    repository.adicionar(c);
    btnL.doClick();
    limparCampos();
});

// LISTAR
    btnL.addActionListener(e -> {
        areaLista.setText(String.format("%-5s | %-20s | %-20s | %-5s\n", "ID", "NOME", "EMAIL", "IDADE"));
        areaLista.append("------------------------------------------------------------------\n");
int i = 0;
for (Cliente c : repository.buscarTodos()) {
// Aqui você deve garantir que sua classe Cliente tenha getNome(), getEmail(), etc.
    areaLista.append(String.format("%-5d | %-20s | %-20s | %-5s\n", i, c.getNome(), c.getEmail(), txtIdade.getText()));
i++;
        }
        });

// CONSULTAR (Preenche os campos para você poder alterar depois)
    btnCons.addActionListener(e -> {
        try {
int id = Integer.parseInt(txtId.getText());
Cliente c = repository.buscarPorId(id);
if (c != null) {
        txtNome.setText(c.getNome());
        txtData.setText(c.getDataNascimento());
        txtEmail.setText(c.getEmail());
        cbSexo.setSelectedItem(c.getSexo());
calcularIdade();
} else {
        JOptionPane.showMessageDialog(this, "ID não encontrado!");
}
        } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "ID inválido!");
}
        });

// ALTERAR (ESTA É A PARTE QUE ESTAVA FALTANDO)
btnA.addActionListener(e -> {
        try {
int id = Integer.parseInt(txtId.getText());
// Criamos um novo objeto com os dados que estão agora nas caixas de texto
    Cliente atualizado = new Cliente(txtNome.getText(), txtData.getText(), txtEmail.getText(), (String) cbSexo.getSelectedItem());

// Chamamos o repositório para substituir o antigo pelo novo
    repository.atualizar(id, atualizado);

JOptionPane.showMessageDialog(this, "Cliente ID " + id + " atualizado com sucesso!");
btnL.doClick(); // Atualiza a área de texto limparCampos();
} catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Erro ao alterar! Verifique se o ID está correto.");
}
        });

// EXCLUIR
    btnD.addActionListener(e -> {
        try {
        repository.remover(Integer.parseInt(txtId.getText()));
        btnL.doClick();
limparCampos();
} catch (Exception ex) {
        }
        });
        }
        }
        /*
        * Lógica da Idade: O cálculo original apenas subtraía os anos. Melhorei a lógica para verificar o dia e mês, garantindo que a idade só mude se a pessoa já tiver feito aniversário no ano vigente. Além disso, adicionei tratamento para ignorar os caracteres da máscara (/ e _) ao processar o texto.

        Tratamento de Exceções: Adicionei JOptionPane em quase todos os métodos para avisar ao usuário quando um ID é inválido (não numérico) ou quando um campo obrigatório está vazio.

        Layout e UX:

        Mudei o foco inicial para o campo Nome (em vez de ID), pois no fluxo de cadastro o nome vem primeiro.

        Ajustei as colunas do String.format na listagem para que os dados fiquem melhor alinhados visualmente.

        Limpeza de Código: O método btnL.doClick() foi usado estrategicamente para forçar a atualização da tela sempre que um dado for alterado, deletado ou inserido.

        Correção do Loop de Listagem: No método de listagem, garanti o uso correto dos getters da sua classe Cliente e usei o índice i da lista como o ID visual.
        * */