public class Principal {
    public static void main(String[] args) {
        //instanciando a classe PESSOA() com os dados do construtor
        Pessoa p1 = new Pessoa("luiz", 16, 'M', "rua luta popular 155");

        //"exibindo os dados da Pessoa"
        System.out.println("relatorio da pessoa");
        p1.exibirinformacoes();//unica forma de ver os dados privados
    }
}
