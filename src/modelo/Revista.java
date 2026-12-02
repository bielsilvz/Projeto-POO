package modelo;

public class Revista extends ItemAcervo {
    private int edicao;

    public Revista(String codigo, String titulo, int edicao) {
        super(codigo, titulo);
        this.edicao = edicao;
    }

    @Override
    public int prazoDias() {
        return 7;
    }

    @Override
    public String toString() {
        return "[Revista] " + super.toString() + " | Edição: " + edicao;
    }
}
