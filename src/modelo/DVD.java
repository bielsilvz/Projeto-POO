package modelo;

public class DVD extends ItemAcervo {
    private int duracao;

    public DVD(String codigo, String titulo, int duracao) {
        super(codigo, titulo);
        this.duracao = duracao;
    }

    @Override
    public int prazoDias() {
        return 3;
    }

    @Override
    public String toString() {
        return "[DVD] " + super.toString() + " | Duração: " + duracao + " minutos";
    }
}
