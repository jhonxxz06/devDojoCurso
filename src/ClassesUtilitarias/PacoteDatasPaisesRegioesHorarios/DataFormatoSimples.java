package ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DataFormatoSimples {
    static void main() {
        String data  = "yyyy.MM.dd G 'at'  HH:mm:ss z";
        String data2  = "'Amsterdam' dd 'de' MMMM 'de' yyyy"; // com aspas simples = são
        // ignorados pelo SimpleDateFormat
        // classe mais flexível para formatar essa foi  a intenção dela
        SimpleDateFormat sdf = new SimpleDateFormat(data);
        SimpleDateFormat sdf2 = new SimpleDateFormat(data2);

        // mas é necessário formatar
        System.out.println(sdf.format(new Date())); // retorna uma String
        System.out.println(sdf2.format(new Date()));

        // é possível usar um parse, mas não seguir as normas de escrever por extenso etc




    }
}
