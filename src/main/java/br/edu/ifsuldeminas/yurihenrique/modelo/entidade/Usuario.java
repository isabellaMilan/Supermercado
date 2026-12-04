package br.edu.ifsuldeminas.yurihenrique.modelo.entidade;

import java.sql.Timestamp;

public class Usuario {
    private int id;
    private String nomeUsuario;
    private String senhaHash;
    private String email;
    private String tokenRecuperacao;
    private Timestamp tokenExpiracao;

    public Usuario() {
    }

    public Usuario(String nomeUsuario, String senhaHash) {
        this.nomeUsuario = nomeUsuario;
        this.senhaHash = senhaHash;
    }

    public Usuario(int id, String nomeUsuario, String senhaHash, String email) {
        this.id = id;
        this.nomeUsuario = nomeUsuario;
        this.senhaHash = senhaHash;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    // Métodos compatíveis com o padrão do projeto base
    public String getUsuario() {
        return nomeUsuario;
    }

    public void setUsuario(String usuario) {
        this.nomeUsuario = usuario;
    }

    public String getSenhaHash() {
        return senhaHash;
    }

    public void setSenhaHash(String senhaHash) {
        this.senhaHash = senhaHash;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTokenRecuperacao() {
        return tokenRecuperacao;
    }

    public void setTokenRecuperacao(String tokenRecuperacao) {
        this.tokenRecuperacao = tokenRecuperacao;
    }

    public Timestamp getTokenExpiracao() {
        return tokenExpiracao;
    }

    public void setTokenExpiracao(Timestamp tokenExpiracao) {
        this.tokenExpiracao = tokenExpiracao;
    }
}
