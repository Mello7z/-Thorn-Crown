package br.com.thorncrown.model;

import java.math.BigDecimal;

public class Produto {
    private int idProduto;
    private Integer idDrop;
    private String titulo;
    private String slugUrl;
    private String categoria;
    private BigDecimal precoBase;
    private boolean ativo;

    public int getIdProduto() { return idProduto; }
    public void setIdProduto(int idProduto) { this.idProduto = idProduto; }
    public Integer getIdDrop() { return idDrop; }
    public void setIdDrop(Integer idDrop) { this.idDrop = idDrop; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getSlugUrl() { return slugUrl; }
    public void setSlugUrl(String slugUrl) { this.slugUrl = slugUrl; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public BigDecimal getPrecoBase() { return precoBase; }
    public void setPrecoBase(BigDecimal precoBase) { this.precoBase = precoBase; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}
