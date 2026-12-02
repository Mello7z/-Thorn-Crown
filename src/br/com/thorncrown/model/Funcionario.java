package br.com.thorncrown.model;

public class Funcionario extends Pessoa {
    private String login;
    private String cargo;
    private String nivelAcesso;
    private boolean ativo;

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public String getNivelAcesso() { return nivelAcesso; }
    public void setNivelAcesso(String nivelAcesso) { this.nivelAcesso = nivelAcesso; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}
