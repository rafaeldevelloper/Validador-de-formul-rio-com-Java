import Model.Usuario;
import Validator.UsuarioValidator;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Usuario usuario = Formulario.preencher();

        UsuarioValidator validator = new UsuarioValidator();
        List<String> erros = validator.validar(usuario);

        if (erros.isEmpty()) {
            System.out.println("\nCadastro realizado com sucesso!");
        } else {
            System.out.println("\nErros encontrados:");
            erros.forEach(System.out::println);
        }
    }
}