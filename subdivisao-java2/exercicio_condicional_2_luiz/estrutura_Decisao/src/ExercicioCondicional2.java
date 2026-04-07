import java.util.Scanner;

public class ExercicioCondicional2 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int x = 1500;
        int sac;
        int dep;
        System.out.println("simulador de conta bancaria");
        System.out.println("ver saldo-1");
        System.out.println("sacar-2");
        System.out.println("depositar-3");
        x = Integer.parseInt(entrada.nextLine());

        switch (x){

            case 1:
                System.out.println("o seu saldo é 1500 reais");
                break;
            case 2:
                System.out.println("quanto voce quer sacar? ");
                sac = Integer.parseInt(entrada.nextLine());
                if (sac<=x){
                    System.out.println("feito");
                }
                else {

                    System.out.println("voce nem tem tudo isso pra sacar");

                }
                break;
            case 3:
                System.out.println("quanto voce  quer depositar? ");
                dep = Integer.parseInt(entrada.nextLine());
                if (dep>0){

                    System.out.println("feito");


                }

                else {

                    System.out.println("ta de palhaçada comigo?");

                }
                break;

        }
    }
}
