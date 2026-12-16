package ClassesUtilitarias.controlesArquivo;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class IoFileEscrever {
    public static void main(String[] args) {
        // no pacote IO costuma-se ficar encadeando classes
        File file = new File("fileWritter.txt");

        try(FileWriter fileEscrevedor = new FileWriter(file)) { // é possível colocar o FileWriter aí nos () por conta que File Writter é bagui aí
            fileEscrevedor.write("Salve Regina é top Músicas sacras\nSalve Regina Mater...");
            fileEscrevedor.flush(); // cuspa tudo que tem, dentro do Buffer. Uma garantia que salvou tudo e após executar o próprio Java
            // chama um .close();

            fileEscrevedor.close(); // é boa prática / necessário fechar por trabalhar diretamente com o Sistema Operacional
            // Write não tem um método para pular linha, por ser de baixo nível, então é somente o /n

            // ===== O file Writter, ele se sobreescreve portanto, diferente do file create puro, não precisa deletar,

            // para adicionar como que um .append() e não precisar deletar e recriar o arquivo = try(FileWriter fileEscrevedor = new FileWriter(file, true))  // adiciona um true ao lado,
            // que significa = append = true;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
