package model;

public class Cliente extends Usuario {

    private String cpf;

    public Cliente (
        String nome,
        String email,
        String senha,
        String id,
        String cpf
    ) {
        super(nome, email, senha, id);
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
