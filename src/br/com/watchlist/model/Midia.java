package br.com.watchlist.model;

public class Midia {

    private Long id;
    private String nome;
    private TipoMidia tipo;
    private Integer nota;        // 0 a 10 (pode ser null)
    private Status status;
    private String comentario;

    public Midia() {
    }

    public Midia(Long id, String nome, TipoMidia tipo, Integer nota, Status status, String comentario) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.nota = nota;
        this.status = status;
        this.comentario = comentario;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public TipoMidia getTipo() {
        return tipo;
    }

    public void setTipo(TipoMidia tipo) {
        this.tipo = tipo;
    }

    public Integer getNota() {
        return nota;
    }

    public void setNota(Integer nota) {
        this.nota = nota;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Nome: " + nome +
                " | Tipo: " + tipo +
                " | Nota: " + (nota != null ? nota : "-") +
                " | Status: " + status.getDescricao() +
                " | Comentário: " + (comentario != null ? comentario : "");
    }
}
