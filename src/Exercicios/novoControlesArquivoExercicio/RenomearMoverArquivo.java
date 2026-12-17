package Exercicios.novoControlesArquivoExercicio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class RenomearMoverArquivo {
    // Renomeie app.properties para app-dev.properties com Files.move.
    // Depois mova o arquivo .bak para meuProjeto/docs. Imprima o caminho final de cada um.
    public static void main(String[] args) throws IOException {

        // Renomear
        Path appProperties = Paths.get("meuprojeto/config/app.propeties");
        Path renomear = Paths.get(appProperties.getParent().toString(), "app-dev.properties");
        //  Path renomeado = appProperties.resolveSibling("app-dev.properties"); -> mesmo efeito do de cima, porém resumido
        if (Files.exists(appProperties)) {
            Files.move(appProperties, renomear, StandardCopyOption.REPLACE_EXISTING);
        }
        System.out.println(renomear);

        // Mover
        Path origem = Paths.get("meuprojeto/backup/app.properties.bak");
        Path destino = Paths.get("meuprojeto/docs/app.properties.bak");
        if (Files.exists(origem)) {
            Files.move(origem, destino, StandardCopyOption.REPLACE_EXISTING);
        }
        System.out.println(destino);
    }
}
