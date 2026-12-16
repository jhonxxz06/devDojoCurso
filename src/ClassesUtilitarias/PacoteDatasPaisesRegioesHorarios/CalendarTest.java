package ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios;
import java.util.Calendar;
public class CalendarTest {
    public static void main(String[] args) {
        // segunda classe criada na tentativa de consetar a classe date
        // Você não pode instanciar essa classe usando o new...
        Calendar c = Calendar.getInstance(); // instanciamos assim

        System.out.println(c); // tem muito mais infos que a classe date

        // Utilidades da classe

        // Saber o primeiro dia da semana
        c.getFirstDayOfWeek();

        // se quiser fazer um if

        if(c.getFirstDayOfWeek() == Calendar.SUNDAY){
            System.out.println("Domingo é o primeiro dia da semana");
        }
        // tem diversas, dia da semana, dia do mês, dia do ano, dia da semana no mês

        // quiser add dia a uma data

        c.add(Calendar.DAY_OF_MONTH,2);
        // ou add hora
        c.add(Calendar.HOUR, 12);
    // provavelmente é legado
    }
}
