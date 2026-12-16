package ClassesUtilitarias.controlesArquivo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class IoFileBufferedReader {
    public static void main(String[] args) {
        File file = new File("fileWritter.txt");

        try { FileReader fileLeitor = new FileReader(file);
            BufferedReader bufferLeitura = new BufferedReader(fileLeitor); // igual o bufferedWriter
            String linha;

            while((linha = bufferLeitura.readLine()) != null){  // Já tem uma melhor performance ( readLine() que ler
            // um char por vez, como no caso do IoFileEscrever.java
            // o readLine() - retorna Null ao invés do -1 de read() - Por isso o Null
                System.out.println(linha); // retorna a linha inteira portanto
            }

        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
