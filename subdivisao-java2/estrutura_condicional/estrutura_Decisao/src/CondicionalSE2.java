import java.util.Scanner;

public class CondicionalSE2 {

        public static void main(String[] args) {

            Scanner entrada = new Scanner(System.in);
            int x;
            System.out.println("digite um valor ");
            x = Integer.parseInt(entrada.nextLine());
            if ((x>=1) && (x<=10)){

                System.out.println("pertence ao itervalo de 1 até 10");

            }
            else{

                System.out.println("não pertence ao itervalo de 1 até 10");


            }

        }


    }
