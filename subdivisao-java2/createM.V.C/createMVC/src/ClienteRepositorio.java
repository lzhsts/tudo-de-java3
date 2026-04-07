import java.util.ArrayList;
import java.util.List;

public class ClienteRepositorio {

    private List<Cliente> listadeclientes = new ArrayList<>();

    public void adicionar(Cliente c){
        listadeclientes.add(c);
    }

    // CORREÇÃO: Nome alterado para buscarTodos (camelCase) para bater com a View
    public List<Cliente> buscarTodos(){
        return listadeclientes;
    }

    public void remover(int id){
        if (id >= 0 && id < listadeclientes.size()){
            listadeclientes.remove(id);
        }
    }

    // CORREÇÃO: Adicionado o tipo 'int' para id e o nome da variável 'c' para Cliente
    public void atualizar(int id, Cliente c){
        if (id >= 0 && id < listadeclientes.size()){
            listadeclientes.set(id, c);
        }
    }

    public Cliente buscarPorId(int id){
        if (id >= 0 && id < listadeclientes.size()){
            return listadeclientes.get(id);
        }
        return null;
    }
}

    /*
    * Alterações Feitas:
    Lógica de Idade Refinada: O cálculo anterior era apenas uma subtração de anos. O novo código valida se o dia e o mês atuais já
    *  passaram da data de nascimento, garantindo uma idade precisa. Também limpa caracteres da máscara (/ e _) antes de converter para inteiro.

    Tratamento de Erros (UX): Implementação de JOptionPane para feedbacks reais (ex: avisar se o ID não for número ou se o cliente não existir).

    Fluxo de Trabalho: Mudei o requestFocus inicial para o campo Nome, pois é o primeiro campo preenchido em novos cadastros. O foco volta
    * para o nome após limpar os campos.

    Estética da Listagem: Aumentei o espaçamento no String.format e utilizei o método repeat() para criar a linha divisória, tornando a
    *visualização dos dados na JTextArea mais profissional.

    Segurança na Exclusão: Adicionei um diálogo de confirmação (showConfirmDialog) antes de remover um registro para evitar cliques acidentais.

    Sincronização: Uso sistemático do btnL.doClick() após operações de escrita (CUD) para manter a lista visual sempre atualizada com o repositório.
    *
* */