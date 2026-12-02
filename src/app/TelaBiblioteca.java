package app;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;

import modelo.Biblioteca;
import modelo.DVD;
import modelo.Emprestimo;
import modelo.ItemAcervo;
import modelo.Livro;
import modelo.Revista;
import modelo.TipoUsuario;
import modelo.Usuario;

import excecoes.ItemIndisponivelException;
import excecoes.LimiteDeEmprestimosException;
import excecoes.NaoEncontradoException;

/** Interface gráfica simples da biblioteca, feita com Swing. */
public class TelaBiblioteca extends JFrame {
    private Biblioteca biblioteca;
    private JTextArea areaListagem;

    public TelaBiblioteca() {
        biblioteca = new Biblioteca();
        setTitle("Sistema de Biblioteca");
        setSize(720, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Cadastrar item", criarPainelItem());
        abas.addTab("Cadastrar usuário", criarPainelUsuario());
        abas.addTab("Empréstimo / devolução", criarPainelEmprestimo());
        abas.addTab("Consultas", criarPainelConsulta());
        add(abas);
    }

    private JPanel criarPainelItem() {
        JPanel painel = new JPanel(new BorderLayout(8, 8));
        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 8));

        JComboBox<String> tipo = new JComboBox<String>(new String[] {"Livro", "Revista", "DVD"});
        JTextField codigo = new JTextField();
        JTextField titulo = new JTextField();
        JTextField autor = new JTextField();
        JTextField isbn = new JTextField();
        JTextField edicao = new JTextField();
        JTextField duracao = new JTextField();

        formulario.add(new JLabel("Tipo de item:")); formulario.add(tipo);
        formulario.add(new JLabel("Código:")); formulario.add(codigo);
        formulario.add(new JLabel("Título:")); formulario.add(titulo);
        formulario.add(new JLabel("Autor (livro):")); formulario.add(autor);
        formulario.add(new JLabel("ISBN (livro):")); formulario.add(isbn);
        formulario.add(new JLabel("Edição (revista):")); formulario.add(edicao);
        formulario.add(new JLabel("Duração em minutos (DVD):")); formulario.add(duracao);

        JButton salvar = new JButton("Cadastrar item");
        salvar.addActionListener(e -> {
            try {
                String c = codigo.getText().trim();
                String t = titulo.getText().trim();
                if (c.isEmpty() || t.isEmpty()) throw new IllegalArgumentException("Informe o código e o título.");

                ItemAcervo item;
                String selecionado = (String) tipo.getSelectedItem();
                if ("Livro".equals(selecionado)) {
                    if (autor.getText().trim().isEmpty() || isbn.getText().trim().isEmpty())
                        throw new IllegalArgumentException("Informe o autor e o ISBN do livro.");
                    item = new Livro(c, t, autor.getText().trim(), isbn.getText().trim());
                } else if ("Revista".equals(selecionado)) {
                    item = new Revista(c, t, Integer.parseInt(edicao.getText().trim()));
                } else {
                    item = new DVD(c, t, Integer.parseInt(duracao.getText().trim()));
                }
                biblioteca.cadastrarItem(item);
                JOptionPane.showMessageDialog(this, "Item cadastrado com sucesso!");
                codigo.setText(""); titulo.setText(""); autor.setText(""); isbn.setText("");
                edicao.setText(""); duracao.setText("");
                atualizarListagem();
            } catch (NumberFormatException ex) {
                mensagemErro("Edição e duração devem ser números inteiros.");
            } catch (Exception ex) {
                mensagemErro(ex.getMessage());
            }
        });
        painel.add(formulario, BorderLayout.CENTER);
        painel.add(salvar, BorderLayout.SOUTH);
        return painel;
    }

    private JPanel criarPainelUsuario() {
        JPanel painel = new JPanel(new BorderLayout(8, 8));
        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 8));
        JTextField nome = new JTextField();
        JTextField matricula = new JTextField();
        JComboBox<TipoUsuario> perfil = new JComboBox<TipoUsuario>(TipoUsuario.values());
        formulario.add(new JLabel("Nome:")); formulario.add(nome);
        formulario.add(new JLabel("Matrícula:")); formulario.add(matricula);
        formulario.add(new JLabel("Perfil:")); formulario.add(perfil);
        JButton salvar = new JButton("Cadastrar usuário");
        salvar.addActionListener(e -> {
            try {
                if (nome.getText().trim().isEmpty() || matricula.getText().trim().isEmpty())
                    throw new IllegalArgumentException("Informe o nome e a matrícula.");
                biblioteca.cadastrarUsuario(new Usuario(nome.getText().trim(), matricula.getText().trim(),
                        (TipoUsuario) perfil.getSelectedItem()));
                JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!");
                nome.setText(""); matricula.setText("");
                atualizarListagem();
            } catch (Exception ex) { mensagemErro(ex.getMessage()); }
        });
        painel.add(formulario, BorderLayout.CENTER);
        painel.add(salvar, BorderLayout.SOUTH);
        return painel;
    }

    private JPanel criarPainelEmprestimo() {
        JPanel painel = new JPanel(new BorderLayout(8, 8));
        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 8));
        JTextField codigo = new JTextField();
        JTextField matricula = new JTextField();
        formulario.add(new JLabel("Código do item:")); formulario.add(codigo);
        formulario.add(new JLabel("Matrícula do usuário:")); formulario.add(matricula);

        JButton emprestar = new JButton("Emprestar");
        emprestar.addActionListener(e -> {
            try {
                biblioteca.emprestar(codigo.getText().trim(), matricula.getText().trim());
                JOptionPane.showMessageDialog(this, "Empréstimo realizado com sucesso!");
                atualizarListagem();
            } catch (NaoEncontradoException | ItemIndisponivelException | LimiteDeEmprestimosException ex) {
                mensagemErro(ex.getMessage());
            }
        });
        JButton devolver = new JButton("Devolver pelo código");
        devolver.addActionListener(e -> {
            try {
                biblioteca.devolver(codigo.getText().trim());
                JOptionPane.showMessageDialog(this, "Devolução realizada com sucesso!");
                atualizarListagem();
            } catch (NaoEncontradoException ex) { mensagemErro(ex.getMessage()); }
        });
        JPanel botoes = new JPanel();
        botoes.add(emprestar); botoes.add(devolver);
        painel.add(formulario, BorderLayout.NORTH);
        painel.add(botoes, BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarPainelConsulta() {
        JPanel painel = new JPanel(new BorderLayout(8, 8));
        areaListagem = new JTextArea();
        areaListagem.setEditable(false);
        JButton atualizar = new JButton("Atualizar consultas");
        atualizar.addActionListener(e -> atualizarListagem());
        painel.add(new JScrollPane(areaListagem), BorderLayout.CENTER);
        painel.add(atualizar, BorderLayout.SOUTH);
        atualizarListagem();
        return painel;
    }

    private void atualizarListagem() {
        if (areaListagem == null) return;
        StringBuilder texto = new StringBuilder();
        texto.append("=== ACERVO ===\n");
        List<ItemAcervo> itens = biblioteca.getItens();
        if (itens.isEmpty()) texto.append("Nenhum item cadastrado.\n");
        for (ItemAcervo item : itens) texto.append(item).append(" | Prazo: ")
                .append(item.prazoDias()).append(" dias\n");

        texto.append("\n=== USUÁRIOS ===\n");
        List<Usuario> usuarios = biblioteca.getUsuarios();
        if (usuarios.isEmpty()) texto.append("Nenhum usuário cadastrado.\n");
        for (Usuario usuario : usuarios) texto.append(usuario).append("\n");

        texto.append("\n=== EMPRÉSTIMOS ATIVOS ===\n");
        List<Emprestimo> emprestimos = biblioteca.getEmprestimos();
        if (emprestimos.isEmpty()) texto.append("Nenhum empréstimo ativo.\n");
        for (Emprestimo emprestimo : emprestimos) texto.append(emprestimo).append("\n");
        areaListagem.setText(texto.toString());
    }

    private void mensagemErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Atenção", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaBiblioteca().setVisible(true));
    }
}
