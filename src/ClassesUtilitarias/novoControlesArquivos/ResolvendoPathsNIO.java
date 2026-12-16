package ClassesUtilitarias.novoControlesArquivos;

import java.nio.file.Path;
import java.nio.file.Paths;

public class ResolvendoPathsNIO {
    // Resolver no sentido de "resolve"
    // No caso vai unir dois Paths separados
    public static void main(String[] args) {
       Path diretorioRelativo =  Paths.get("pasta_new_IO_sem_exceção/subpasta"); // caminho relativo
        Path arquivo = Paths.get("subsubpasta/fileNIO.txt"); // caminho relativo
        // caminhos relativos e absolutos ---> Olhar

        // o arquivo dará erro, pois não tem o caminho na raiz do projeto, precisa portanto passar por um resolve

        Path resolverResolve = diretorioRelativo.resolve(arquivo);
        System.out.println(resolverResolve);

        // entretanto não é somente isso, vamos no caso de misturar arquivos relativos e absolutos

        Path caminhoAbsoluto = Paths.get("/pasta_new_IO_sem_exceção/subpasta");

        Path caminhoRelativo = Paths.get("subsubpasta"); // tem que procurar dev na raiz, por não ter a barra ( / )

        Path file = Paths.get("file212ee.txt"); // arquivo que não existe, somente p/ o exemplo
        System.out.println("1 " +caminhoAbsoluto.resolve(caminhoRelativo));
        System.out.println("2 " +caminhoAbsoluto.resolve(file));
        System.out.println("3 " +caminhoRelativo.resolve(caminhoAbsoluto)); // quanto tenta resolver com um arquivo que já é absoluto, ele já retorna absoluto
        System.out.println("4 " +caminhoRelativo.resolve(file));
        System.out.println("5 " +file.resolve(caminhoAbsoluto));  // mesma coisa, caminho já é absoluto
        System.out.println("6 " +file.resolve(caminhoRelativo)); // resolveu, pois ambos são relativos

        // não pode fazer um resolve de relativo.resolve(absoluto)


    }

}
