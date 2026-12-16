package ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FormatacaoSimplesDatas {
    public static void main(String[] args) {
        // oferece mais simplicidade que a DateFormat
        String mascara = "yyyy.MM.dd G 'at' HH:mm:ss z"; // retorno: 2026.10.16 d.C. at 17:40:12 BRT
        String mascara2 = "'Amsterdam' dd 'de' MMMM 'de' yyyy" ; // usando a documentação é possível brincar bastante,
        // retorno: Amsterdam 16 de outubro de 2026
        SimpleDateFormat sdf = new SimpleDateFormat(mascara);
        SimpleDateFormat sdf2 = new SimpleDateFormat(mascara2);

        System.out.println(sdf.format(new Date()));
        System.out.println(sdf2.format(new Date()));

        // é possível fazer em parse também:
        try {
            System.out.println(sdf2.parse("Amsterdam 16 de outubro de 2026")); // o retorno não será formatado como isso,
            // serão ignorados muitos pontos distintos, retorna o parse de date, somente pegando os valores reconhecidos, nada de formatação
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }

    }
}
