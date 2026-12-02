package br.com.thorncrown.model;

public class AlertaEstoque {
    private int idAlerta;
    private int idProduto;
    private String tituloProduto;
    private String emailInteressado;
    private String tamanhoDesejado;
    private String statusAlerta;

    public int getIdAlerta() { return idAlerta; }
    public void setIdAlerta(int idAlerta) { this.idAlerta = idAlerta; }
    public int getIdProduto() { return idProduto; }
    public void setIdProduto(int idProduto) { this.idProduto = idProduto; }
    public String getTituloProduto() { return tituloProduto; }
    public void setTituloProduto(String tituloProduto) { this.tituloProduto = tituloProduto; }
    public String getEmailInteressado() { return emailInteressado; }
    public void setEmailInteressado(String emailInteressado) { this.emailInteressado = emailInteressado; }
    public String getTamanhoDesejado() { return tamanhoDesejado; }
    public void setTamanhoDesejado(String tamanhoDesejado) { this.tamanhoDesejado = tamanhoDesejado; }
    public String getStatusAlerta() { return statusAlerta; }
    public void setStatusAlerta(String statusAlerta) { this.statusAlerta = statusAlerta; }
}
