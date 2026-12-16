package ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios;

import java.time.LocalDateTime;
import java.time.Month;
import java.time.temporal.ChronoUnit;

public class UnidadeCronologicaChronoUnit {
    static void main() {
        // Classe utilitária que permite pegar a quantidade de meses presentes na semanas etc
        // Classe relacionada a questões de data e período

        LocalDateTime nascimento = LocalDateTime.of(1970, Month.DECEMBER, 4, 12,45);

        System.out.println(ChronoUnit.DAYS.between(nascimento,
                LocalDateTime.now())); // Calcula os dias entre esse aniversário e hoje

        System.out.println(ChronoUnit.WEEKS.between(nascimento, LocalDateTime.now()));

        System.out.println(ChronoUnit.MONTHS.between(nascimento, LocalDateTime.now()));

        System.out.println(ChronoUnit.YEARS.between(nascimento, LocalDateTime.now()));


    }
}
