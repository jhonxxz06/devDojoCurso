package ClassesUtilitarias.novoControlesArquivos;

import java.nio.file.Path;
import java.nio.file.Paths;

public class PathNewIO {
    public static void main(String[] args) {
        // esse novo pacote veio em substituição do pacote IO
        Path path1 = Paths.get("D:\\João Pedro\\Desktop\\teste\\Virado no Jiraya\\fileWritter.txt");  // Paths é uma interface
        // assim como faz na aula anterior, assim pega o path

        System.out.println(path1.getFileName());
        // ================================ //
        // PATH É O CAMINHO PARA UM ARQUIVO //
        // ================================ //
        // =================================================== //
        // PATHS É A CLASSE USADA PARA INSTANCIAR OBJETOS PATH // -> Fornece métodos estáticos e tudo, get()
        // =================================================== //

        // =================================================================================================
        // uma classe utilitária composta apenas por métodos estáticos que executam as ações reais
        // (ler, escrever, copiar, mover, deletar e verificar permissões) usando um Path como parâmetro.
        // =================================================================================================

        // Com o path é possível organizar melhor como representar o caminho
        Path path2 = Paths.get("D","\\João Pedro\\Desktop\\teste\\Virado no Jiraya", "fileWritter.txt"); // dividir pela raiz, e arquivo
        Path path3 = Paths.get("D:\\João Pedro\\Desktop\\teste\\Virado no Jiraya","fileWritter.txt"); // dividir pelo arquivo
        Path path4 = Paths.get("D:\\João Pedro\\Desktop\\teste\\Virado no Jiraya","fileWritter.txt"); // ou separar individualmente


    }
}
