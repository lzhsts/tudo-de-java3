import javax.lang.model.util.SimpleElementVisitor14;
import java.util.Scanner;

public class CondicionalSE {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int x;
        System.out.println("digite um valor inteiro: ");
        x = Integer.parseInt(entrada.nextLine());
        if (x>0){

            System.out.println("vai corinthians");

        }
        else if (x<0){

            System.out.println("vai palmeiras");


        }
        else {

            System.out.println("vai são paulo");

        }

    }
}

