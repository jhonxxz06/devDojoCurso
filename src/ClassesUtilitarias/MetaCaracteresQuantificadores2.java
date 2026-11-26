package ClassesUtilitarias;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MetaCaracteresQuantificadores2 {
    static void main() {

        // o regex nesse caso é o ? ( significa 0 ou 1 ocorrência )
        // regex * ( significa zero ou mais)
        // regex + ( significa uma ou mais ocorrências )
        // {n,m} de n até m ( um intervalo)
        // () -> esse é o de agrupamento
        // | -> operador "OU", funcionamento: o(v|c)o  / se tiver ovo ou oco retorna ambos
        // $ -> fim da linha
        // ==== OFC parte 2 =====
        // .  -> como funciona? Buscar números = 1.3, vai retornar = 123, 133,1@3, 1A3

        // String regex = "([a-zA-Z0-9\\._-])+@([a-z])+\\.([a-z])+"; // começo do email pode ter vários Letras maiúsculas e minúsculas de a - Z, números de 0 - 9
        // o "\\." é para chamar o "." como se ele fosse texto, não um operador, pode ter "_" também, é necessário que tenha 1 ou mais vezes,
        // após a expressão, precisa-se do "@" , depois do "@" os provedores(gmail, hotmail), que também vem de A-Z / a-z e se repetem 1 ou mais vezes
        // seguido de um "." ( ponto texto) novamente, e por fim, vem o A-Z novamente.

        // o código tem um pequeno problema, se o String texto2 tiver = "teste@gmail.com.br" não será retornado, mesmo que correto

        // =====================================
        // ======= até então é o correto =======
        // =====================================
        String regex = "([a-zA-Z0-9\\._-])+@([a-z])+(\\.([a-z])+)+"; // [...] mas de um formato que diz que pode vir mais coisa após

        // buscar todos os padrões de email válidos
        String texto2 = "luffy@hotmail.com, 123jotaro@gmail.com, #@!zoro@mail.br, teste@gmail.com, sakura@mail";

        // ====== como ver se a String / email é válida(o) ===========

        System.out.println("esse email é um email válido? : (true ou false)");
        System.out.println("#@!zoro@mail.br".matches(regex));

        System.out.println(Arrays.toString(texto2.split(","))); // Junta tudo do texto, os separando por vírgulas, nesse caso o
        //   123jotaro@gmail.com veio com espaço em branco, Solução abaixo

        System.out.println(texto2.split(",")[1].trim());

        Pattern pattern = Pattern.compile(regex);

        Matcher matcher = pattern.matcher(texto2);

        System.out.println("texto:   " + texto2);

        System.out.println("indice:  0123456789");

        System.out.println("regex  " + regex);

        System.out.println("posições encontradas");

        while (matcher.find()) {
            System.out.println(matcher.start() + " " + matcher.group() + "\n");
        }


    }
}
