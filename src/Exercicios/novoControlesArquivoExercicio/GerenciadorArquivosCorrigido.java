package Exercicios.novoControlesArquivoExercicio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class GerenciadorArquivosCorrigido {
    static Scanner ler = new Scanner(System.in);

    public static void main(String[] args) {
        boolean rodando = true;

        while (rodando) {
            System.out.println("\n=== Gerenciador de arquivos ===");
            System.out.println("1 - Criar pasta");
            System.out.println("2 - Criar arquivo");
            System.out.println("3 - Copiar arquivo");
            System.out.println("4 - Mover / renomear arquivo");
            System.out.println("5 - Sair");
            System.out.print("Opção: ");
            String op = ler.nextLine();

            try {
                switch (op) {
                    case "1": criarPasta(); break;
                    case "2": criarArquivo(); break;
                    case "3": copiarArquivo(); break;
                    case "4": moverOuRenomear(); break;
                    case "5":
                        System.out.println("Saindo...");
                        rodando = false;
                        break;
                    default:
                        System.out.println("Opção inválida, tente de novo.");
                }
            } catch (IOException e) {
                System.out.println("Deu erro: " + e.getMessage());
            }
        }
    }

    static void criarPasta() throws IOException {
        System.out.print("Nome da pasta: ");
        Path pasta = Paths.get(ler.nextLine());

        if (Files.exists(pasta)) {
            System.out.println("Essa pasta já existe.");
        } else {
            Files.createDirectories(pasta);
            System.out.println("Pasta criada: " + pasta);
        }
    }

    static void criarArquivo() throws IOException {
        System.out.print("Em qual pasta? ");
        Path pasta = Paths.get(ler.nextLine());
        System.out.print("Nome do arquivo: ");
        Path arquivo = pasta.resolve(ler.nextLine());

        if (Files.notExists(pasta)) {
            System.out.println("Essa pasta não existe.");
        } else if (Files.exists(arquivo)) {
            System.out.println("Esse arquivo já existe.");
        } else {
            Files.createFile(arquivo);
            System.out.println("Arquivo criado: " + arquivo);
        }
    }

    static void copiarArquivo() throws IOException {
        System.out.print("Arquivo a copiar (com caminho): ");
        Path origem = Paths.get(ler.nextLine());

        if (Files.notExists(origem)) {
            System.out.println("Esse arquivo não existe.");
            return;
        }

        System.out.print("Caminho da cópia: ");
        Path destino = Paths.get(ler.nextLine());

        Files.copy(origem, destino, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Cópia criada: " + destino);
    }

    static void moverOuRenomear() throws IOException {
        System.out.println("1 - Mover");
        System.out.println("2 - Renomear");
        String escolha = ler.nextLine();

        System.out.print("Arquivo (com caminho): ");
        Path origem = Paths.get(ler.nextLine());

        if (Files.notExists(origem)) {
            System.out.println("Esse arquivo não existe.");
            return;
        }

        Path destino;
        if (escolha.equals("1")) {
            System.out.print("Novo caminho (com o nome do arquivo): ");
            destino = Paths.get(ler.nextLine());
        } else if (escolha.equals("2")) {
            System.out.print("Novo nome: ");
            destino = origem.resolveSibling(ler.nextLine());
        } else {
            System.out.println("Opção inválida.");
            return;
        }

        Files.move(origem, destino, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Feito: " + destino);
    }
}
