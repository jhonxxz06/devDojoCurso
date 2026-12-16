package ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;

public class DuracaoDuration {
    static void main() {

        // classe > Duration < é voltada para calcular o intervalo entre duas data
        // quantidade de horas, minutos e segundos, mas é baseada em segundos e nanossegundos
        // A classe > Period < é focada para a quantidade de datas de diferença

        //A localDate não pode trabalhar com a duration
        LocalDateTime agora = LocalDateTime.now();
        LocalDateTime futuro = LocalDateTime.of(2026, Month.OCTOBER, 27, 14,25);
        // trabalhamos com segundos e milessegundos, podemos trabalhar com a > LocalTime <

        LocalTime tempoAtual = LocalTime.now();
        LocalTime tempoFuturo = LocalTime.of(16,55);

        // Intervalo sobre um tempo
        Duration duracaoIntervaloDias = Duration.between(agora, futuro);
        System.out.println(duracaoIntervaloDias); // A forma de representação vem da ISO 8601, o "T" precede algo
        // que vai retornar o time / tempo / hora como no LocalDateTime.now();

        Duration duracaoIntervaloHoras = Duration.between(tempoAtual,tempoFuturo);
        System.out.println(duracaoIntervaloHoras);

        // Reforçando, duration não aceita LocalDate

        Duration duracaoDias = Duration.ofDays(20);// Método para saber a duraçao de 20 dias
        System.out.println(duracaoDias);

        Duration duracaoMinutos = Duration.ofMinutes(3); // duração de minutos para minutos
    }
}
