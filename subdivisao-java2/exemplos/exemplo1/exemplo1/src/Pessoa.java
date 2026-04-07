public class Pessoa {
    //definicao de classe pessoa
    private int idade;
    private String nome;
    private char sexo;
    private String endereco;

    //metodo contrutor: usado para criar objetos ja com informacao
    public Pessoa(String nome, int idade, char sexo, String endereco){

        this.nome = nome;
        this.endereco = endereco;
        this.idade = idade;
        this.sexo = sexo;

    };
    //metodo(funcao) para imprimir os dados da pessoa
    public void exibirinformacoes(){

        System.out.println("nome : " + nome);
        System.out.println("idade : " + idade);
        System.out.println("endereço : " + endereco);
        System.out.println("sexo : " + sexo);



    };
};
