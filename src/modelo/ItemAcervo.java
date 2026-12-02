package modelo;

public abstract class ItemAcervo {
    private String codigo;
    private String titulo;
    private boolean disponivel;

    public ItemAcervo(String codigo, String titulo) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.disponivel = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public abstract int prazoDias();

    public void emprestar() {
        disponivel = false;
    }

    public void devolver() {
        disponivel = true;
    }

    @Override
    public String toString() {
        String situacao = disponivel ? "Disponível" : "Emprestado";
        return codigo + " - " + titulo + " - " + situacao;
    }
}
