package Exercicios.novoControlesArquivoExercicio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

//Pegue o app.properties e copie para meuProjeto/backup/app.properties.bak. Se a pasta backup não existir,
// o programa cria. Rode duas vezes e use REPLACE_EXISTING para não dar exceção.
public class BackupArquivo {
    public static void main(String[] args) throws IOException {
        Path projetoBkp = Paths.get("meuProjeto/backup");
        Files.createDirectories(projetoBkp);

        Path appProperties = Paths.get("meuprojeto/config/app.propeties");
        Path backup = Paths.get(projetoBkp.toString(), "app.properties.bak");
        // Path backup = projetoBkp.resolve("app.properties.bak"); -> Alternativa com Resolve

        Files.copy(appProperties, backup, StandardCopyOption.REPLACE_EXISTING);
    }
}

