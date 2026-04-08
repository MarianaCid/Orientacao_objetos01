import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Aluno a = new Aluno();
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o nome do Aluno:");
        a.nome = entrada.next();

        System.out.print("Digite o rm:");
        a.rm = entrada.nextInt();

        System.out.print("Digite o curso do aluno:");
        a.curso = entrada.next();

        System.out.print("Digite a nota 1:");
        a.nota1 = entrada.nextDouble();

        System.out.print("Digite a nota 2:");
        a.nota2 = entrada.nextDouble();
    }
}
