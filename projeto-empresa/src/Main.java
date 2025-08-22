package src;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Coletando dados do Departamento
        System.out.println("--- Dados do Departamento ---");
        System.out.print("Digite o código do departamento: ");
        int codDepto = scanner.nextInt();
        scanner.nextLine(); // Limpar o buffer do teclado

        System.out.print("Digite o nome do departamento: ");
        String nomeDepto = scanner.nextLine();

        // Criando o objeto Departamento
        Departamento depto = new Departamento(codDepto, nomeDepto);

        // Coletando dados do Funcionario
        System.out.println("\n--- Dados do Funcionário ---");
        System.out.print("Digite a matrícula do funcionário: ");
        int matriculaFunc = scanner.nextInt();
        scanner.nextLine(); // Limpar o buffer do teclado

        System.out.print("Digite o nome do funcionário: ");
        String nomeFunc = scanner.nextLine();

        // Criando o objeto Funcionario
        Funcionario funcionario = new Funcionario(matriculaFunc, nomeFunc, depto);

        // Imprimindo os dados do funcionário
        System.out.println("\n--- Dados do Funcionário Criado ---");
        System.out.println(funcionario.toString());

        scanner.close();
    }
}