package Model;

public class Usuario {
    private String nome;
    private String email;
    private String cpf;
    private int idade;
    private String senha;

    public Usuario(String nome, String email, String cpf, int idade, String senha) {
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.idade = idade;
        this.senha = senha;
    }

    // Getters
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getCpf() { return cpf; }
    public int getIdade() { return idade; }
    public String getSenha() { return senha; }
}