import java.util.Scanner;

public class ExercicioTernario2 {

    public static void main(String[] args) {

        Scanner nota = new Scanner(System.in);

        int gastos;
        int desconto = 10;
        System.out.println("ola, quanto voce quer gastar? ");
        gastos = Integer.parseInt(nota.nextLine());

        String situacao = gastos >100 ?   "so porque voce é gente boa sua compra vai ficar " + (gastos-desconto) : "ficou " + gastos;
        System.out.println(situacao);

    }

}
