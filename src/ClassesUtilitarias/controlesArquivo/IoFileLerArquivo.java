package ClassesUtilitarias.controlesArquivo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class IoFileLerArquivo {
    public static void main(String[] args) {
        File file = new File("fileWritter.txt");

        try {
            FileReader fileLeitor = new FileReader(file); // precisa de um file antes de tudo
          //  System.out.println(fileLeitor.read()); // o file só vai ler o primeiro caractere
            int i;
            while((i = fileLeitor.read()) != -1){
                System.out.print((char)i); // a forma de retornar a leitura do conteúdo
                // tem que passar para char, senão só retorna número
                // System.out.println(i); -- Tirar comentário se quiser ver isso
            }



        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
