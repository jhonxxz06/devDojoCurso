package ClassesUtilitarias.novoControlesArquivos;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class PathNewIO2 {
    public static void main(String[] args) throws IOException {

        // irei trabalhar com uma folder ( pasta agora)
        // ================================================== //
        // Lembrar de Comentar quando quiser testar os demais //
        // ================================================== //

      // Path pastaPath = Paths.get("pasta_new_IO"); // equivalente a new File(pasta);
      // Path diretorioCriar = Files.createDirectory(pastaPath); // salva em um path, não em um boolean
        // se tentar criar novamente, lança uma exceção
        // somente não lança se fizer:
        Path pastaPath2 = Paths.get("pasta_new_IO_sem_exceção");// equivalente a new File(pasta);
        if (Files.notExists(pastaPath2)) {
            Path diretorioCriar2 = Files.createDirectory(pastaPath2); // não dá exceção agora
        }
        // Criar Subpastas

        Path subPastasCriar = Paths.get("pasta_new_IO_sem_exceção/subpasta/subsubpasta");
        Path subPastasDiretorio = Files.createDirectories(subPastasCriar); //  criar a pasta Pai e filho, ATENÇÃO A SINTAXE

        // Nesse caso, não temos exceções caso o Diretório já exista

        // ==============================
        //     CRIAR UM FILE / ARQUIVO AGORA
        // ==============================

        Path arquivoCaminho = Paths.get(subPastasCriar.toString(), "fileNIO.txt");
        Path arquivoCriado = Files.createFile(arquivoCaminho); // também retornará em formato Path
        // se tentar rodar dnv, irá dar erro de "já existe", resolve-se da mesma forma que o outro:

                // if (Files.notExists(arquivoCaminho)) {
             //     Path arquivoCriado = Files.createFile(arquivoCaminho);
                 // }
        // Assim não retorna exceções

        // ==============================
        //     RENOMEAR UM ARQUIVO
        // ==============================

        Path origem = arquivoCaminho;
        Path destino = Paths.get(arquivoCaminho.getParent().toString(), "arquivo_renomeado.txt");
        Files.copy(origem, destino);
       // Files.copy(origem, destino, StandardCopyOption.REPLACE_EXISTING); --> Aqui é reescrito copiando o que já existe do outro ( origem)

    }
}
