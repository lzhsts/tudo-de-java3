package while_enquanto;

import java.util.Scanner;

public class While_Exercicio_1 {
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.print("Digite o primeiro numero: ");
    int n1 = sc.nextInt();

    System.out.print("Digite o segundo numero: ");
    int n2 = sc.nextInt();

    if(n1 == n2){

        System.out.println("Esses números são iguais");

    } else {

        int menor = Math.min(n1, n2);
        int maior = Math.max(n1, n2);

        int cont = menor + 1;

        while(cont < maior){

            System.out.println(cont);

            cont++;
        }

    }

        sc.close();
    }
}
