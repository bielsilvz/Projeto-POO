package modelo;

import java.util.ArrayList;
import java.util.List;

import excecoes.ItemIndisponivelException;
import excecoes.LimiteDeEmprestimosException;
import excecoes.NaoEncontradoException;

public class Biblioteca {
    private List<ItemAcervo> itens;
    private List<Usuario> usuarios;
    private List<Emprestimo> emprestimos;

    public Biblioteca() {
        itens = new ArrayList<ItemAcervo>();
        usuarios = new ArrayList<Usuario>();
        emprestimos = new ArrayList<Emprestimo>();
    }

    public void cadastrarItem(ItemAcervo item) {
        if (buscarItem(item.getCodigo()) != null) {
            throw new IllegalArgumentException("Código já cadastrado.");
        }
        itens.add(item);
    }

    public void cadastrarUsuario(Usuario usuario) {
        if (buscarUsuario(usuario.getMatricula()) != null) {
            throw new IllegalArgumentException("Matrícula já cadastrada.");
        }
        usuarios.add(usuario);
    }

    private ItemAcervo buscarItem(String codigo) {
        for (ItemAcervo item : itens) {
            if (item.getCodigo().equalsIgnoreCase(codigo)) {
                return item;
            }
        }
        return null;
    }

    private Usuario buscarUsuario(String matricula) {
        for (Usuario usuario : usuarios) {
            if (usuario.getMatricula().equalsIgnoreCase(matricula)) {
                return usuario;
            }
        }
        return null;
    }

    public void emprestar(String codigo, String matricula)
            throws NaoEncontradoException, ItemIndisponivelException,
            LimiteDeEmprestimosException {

        ItemAcervo item = buscarItem(codigo);
        Usuario usuario = buscarUsuario(matricula);

        if (item == null || usuario == null) {
            throw new NaoEncontradoException("Item ou usuário não encontrado.");
        }

        if (!item.isDisponivel()) {
            throw new ItemIndisponivelException("Este item já está emprestado.");
        }

        if (!usuario.podeEmprestar()) {
            throw new LimiteDeEmprestimosException("Usuário atingiu o limite.");
        }

        item.emprestar();
        Emprestimo emprestimo = new Emprestimo(usuario, item);
        emprestimos.add(emprestimo);
        usuario.adicionarEmprestimo(emprestimo);

        System.out.println("Empréstimo realizado: " + emprestimo);
    }

    public void devolver(String codigo) throws NaoEncontradoException {
        ItemAcervo item = buscarItem(codigo);

        if (item == null) {
            throw new NaoEncontradoException("Item não encontrado.");
        }

        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getItem() == item) {
                item.devolver();
                emprestimo.getUsuario().removerEmprestimo(emprestimo);
                emprestimos.remove(emprestimo);
                System.out.println("Devolução realizada.");
                return;
            }
        }

        throw new NaoEncontradoException("Não existe empréstimo ativo para este item.");
    }

    // Retorna cópias das listas para a interface consultar sem alterar as coleções internas.
    public List<ItemAcervo> getItens() {
        return new ArrayList<ItemAcervo>(itens);
    }

    public List<Usuario> getUsuarios() {
        return new ArrayList<Usuario>(usuarios);
    }

    public List<Emprestimo> getEmprestimos() {
        return new ArrayList<Emprestimo>(emprestimos);
    }

    public void listarAcervo() {
        if (itens.isEmpty()) {
            System.out.println("Acervo vazio.");
        }
        for (ItemAcervo item : itens) {
            System.out.println(item + " | Prazo: " + item.prazoDias() + " dias");
        }
    }

    public void listarEmprestimos() {
        if (emprestimos.isEmpty()) {
            System.out.println("Não há empréstimos ativos.");
        }
        for (Emprestimo emprestimo : emprestimos) {
            System.out.println(emprestimo);
        }
    }

    public void listarUsuarios() {
        for (Usuario usuario : usuarios) {
            System.out.println(usuario);
        }
    }
}
