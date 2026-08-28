package application;

import entities.Funcionario;
import java.util.ArrayList;
import java.util.Scanner;

public class CadastroFuncionarios {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        ArrayList<Funcionario> listaFuncionarios = new ArrayList<>();

        int opcao = 0;

        while (opcao != 4) {
            System.out.println("1 - Cadastrar funcionario(s): ");
            System.out.println("2 - Listar funcionario(s): ");
            System.out.println("3 - Buscar funcionario pelo codigo:");
            System.out.println("4 - Sair");
            opcao = scan.nextInt();
            scan.nextLine();

            if (opcao == 1) {
                System.out.print("Nome: ");
                String nome = scan.nextLine();

                System.out.print("Idade: ");
                int idade = scan.nextInt();
                scan.nextLine();

                System.out.print("Email: ");
                String email = scan.nextLine();

                System.out.print("Salario: ");
                double salario = scan.nextDouble();

                System.out.print("Codigo do usuario: ");
                int codigo = scan.nextInt();
                scan.nextLine();

                Funcionario novoFuncionario = new Funcionario(nome, idade, email, salario, codigo);
                listaFuncionarios.add(novoFuncionario);

                System.out.println("\n--- FUNCIONARIO(A) CADASTRADO(A)!! ---");
                System.out.println();
            } else if (opcao == 2) {
                System.out.println("\n--- LISTA DE FUNCIONARIOS ---");
                System.out.println();
                for (int i = 0; i < listaFuncionarios.size(); i++) {
                    Funcionario f = listaFuncionarios.get(i);

                    System.out.println("Nome do(a) funcionario(a): " + f.getNome());
                    System.out.println("Idade do(a) funcionario(a): " + f.getIdade());
                    System.out.println("Email do(a) funcionario(a): " + f.getEmail());
                    System.out.println("Salario(a) do funcionario(a): R$ " + String.format("%.2f", f.getSalario()));
                    System.out.println("Codigo(a) do funcionario(a): " + f.getCodigo());
                    System.out.println();
                }
            } else if (opcao == 3) {
                System.out.print("Digite o codigo do(a) funcionario(a): ");
                int codigoBuscado = scan.nextInt();
                scan.nextLine();

                boolean encontrado = false;

                for (int i = 0; i < listaFuncionarios.size(); i++) {
                    Funcionario f = listaFuncionarios.get(i);

                    if (codigoBuscado == f.getCodigo()) {
                        System.out.println("\n--- FUNCIONARIO(A) ENCONTRADO(A)!! ---");
                        System.out.println();
                        System.out.println("Nome do funcionario: " + f.getNome());
                        System.out.println("Idade do funcionario: " + f.getIdade());
                        System.out.println("Email do funcionario: " + f.getEmail());
                        System.out.println("Salario do funcionario: R$ " + String.format("%.2f", f.getSalario()));
                        System.out.println("Codigo do funcionario: " + f.getCodigo());
                        System.out.println();
                        encontrado = true;
                        break;
                    }

                }
                if (!encontrado) {
                    System.out.println("\n--- FUNCIONARIO(A) NAO ENCONTRADO(A)!! ---");
                    System.out.println();
                }
            } else if (opcao == 4) {

            } else {
                System.out.println("\n--- OPCAO INVALIDA!! TENTE NOVAMENTE!---");
                System.out.println();

            }

        }
        System.out.println("SAINDO...");
    }

}
