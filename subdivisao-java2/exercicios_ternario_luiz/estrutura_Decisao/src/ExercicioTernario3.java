import java.util.Scanner;

public class ExercicioTernario3 {

    public static void main(String[] args) {

        Scanner nota = new Scanner(System.in);

        int temperatura = 12;
        String situacao = temperatura >=30 ?   "esta quente" : "esta frio";
        System.out.println(situacao);

    }

}
