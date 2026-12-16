package ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalAdjuster;

class ObterProximoDiaUtil implements TemporalAdjuster{

    @Override
    public Temporal adjustInto(Temporal temporal) {

        // A regra desse é a seguinte: funciona e retorna o dia útil entre segunda e quinta, se o dia for sexta, sab, domingo
        // o retorno do dia útil deve ser segunda, se for segunda deve ser terça etc
        DayOfWeek diaSemana = DayOfWeek.of(temporal.get(ChronoField.DAY_OF_WEEK));
        int adicionarDias;
        switch (diaSemana){
            case THURSDAY:adicionarDias = 4;
            break;
            case FRIDAY: adicionarDias = 3;
            break;
            case SATURDAY: adicionarDias = 2;
            break;
            default: adicionarDias = 1;
        }
        return temporal.plus(adicionarDias, ChronoUnit.DAYS);
    }
}

public class AjusteTemporal {
    static void main() {
        // Classe que permite resolver questões como: quando é o próximo dia útil?
        // "Dada uma determinada data, retorne um dia útil"
    LocalDate agora = LocalDate.now();
        System.out.println(agora);
        System.out.println(agora.getDayOfWeek());

        agora = LocalDate.now().with(new ObterProximoDiaUtil());
        System.out.println(agora);
        System.out.println(agora.getDayOfWeek());




    }
}
