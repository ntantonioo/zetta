package model;

public class Produto {

    private String nomeProduto;
    private String descricaoProduto;
    private String idProduto;
    private double precoProduto;
    private StatusProduto statusProduto;

    public Produto (

            String nomeProduto,
            String descricaoProduto,
            String idProduto,
            double precoProduto,
            StatusProduto statusProduto
    ) {
        this.nomeProduto = nomeProduto;
        this.descricaoProduto = descricaoProduto;
        this.idProduto = idProduto;
        this.precoProduto = precoProduto;
        this.statusProduto = statusProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public String getDescricaoProduto() {
        return descricaoProduto;
    }

    public void setDescricaoProduto(String descricaoProduto) {
        this.descricaoProduto = descricaoProduto;
    }

    public String getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(String idProduto) {
        this.idProduto = idProduto;
    }

    public Double getPrecoProduto() {
        return precoProduto;
    }

    public void setPrecoProduto(Double precoProduto) {
        this.precoProduto = precoProduto;
    }

    public StatusProduto getStatusProduto() {
        return statusProduto;
    }

    public void setStatusProduto(StatusProduto statusProduto) {
        this.statusProduto = statusProduto;
    }
}
