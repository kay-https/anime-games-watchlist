package br.com.watchlist.model;

public enum Status {

    PLANEJO_VER("Planejo ver"),
    VENDO("Vendo"),
    DROPADO("Dropado"),
    FINALIZADO("Finalizado");

    private final String descricao;

    Status(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
