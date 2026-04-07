import java.util.Scanner;

public class Desafio2 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int x;
        System.out.println("digite o codigo a ser recebido: ");
        x = Integer.parseInt(entrada.nextLine());

        switch (x){

            case 1:
                System.out.println("alimentos pereciveis");
                System.out.println("corredor A");
                break;
            case 2:
                System.out.println("limpeza");
                System.out.println("corredor B");
                break;
            case 3:
                System.out.println("eletronicos");
                System.out.println("corredor C");
                break;
            case 4:
                System.out.println("vestuario");
                System.out.println("corredor D");
                break;
            case 5:
                System.out.println("moveis");
                System.out.println("corredor E");
                break;
            default:
                System.out.println("categoria desconhecida");
                System.out.println("entrada de triagem");
                break;



        }






    }


}
