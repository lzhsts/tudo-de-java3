import java.util.Scanner;

public class ExercicioTernario {

    public static void main(String[] args) {

        Scanner nota = new Scanner(System.in);

        int numero = 9;
        String tipo = (numero%2 == 0)? "é par" : "é impar";
        System.out.println("digite sua nota: " + tipo);


    }

}
