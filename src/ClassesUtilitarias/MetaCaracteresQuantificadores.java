package ClassesUtilitarias;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MetaCaracteresQuantificadores {
    static void main() {

        // o regex nesse caso é o ? ( significa 0 ou 1 ocorrência )
        // regex * ( significa zero ou mais)
        // regex + ( significa uma ou mais ocorrências )
        // {n,m} de n até m ( um intervalo)
        // () -> esse é o de agrupamento
        // | -> operador "OU", funcionamento: o(v|c)o  / se tiver ovo ou oco retorna ambos
        // $ -> fim da linha


        // vamos utilizar os quantificadores por ocasião que antes deles, campos como "FFABC" não dão certo
        // ====== UTILIDADE MÁXIMA DESSE CODIGO: RETORNAR UM HEXADECIMAL VÁLIDO ==========================
       // String regex = "0[xX][0-9a-fA-F]"; // como estava antes

        // String regex = "0[xX]([0-9a-fA-F])*"; // como ficou, como lê-se (xaxsada)*  -> quero esses valores
        // aqui zero ou mais vezes

         //String regex = "0[xX]([0-9a-fA-F])*"; // como ficou, como lê-se (xaxsada)*  -> quero esses valores
        // uma ou mais vezes

        // String regex = "0[xX]([0-9a-fA-F])*\\s"; // como ficou, como lê-se (xaxsada)*  -> quero esses valores
        // uma ou mais vezes, que estão seguidos de um espaço em branco, só retorna 0xFFABC nesse caso, mas o 0x1 que é
        // válido não é retornado.

        String regex = "0[xX]([0-9a-fA-F])+(\\s|$)"; // como ficou, como lê-se (xaxsada)*  -> quero esses valores
        // uma ou mais vezes, que estão seguidos de um espaço em branco OU fim da linha( é o ultimo ao acabar)

        // verificação de qual é o decimal
        String texto2 = "12 0x 0X 0xFFABC 0x10G 0x1";



        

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
