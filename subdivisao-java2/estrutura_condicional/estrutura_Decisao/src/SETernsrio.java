import java.util.Scanner;

public class SETernsrio {

    public static void main(String[] args) {

        /*
        se ternario é um if de uma unica linha retorna true ou false
        condição ? expressão 1: expressão 2
        exemplo 12>2 ? true: false

        */

        Scanner nota = new Scanner(System.in);

        int nota1;
        System.out.println("digite sua nota: ");
        nota1 = Integer.parseInt(nota.nextLine());

String situacao = nota1>8 ?   "passou de ano" : "repetiu de ano";
        System.out.println("o aluno " + situacao);

    }

}
