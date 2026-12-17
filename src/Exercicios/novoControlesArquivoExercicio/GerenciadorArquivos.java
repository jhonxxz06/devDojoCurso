package Exercicios.novoControlesArquivoExercicio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;
import java.util.Timer;
import java.util.concurrent.Delayed;

// Faça um programa de console com um menu:
// Criar pasta
// Criar arquivo
// Copiar arquivo
// Mover/renomear arquivo
// Sair
public class GerenciadorArquivos {
    public static void main(String[] args) throws IOException {

        Scanner ler = new Scanner(System.in);

        while(true){
            System.out.println("Sistema de gerenciamento de arquivos");

            System.out.println("Selecione as opções a seguir \n 1 - Criar pasta \n 2 - Criar arquivo \n 3 - Copiar Arquivo \n 4 - Mover / renomear arquivo \n 5 - Sair");
            int op = ler.nextInt();

            switch(op){
                case 1:
                    System.out.println("Qual o nome da pasta? ");
                    String pastaNome = ler.nextLine();
                    ler.nextLine();
                    Path pasta = Paths.get(pastaNome);
                    if(Files.notExists(pasta)) {
                        Files.createDirectory(pasta);
                    }
                    continue;
                case 2:
                    System.out.println("Qual o nome do arquivo? ");
                    String arquivoNome = ler.nextLine();
                    ler.nextLine();
                    Path arquivo = Paths.get(arquivoNome);
                    System.out.println("Qual o endereço do arquivo?");
                    String caminho = ler.nextLine();
                    Path caminhoArquivo = Paths.get(caminho, arquivo.toString());
                    if(Files.notExists(caminhoArquivo)){
                        Files.createFile(caminhoArquivo);
                    }
                    continue;
                case 3:
                    System.out.println("Selecione o arquivo");
                    String arquivoParaCopiar = ler.nextLine();
                    ler.nextLine();
                    Path arquivoQueSeraCopiado = Paths.get(arquivoParaCopiar);
                    System.out.println("Qual será o nome da cópia?");
                    String copia = ler.nextLine();
                    ler.nextLine();
                    Path arquivoCopiaResultado = Paths.get(copia);

                    Files.copy(arquivoQueSeraCopiado, arquivoCopiaResultado, StandardCopyOption.REPLACE_EXISTING);
                    continue;
                case 4:
                    System.out.println("O que deseja fazer com o arquivo? \n 1 - Mover \n 2 - Renomear");
                    int op2 = ler.nextInt();
                    switch(op2){
                        case 1:
                            System.out.println("Informe o caminho do arquivo com o arquivo");
                            String caminhoAtual = ler.nextLine();
                            ler.nextLine();
                            Path origemArquivo = Paths.get(caminhoAtual);
                            System.out.println("Informe o > novo < caminho do arquivo com o arquivo");
                            String caminhoNovo = ler.nextLine();
                            ler.nextLine();
                            Path destinoArquivo = Paths.get(caminhoNovo);

                            if(Files.exists(origemArquivo)){
                                Files.move(origemArquivo, destinoArquivo);
                            }
                            continue;
                        case 2:
                            System.out.println("Informe o caminho do arquivo com o arquivo");
                            String caminhoPreRenomear = ler.nextLine();
                            ler.nextLine();
                            Path arquivoNormal = Paths.get(caminhoPreRenomear);
                            System.out.println("Informe o nome novo do arquivo");
                            String novoNomeArquivo = ler.nextLine();
                            ler.nextLine();
                            Path arquivoRenomeado = Paths.get(arquivoNormal.getParent().toString(), novoNomeArquivo);

                            System.out.println("Renomeando...");
                            if(Files.notExists(arquivoRenomeado)){
                                Files.move(arquivoNormal, arquivoRenomeado, StandardCopyOption.REPLACE_EXISTING);
                            }
                        default:
                            System.out.println("Tenta dnv");

                    }
                    continue;
                case 5:
                    System.out.println("Saindo...");
                    break;
            }
            break;
        }
    }
}
