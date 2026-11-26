package ClassesUtilitarias;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExpressoesRegulares {
    public static void main(String[] args) {
        // é difícil
        // provavelmente vou voltarparaCá
        // é chamado de Regex

        // Expressão Regular = linguagem desenvolvida que Utiliza método - caracteres
        // Utiliza símbolos que encontram padrões no texto
        // E.R que encontre todas as Frases que começa com número por exemplo
        // E.R pode servir para validações, como conferir se um Email é válido

        // Começando por uma expressão regular simples
        String expressaoRegular = "ab"; //vai procurar todos os "ab" que vc tem no texto
        String texto = "abaaba";
        String texto2 = "abababa";

        //Precisamos de duas classes : Pattern e Matcher
        // Pattern = o Padrão
        // Matcher = Encontra o padrão

        Pattern padrao = Pattern.compile(expressaoRegular); // passa uma String, tem que primeiro Compilar
        // depois que compila tem que dar um Matcher
        Matcher encontraPadrao = padrao.matcher(texto2); // mas não é tão diretamente assim que funciona

        // como funciona a busca em exemplo:
        System.out.println("texto:  " + texto2);
        System.out.println("Indice: 0123456789");
        System.out.println("regex " + expressaoRegular);
        System.out.println("Posiçoes encontradas");
        while(encontraPadrao.find()){
            System.out.print(encontraPadrao.start() + " ");

        }
        // como ocorre a busca, o retorno das posições em que encontrou o Padrão
        // o Texto2 é para um outro exemplo, deve mudar o atributo expressaoRegular para funcionar
        // deve deixar "aba", mas esse outro exemplo serve pra nesse caso, quando o matcher retorna as posições, o que já passou
        // é desconsiderado, por conta que no caso do:
        // abababa  que retorna 0 e 4, o indice 2 tbm retorna um "aba", entretanto, esse já é o final do primeiro retorno, que traz 0
        // 01234567

    }
}
