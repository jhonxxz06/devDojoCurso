package ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

public class MoedasFormatacaoLocale {
    public static void main(String[] args) {

        Locale localePTBR = new Locale("pt", "BR");
        Locale localeJapao = Locale.JAPAN;
        Locale localeItalia = Locale.ITALY;
        NumberFormat[] nfa = new NumberFormat[4];
        nfa[0] = NumberFormat.getCurrencyInstance(); // Nesse caso, retorna o padrão monetário determinado pela localização
        nfa[1] = NumberFormat.getCurrencyInstance(localePTBR); // real
        nfa[2] = NumberFormat.getCurrencyInstance(localeJapao); // ienes
        nfa[3] = NumberFormat.getCurrencyInstance(localeItalia); // Euro

        double valor = 10_000.2100;
        double valor2 = 1_000.2130;
        for ( NumberFormat numberFormat : nfa ) {
            numberFormat.setMaximumFractionDigits(2); //define o número máximo de dígitos pós virgula para os valores monetários
            numberFormat.getMaximumFractionDigits(); // retorna o valor máximo que terá pós virgula
            System.out.println(numberFormat.format(valor));
        }
        String valorString = "R$1.000,21";
        Double.parseDouble(valorString); // passar para Double
        try {
            System.out.println(nfa[0].parse(valorString)); // Aqui dá erro, por se tratar de um parse apenas de número,
            // e aqui é um parse de moeda, aí o valorString tem que receber os caracteres de moeda, no caso R$, $, ou o símbolo do Euro

        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
}
