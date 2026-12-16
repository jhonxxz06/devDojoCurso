package ClassesUtilitarias.controlesArquivo;

import java.io.File;
import java.io.IOException;

public class IoFileParaDiretorios {
    public static void main(String[] args) throws IOException {
        // Criar diretórios é igual criar files, portanto, mesmo fundamento da Classe IoFile
        File fileDiretorio = new File("pasta");
        // mas para retornar arquivo, depende de como vai chamar

        boolean diretorioCriado = fileDiretorio.mkdir(); // mesmo comando do terminal, de criar diretório
        System.out.println("Diretório foi criado? (True / False) " + diretorioCriado);

        // =================================  //
        // CRIAR ARQUIVO DENTRO DO DIRETÓRIO  //
        // ================================= //
        File fileNoDiretorio = new File(
        "D:\\João Pedro\\Desktop\\teste\\Virado no Jiraya\\pasta\\fileDiretorio.txt"); // alternativa 1 para criar dentro do diretório
        fileNoDiretorio.createNewFile();

        // Alternativa 2, por conta que o fileDiretorio já possui o caminho correto
        File fileNoDiretorioAlt2 = new File(fileDiretorio, "arquivoAlternativa2.txt");

        // =================================  //
        //       RENOMEAR UM ARQUIVO          //
        // ================================= //
        File arquivoRenomeado = new File("esse_arquivo_foi_renomeado.txt");
        fileNoDiretorio.renameTo(arquivoRenomeado);

        // o problema é que quando renomeia assim, o arquivo renomeado sai da pasta, por nao ter o diretorio

        File arquivoRenomeadoDiretorio = new File(fileDiretorio, "esse_arquivo_foi_renomeado.txt"); // agora sim é renomeado no diretório

        fileNoDiretorioAlt2.renameTo(arquivoRenomeadoDiretorio);

        // =================================  //
        //       RENOMEAR UM DIRETÓRIO        //
        // ================================= //

        File diretorioRenomeado = new File("PastaRenomeada");
        fileDiretorio.renameTo(diretorioRenomeado);
        // os arquivos da pasta
    }
}
