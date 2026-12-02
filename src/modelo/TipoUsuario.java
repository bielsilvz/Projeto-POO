package modelo;

public enum TipoUsuario {
    ALUNO(3),
    PROFESSOR(10);

    private int limite;

    TipoUsuario(int limite) {
        this.limite = limite;
    }

    public int getLimite() {
        return limite;
    }
}
