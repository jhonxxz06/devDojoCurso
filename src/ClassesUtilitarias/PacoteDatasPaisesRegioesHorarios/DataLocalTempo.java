package ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;

public class DataLocalTempo {
    static void main() {
        // é praticamente uma junção das duas classes
        // LocalDate e LocalTime
        LocalDateTime dataLocal = LocalDateTime.now();
        System.out.println(dataLocal); // retorna a data completa e hora total

        LocalDateTime dataLocalEspecifica = LocalDateTime.of(2026, Month.OCTOBER,
                22, 15, 55);

        System.out.println(dataLocalEspecifica);
        System.out.println(dataLocal.getMinute());
        System.out.println(dataLocalEspecifica.getMinute());
        System.out.println(dataLocal.getYear());
        // métodos iguais aos métodos das outras duas classes

        LocalDate data = LocalDate.now();
        LocalTime tempo = LocalTime.of(13,14,22);
        // é possível escrevê-las em parse exp:
        // LocalData data2 = LocalDate.parse("2026-10-22");
        // assim como o LocalTime também suporta

        // ==== é possível também mesclar o LocalDate e o LocalTime em um LocalDateTime ======

        LocalDateTime dataGanhaHora = data.atTime(tempo);
        LocalDateTime dataGanhaHoraEspecifica = data.atTime(3,14);
        // dataGanhaHora, armazena o valor de data que recebeu horário

        System.out.println(dataGanhaHora);
        System.out.println(dataGanhaHoraEspecifica);

        // também é possível o contrário

        LocalDateTime horaGanhaData = tempo.atDate(data);
        LocalDateTime horaGanhaDataEspecifica = tempo.atDate(
                LocalDate.of(2026,Month.OCTOBER, 26));

        System.out.println(horaGanhaData);
        System.out.println(horaGanhaDataEspecifica);

    }
}
