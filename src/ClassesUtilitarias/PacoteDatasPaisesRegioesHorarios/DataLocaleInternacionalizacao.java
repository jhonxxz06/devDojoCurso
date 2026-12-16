package ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios;

import java.util.Locale;

public class DataLocaleInternacionalizacao {
    public static void main(String[] args) {
        // forma de descobrir o idioma do seu S.o em sua máquina, o meu tá pt_BR
        System.out.println(Locale.getDefault());

        // forma de descobrir as ISOS dos demais idiomas
        String[] isoCountries = Locale.getISOCountries();
        String[] isoLanguages = Locale.getISOLanguages();

        // Linguagens suportadas
        for (String isoLanguage : isoLanguages) {
            System.out.print(isoLanguage + " ");
        }
        // Países suportados
        System.out.println();
        for(String isoCountrie : isoCountries) {
            System.out.print(isoCountrie + " ");
        }

    }
}
