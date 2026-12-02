package modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Emprestimo {
    private Usuario usuario;
    private ItemAcervo item;
    private LocalDate dataRetirada;
    private LocalDate dataPrevista;

    public Emprestimo(Usuario usuario, ItemAcervo item) {
        this.usuario = usuario;
        this.item = item;
        this.dataRetirada = LocalDate.now();
        this.dataPrevista = dataRetirada.plusDays(item.prazoDias());
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public ItemAcervo getItem() {
        return item;
    }

    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return item.getTitulo() + " | Usuário: " + usuario.getNome()
                + " | Retirada: " + dataRetirada.format(formato)
                + " | Devolução: " + dataPrevista.format(formato);
    }
}
