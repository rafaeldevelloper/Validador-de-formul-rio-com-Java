import Model.Usuario;

import java.util.Scanner;

public class Formulario {
    public static Usuario preencher() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("CPF (somente números): ");
        String cpf = scanner.nextLine();

        System.out.print("Idade: ");
        int idade = Integer.parseInt(scanner.nextLine());

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        return new Usuario(nome, email, cpf, idade, senha);
    }
}