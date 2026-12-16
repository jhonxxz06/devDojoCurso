package ClassesUtilitarias.controlesArquivo;

import java.io.File;
import java.io.IOException;
import java.time.Instant;
import java.util.Date;
import java.util.Locale;

public class IoFile {
    public static void main() {
        // Assunto da entrada e saída de dados
        File file = new File("file.txt"); // o pathname é a pasta em que pertence, se quiser onde o programa está sendo executado:
        // vc só passa o nome, ex: file.txt | mas também pode salvar pelo caminho

        try {
            // boolean foiDeletado = file.delete(); // deleta o arquivo / file, retorna um true tbm
            // ==== Mas é boa prática verificar se o arquivo existe antes de deletar:

            boolean foiCriado = file.createNewFile(); // cria um file novo, no caso, o "file.txt"
            System.out.println("Arquivo foi criado? " + foiCriado); // retorna true = o true é somente na primeira vez que é executado, não é criado um novo / sobrescrito a cada execução
            boolean fileExiste = file.exists(); // verifica se existe, também retorna true

            if (fileExiste){
              // file.delete(); -- exemplo, verifica se existe e se true, deleta
              System.out.println("Arquivos foram deletados " + file.delete());

            }

            // retorna um boolean
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // temos também como conseguir o path
        System.out.println("Esse é o path / caminho: "+ file.getPath());

        // temos também como conseguir o path absoluto

        System.out.println("Esse é o path / caminho absoluto (C:/User/aaa/docs/intelijji: "+ file.getAbsolutePath());

        // saber se é diretório, file ou hidden ( oculto)
        System.out.println("Esse é um diretório? " + file.isDirectory());
        System.out.println("Esse é um file? " + file.isFile()); // dar false por conta que é deletado acima
        System.out.println("Esse file é oculto? " + file.isHidden());
        System.out.println("Foi modificado pela última vez quando? " + new Date(file.lastModified())); // retorna um long de Ms a partir de 1970, por isso os métodos Date e Instant
        System.out.println("Foi modificado pela última vez quando? " + Instant.ofEpochMilli(file.lastModified())); // O meu dá erro e retorna 0 por conta que o file é deletado antes
    }
}
