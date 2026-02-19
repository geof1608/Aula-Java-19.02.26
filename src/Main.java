import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Aluno a = new Aluno();
        Scanner entrada = new Scanner(System.in);

        System.out.print("RM:");
        a.rm = entrada.nextInt();
        System.out.print("Curso:");
        a.curso = entrada.next();
        System.out.print("Nome:");
        a.nome = entrada.next();
        System.out.print("Nota 1:");
        a.nota1 = entrada.nextDouble();
        System.out.print("Nota 2:");
        a.nota2 = entrada.nextDouble();

        System.out.println("Média = " + a.calcularMedia());
        System.out.println("Situação = " + a.status());
    }
}
