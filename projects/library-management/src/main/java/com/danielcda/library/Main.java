package com.danielcda.library;

import java.util.Scanner;

public class Main {
    private static final String NOME_BIBLIOTECA = "Central Library";

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        carregarDadosIniciais(biblioteca);

        try (Scanner scanner = new Scanner(System.in)) {
            boolean continuar = true;
            while (continuar) {
                mostrarMenu();
                String opcao = scanner.nextLine().trim();
                try {
                    switch (opcao) {
                        case "1" -> biblioteca.listarDisponiveis();
                        case "2" -> realizarEmprestimo(scanner, biblioteca);
                        case "3" -> realizarDevolucao(scanner, biblioteca);
                        case "0" -> continuar = false;
                        default -> System.out.println("Invalid option. Choose 0, 1, 2 or 3.");
                    }
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Operation failed: " + e.getMessage());
                }
            }
        }
        System.out.println("Application closed.");
    }

    private static void carregarDadosIniciais(Biblioteca biblioteca) {
        biblioteca.adicionarItem(new Livro("978-1", "Clean Code", "Robert C. Martin"));
        biblioteca.adicionarItem(new DVD("DVD-1", "Interstellar", "169 minutes"));
        biblioteca.adicionarItem(new Revista("REV-1", "Java Magazine", "Oracle", "42"));
        biblioteca.adicionarUsuario(new Usuario("Ana", "ana@email.com"));
        biblioteca.adicionarUsuario(new Usuario("Joao", "joao@email.com"));
    }

    private static void mostrarMenu() {
        System.out.println("\n=== " + NOME_BIBLIOTECA + " ===");
        System.out.println("1 - List available items");
        System.out.println("2 - Borrow an item");
        System.out.println("3 - Return an item");
        System.out.println("0 - Exit");
        System.out.print("Option: ");
    }

    private static void realizarEmprestimo(Scanner scanner, Biblioteca biblioteca) {
        System.out.print("User ID: ");
        int usuarioId = lerInteiro(scanner);
        System.out.print("Item code: ");
        String codigo = scanner.nextLine().trim();
        Emprestimo emprestimo = biblioteca.realizarEmprestimo(usuarioId, codigo);
        System.out.println("Loan registered successfully. Loan ID: " + emprestimo.getId());
        System.out.println("Due date: " + emprestimo.getDataPrevistaDevolucao());
    }

    private static void realizarDevolucao(Scanner scanner, Biblioteca biblioteca) {
        System.out.print("Loan ID: ");
        int emprestimoId = lerInteiro(scanner);
        biblioteca.realizarDevolucao(emprestimoId);
        System.out.println("Return registered successfully.");
    }

    private static int lerInteiro(Scanner scanner) {
        String valor = scanner.nextLine().trim();
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid whole number.");
        }
    }
}
