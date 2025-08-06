package Validator;

import Model.Usuario;
import java.util.ArrayList;
import java.util.List;

public class UsuarioValidator {
    public List<String> validar(Usuario usuario) {
        List<String> erros = new ArrayList<>();

        if (usuario.getNome() == null || usuario.getNome().trim().isEmpty()) {
            erros.add("Nome é obrigatório.");
        }

        if (!usuario.getEmail().matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            erros.add("E-mail inválido.");
        }

        if (!usuario.getCpf().matches("\\d{11}")) {
            erros.add("CPF deve conter 11 dígitos numéricos.");
        }

        if (usuario.getIdade() < 18) {
            erros.add("Usuário deve ter pelo menos 18 anos.");
        }

        if (usuario.getSenha().length() < 6) {
            erros.add("Senha deve ter no mínimo 6 caracteres.");
        }

        return erros;
    }
}