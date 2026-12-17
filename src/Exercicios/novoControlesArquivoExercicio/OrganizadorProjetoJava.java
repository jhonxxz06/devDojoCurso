package Exercicios.novoControlesArquivoExercicio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

// Crie, com createDirectories, esta estrutura: meuProjeto/src, meuProjeto/docs e meuProjeto/config. Dentro de config,
// crie app.properties. Só crie o que ainda não existe, para o programa rodar várias vezes sem erro.
public class OrganizadorProjetoJava {
    public static void main(String[] args) throws IOException {

        Path[] projetos = new Path[3];
        projetos[0] = Paths.get("meuprojeto/src");
        projetos[1] = Paths.get("meuprojeto/docs");
        projetos[2] = Paths.get("meuprojeto/config");

        for(int i = 0; i <= projetos.length - 1; i++){
                Files.createDirectories(projetos[i]); // nao tem que ter if
            // createDirectories não dá exceção se não existir

        }
        // criar o app.properties
        Path caminho = Paths.get(projetos[2].toString(), "app.propeties");

        if(Files.notExists(caminho)) {
            Files.createFile(caminho);
        }
        System.out.println("Vamo que vamo capelinha");
    }
}
