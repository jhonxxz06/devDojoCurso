package ClassesUtilitarias;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MetaCaracteresRange {
    static void main() {
        //retire o comentário para testar:  String regex = "[abce]"; // nessa forma, busca em todo o texto se tem determinadas palavras
        // procure por a, por b ou por c.
        // e esse é sensitivo ao lowercase

        // String regex = "[a-zA-C]"; // nesse padrão é possível pular, espaçado ( a minúsculo a z minúsculo) (A maiúsculo - Z maiúsculo)
        String regex = "0[xX][0-9a-fA-F]"; // buscar um número hexadecimal
        // Qual a regra nesse caso? começar com 0, seguido de um "x" ou "X", seguido de ou dígitos de 0 a 9 OU "a" até "f"
        // OU "A" até "F"
       // para outro caso sem ser o hexadecimal  String texto = "cafeBEBE";
        String texto2 = "12 0x 0X 0xFFABC 0x109 0x1"; // será para o padrão hexadecimal
        // não busca tudo, como por exemplo o "FFABC", a continuação resolve isso



        Pattern pattern = Pattern.compile(regex);

        Matcher matcher = pattern.matcher(texto2);

        System.out.println("texto:   " + texto2);

        System.out.println("indice:  0123456789");

        System.out.println("regex  " + regex);

        System.out.println("posições encontradas");

        while (matcher.find()) {
            System.out.println(matcher.start() + " " + matcher.group() + "\n");
        }

        // demonstração de como funciona o sout de número para hexadecimal

        //int numeroHex = 0xDFA;
        //System.out.println(numeroHex);


    }
}
