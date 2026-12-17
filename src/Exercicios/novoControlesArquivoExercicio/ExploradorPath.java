package Exercicios.novoControlesArquivoExercicio;

import java.nio.file.Path;
import java.nio.file.Paths;

// Para um caminho qualquer, imprima:
//getFileName(), getParent(), getRoot()
//getNameCount() e cada parte com getName(i)
//toAbsolutePath() e isAbsolute()
//Teste com um caminho relativo e outro absoluto e compare
public class ExploradorPath {
    public static void main(String[] args) {
        Path caminhoQualquerRelativo = Paths.get("meuprojeto/backup");
        Path caminhoQualquerAbsoluto = Paths.get("D:\\João Pedro\\Desktop\\teste\\Virado no Jiraya\\meuprojeto\\backup");

        System.out.println(caminhoQualquerRelativo.getFileName());
        System.out.println(caminhoQualquerRelativo.getParent());
        System.out.println(caminhoQualquerRelativo.getRoot());
        System.out.println(caminhoQualquerRelativo.getNameCount()); // -> Deu 2
        System.out.println(caminhoQualquerRelativo.getName(0)); // ou 0 ou 1
        System.out.println(caminhoQualquerRelativo.toAbsolutePath());
        System.out.println(caminhoQualquerRelativo.isAbsolute());

        // ================================= //
        //           TRILHA ABSOLUTA
        // ================================= //
        System.out.println(caminhoQualquerAbsoluto.getFileName());
        System.out.println(caminhoQualquerAbsoluto.getParent());
        System.out.println(caminhoQualquerAbsoluto.getRoot());
        System.out.println(caminhoQualquerAbsoluto.getNameCount()); // -> Deu 6
        System.out.println(caminhoQualquerAbsoluto.getName(0)); // 0 - 5
        System.out.println(caminhoQualquerAbsoluto.toAbsolutePath()); // mantém-se igual
        System.out.println(caminhoQualquerAbsoluto.isAbsolute()); // true :P




    }
}
