package ClassesUtilitarias.novoControlesArquivos;

import java.nio.file.Path;
import java.nio.file.Paths;

public class NormalizacaoNIO {
    public static void main(String[] args) {
    // Normalização de Paths é, usar aqueles comandos de teclado para facilicar operações, como transitar entre pastas somente com " . "
        String diretorioProjeto = "pasta_new_IO_sem_exceção/subpasta/subsubpasta";
        String arquivoTxt = "../../fileNIO.txt";
        Path path = Paths.get(diretorioProjeto, arquivoTxt); // e nesse caso, em ambos não estão normalizados, em razão que retorna:
        // pasta_new_IO_sem_exceção\subpasta\subsubpasta\..\..\fileNIO.txt
        System.out.println(path); // nesse caso, em ambos não estão normalizados, em razão que retorna:
        // pasta_new_IO_sem_exceção\subpasta\subsubpasta\..\..\fileNIO.txt, ao invés do caminho esperado com os comandos de /..

        // Para normalizar:
        System.out.println(path.normalize()); // agora está correto, entretanto não é uma verificação que o arquivo existe
        // o java também considera a divisão por: /home/./william




    }
}
