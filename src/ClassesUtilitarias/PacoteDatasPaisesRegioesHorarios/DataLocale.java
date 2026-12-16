package ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios;

import java.text.DateFormat;
import java.util.Calendar;
import java.util.Locale;

public class DataLocale {
    // formatar moedas, datas, por localização da jvm
    public static void main(String[] args) {
        Locale localeItaly = new Locale("it", "IT");
        Locale localeCH = new Locale("it", "CH");

        Calendar calendar = Calendar.getInstance();

        DateFormat.getDateInstance(DateFormat.FULL, localeItaly);
        DateFormat.getDateInstance(DateFormat.FULL, localeCH);

        // Essa classe serve para retornar dados como data e moeda que variem de acordo com o país, como nesse caso
        // Italia e Suíça, no caso formatado nesses padrões, retorna com o nome do mês no idioma, a formatação da data
        // muda tbm

        System.out.println(localeItaly.getDisplayCountry());
        System.out.println(localeItaly.getDisplayCountry(localeCH));

        // o que acontece aí em cima, o primeiro SOUT mostraria o local no idioma da JVM, já no de baixo, ao passar o
        // parâmetro, retorna no idioma padrão do locale, nesse caso suíço / italiano

        System.out.println(localeItaly.getDisplayLanguage());
        // retorna o idioma falado, possui o mesmo funcionamento


    }
}
