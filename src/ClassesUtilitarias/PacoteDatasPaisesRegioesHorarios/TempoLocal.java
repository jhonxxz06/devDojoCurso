package ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios;

import java.time.LocalTime;
import java.time.temporal.ChronoField;

public class TempoLocal {
    static void main() {
        // LocalTime vem com o mesmo fundamento do LocalDate, mas para
        // horário, como o nome sugere
        LocalTime hora = LocalTime.of(12,15); // of -> data específica
        // a hora só vai até 23, acima disso dá exceção, 0 - 23

        LocalTime horaAgora = LocalTime.now(); // hora atual

        System.out.println(hora);
        System.out.println(horaAgora); // esse vem com nano segundos

        // métodos interessantes similares ao localDate
        System.out.println(hora.getHour());
        System.out.println(hora.getMinute());
        System.out.println(hora.getSecond());
        System.out.println(hora.get(ChronoField.AMPM_OF_DAY)); // diz se é am ou pm

        System.out.println(LocalTime.MIN);
        System.out.println(LocalTime.MAX);
        // valores mínimos e máximos ( o localDate também possui)
        System.out.println(LocalTime.MIDNIGHT);




    }
}
