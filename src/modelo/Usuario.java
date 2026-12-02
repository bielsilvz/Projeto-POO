package modelo;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nome;
    private String matricula;
    private TipoUsuario tipo;
    private List<Emprestimo> emprestimos;

    public Usuario(String nome, String matricula, TipoUsuario tipo) {
        this.nome = nome;
        this.matricula = matricula;
        this.tipo = tipo;
        this.emprestimos = new ArrayList<Emprestimo>();
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public int getLimite() {
        return tipo.getLimite();
    }

    public boolean podeEmprestar() {
        return emprestimos.size() < getLimite();
    }

    public void adicionarEmprestimo(Emprestimo emprestimo) {
        emprestimos.add(emprestimo);
    }

    public void removerEmprestimo(Emprestimo emprestimo) {
        emprestimos.remove(emprestimo);
    }

    @Override
    public String toString() {
        return nome + " | Matrícula: " + matricula + " | Perfil: " + tipo
                + " | Empréstimos: " + emprestimos.size() + "/" + getLimite();
    }
}
