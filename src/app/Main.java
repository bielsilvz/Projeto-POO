package app;

import java.util.Scanner;

import modelo.*;
import excecoes.*;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Cadastrar revista");
            System.out.println("3 - Cadastrar DVD");
            System.out.println("4 - Cadastrar usuário");
            System.out.println("5 - Realizar empréstimo");
            System.out.println("6 - Realizar devolução");
            System.out.println("7 - Listar acervo");
            System.out.println("8 - Listar empréstimos ativos");
            System.out.println("9 - Listar usuários");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            try {
                opcao = Integer.parseInt(entrada.nextLine());

                switch (opcao) {
                    case 1:
                        System.out.print("Código: ");
                        String codLivro = entrada.nextLine();
                        System.out.print("Título: ");
                        String titLivro = entrada.nextLine();
                        System.out.print("Autor: ");
                        String autor = entrada.nextLine();
                        System.out.print("ISBN: ");
                        String isbn = entrada.nextLine();
                        biblioteca.cadastrarItem(new Livro(codLivro, titLivro, autor, isbn));
                        System.out.println("Livro cadastrado.");
                        break;

                    case 2:
                        System.out.print("Código: ");
                        String codRevista = entrada.nextLine();
                        System.out.print("Título: ");
                        String titRevista = entrada.nextLine();
                        System.out.print("Edição: ");
                        int edicao = Integer.parseInt(entrada.nextLine());
                        biblioteca.cadastrarItem(new Revista(codRevista, titRevista, edicao));
                        System.out.println("Revista cadastrada.");
                        break;

                    case 3:
                        System.out.print("Código: ");
                        String codDVD = entrada.nextLine();
                        System.out.print("Título: ");
                        String titDVD = entrada.nextLine();
                        System.out.print("Duração em minutos: ");
                        int duracao = Integer.parseInt(entrada.nextLine());
                        biblioteca.cadastrarItem(new DVD(codDVD, titDVD, duracao));
                        System.out.println("DVD cadastrado.");
                        break;

                    case 4:
                        System.out.print("Nome: ");
                        String nome = entrada.nextLine();
                        System.out.print("Matrícula: ");
                        String matricula = entrada.nextLine();
                        System.out.println("1 - Aluno | 2 - Professor");
                        int perfil = Integer.parseInt(entrada.nextLine());

                        TipoUsuario tipo;
                        if (perfil == 1) {
                            tipo = TipoUsuario.ALUNO;
                        } else if (perfil == 2) {
                            tipo = TipoUsuario.PROFESSOR;
                        } else {
                            throw new IllegalArgumentException("Perfil inválido.");
                        }

                        biblioteca.cadastrarUsuario(new Usuario(nome, matricula, tipo));
                        System.out.println("Usuário cadastrado.");
                        break;

                    case 5:
                        System.out.print("Código do item: ");
                        String codigoEmprestimo = entrada.nextLine();
                        System.out.print("Matrícula do usuário: ");
                        String matriculaEmprestimo = entrada.nextLine();
                        biblioteca.emprestar(codigoEmprestimo, matriculaEmprestimo);
                        break;

                    case 6:
                        System.out.print("Código do item: ");
                        biblioteca.devolver(entrada.nextLine());
                        break;

                    case 7:
                        biblioteca.listarAcervo();
                        break;

                    case 8:
                        biblioteca.listarEmprestimos();
                        break;

                    case 9:
                        biblioteca.listarUsuarios();
                        break;

                    case 0:
                        System.out.println("Sistema encerrado.");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            } catch (NaoEncontradoException e) {
                System.out.println(e.getMessage());
            } catch (ItemIndisponivelException e) {
                System.out.println(e.getMessage());
            } catch (LimiteDeEmprestimosException e) {
                System.out.println(e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        entrada.close();
    }
}
