public class Cadastro {
    public static void main(String[] args) {

        //array - capitulo 8 - pagina 169 da apostila modulo 1 java

    Pessoa pessoas[] = new Pessoa[2]; //declara que vai armazenar 2 tipos  de elemento do tipo pessoa
    pessoas[0] = new Pessoa(); //cria instancia para ocorrencia 0
    pessoas[0].altura = 1.68;
    pessoas[0].peso = 70;

    pessoas[1] = new Pessoa(); //cria instancia para ocorrencia 1
    pessoas[1].altura = 1.77;
    pessoas[1].peso = 60;

    //impressao de dados
    System.out.println("mostrando os dados da matriz pessoa posicao 0");
    System.out.println("altura :" + pessoas[0].altura);
    System.out.println("peso :" + pessoas[0].peso);

    //pessoa posicao 1
    System.out.println("mostrando os dados da matriz pessoa posicao 0");
    System.out.println("altura :" + pessoas[1].altura);
    System.out.println("peso :" + pessoas[1].peso);
    }
}
