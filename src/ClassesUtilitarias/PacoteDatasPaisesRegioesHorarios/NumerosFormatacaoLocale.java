package ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

public class NumerosFormatacaoLocale {
    public static void main(String[] args) {

        Locale localePTBR = new Locale("pt", "BR");
        Locale localeJapao = Locale.JAPAN; // é uma alternativa de como definir
        Locale localeItalia = Locale.ITALY;
        NumberFormat[] nfa = new NumberFormat[4];
        nfa[0] = NumberFormat.getInstance();
        nfa[1] = NumberFormat.getInstance(localePTBR);
        nfa[2] = NumberFormat.getInstance(localeJapao);
        nfa[3] = NumberFormat.getInstance(localeItalia);

        double valor = 10_000.2100;
        for ( NumberFormat numberFormat : nfa ) {
            System.out.println(numberFormat.format(valor));
            // ao executar, percebe-se que para o JP, a separação dos decimais é " . " e os demais é " , "
        }

        String valorString = "1_000.2130";
        Double.parseDouble(valorString); // passar para Double
        try {
            System.out.println(nfa[0].parse(valorString)); // retorna 1 por conta do _ que é um caractere inválido, se deixar
            // valorString = "1000.2130"; vai retornar 1000.213
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
}
