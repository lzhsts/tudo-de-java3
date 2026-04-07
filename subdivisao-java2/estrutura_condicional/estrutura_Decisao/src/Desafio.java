import java.util.Scanner;

public class Desafio {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int x;
        System.out.println("quantos anos voce tem? ");
        x = Integer.parseInt(entrada.nextLine());
        if (x>=18){

            System.out.println("pode entrar");

        }
        else{

            System.out.println("vaza, criança!");


        }

    }


}
