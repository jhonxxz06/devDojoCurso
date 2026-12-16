package ClassesUtilitarias.controlesArquivo;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class IOFileBufferedWriter {
    public static void main(String[] args) {
        // o Buffered é melhor para questão de performance, já que os
        // anteriores não estão pensados em arquivos mt grandes

        // Copiei do FileEscrever por conta que é bem similar

        File file = new File("fileWritter.txt");

        try(FileWriter fileEscrevedor = new FileWriter(file, true);
            // encapsulando um FileWriter dentro de um BufferWriter para assim ser otimizado
            // os dados serão guardados dentro de um buffer antes de ir para o terminal direto ( escrever primeiro na memória
            // depois no disco)
            BufferedWriter bufferEscrever = new BufferedWriter(fileEscrevedor)) { // é possível colocar o FileWriter aí nos () por conta que File Writter é bagui aí
            bufferEscrever.write("Salve Regina é top Músicas sacras Salve Regina Mater...");
            // no bufferWritter não se usa /n, usa-se somente o newLine(), já que como ele pega do S.O, alguns S.Os podem não usar o /n, e esse método ajuda nisso
            bufferEscrever.newLine(); // vai pular linha baseado no sistema operacional
            bufferEscrever.flush(); // coloca o bufferEscrever agora
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
