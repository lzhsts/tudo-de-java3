import java.util.Scanner;


public class Atividade {
    public static void main(String[] args) {

        Scanner cadastrar = new Scanner(System.in);
        informacoes[] alunos = new informacoes[2];

        for(int i = 0; 1< alunos.length; i++){

            alunos[i] = new informacoes();

            System.out.println("qual o nome do aluno: ");
            alunos[i].nome = cadastrar.nextLine();

            System.out.println("qual a idade do aluno: ");
            alunos[i].idade = Integer.parseInt(cadastrar.nextLine());

            System.out.println("qual a materia: ");
            alunos[i].materia = cadastrar.nextLine();

            alunos[i].nota = Double.parseDouble(cadastrar.nextLine());

            System.out.println("---------------------------------------");

            System.out.println("\nAlunos cadastrados");
            for (int x = 0; x< alunos.length; x++) {
                System.out.println("nome do aluno" + alunos[i].nome);
                System.out.println("nome do aluno" + alunos[i].idade);
                System.out.println("nome do aluno" + alunos[i].materia);
            }
            cadastrar.close();
        }
    }
}
