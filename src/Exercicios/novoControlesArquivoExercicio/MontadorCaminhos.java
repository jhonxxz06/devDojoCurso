package Exercicios.novoControlesArquivoExercicio;

import ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios.FormatacaoSimplesDatas;

import java.nio.file.Path;
import java.nio.file.Paths;

public class MontadorCaminhos {
    //Crie um método Path montarCaminho(String pastaBase, String... partes) que use resolve para juntar tudo. Teste com
    // partes que contenham .. e use normalize() para limpar o resultado.
    // Exemplo: meuProjeto/src/../docs/readme.txt deve virar meuProjeto/docs/readme.txt.
    public static void main(String[] args) {
        montarCaminho("meuProjeto", "aaa", "bbbbb", "..", "ccc","..", "readme.txt");
        // "../" não precisa da / ( barra )
    }
    // String... é uma Array de String que pode receber N partes
    public static Path montarCaminho(String pastaBase, String... partes){
        Path caminho = Paths.get(pastaBase);

        for (String parte : partes) {
            caminho = caminho.resolve(parte);
        }

        return caminho.normalize();

    }

}
