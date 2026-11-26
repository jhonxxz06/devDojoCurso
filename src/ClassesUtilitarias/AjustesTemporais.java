package classesUtilitarias;

import jdk.swing.interop.SwingInterOpUtils;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;

public class AjustesTemporais {
    static void main() {
        // classe estática para realizar ajustes no tempo
        LocalDate agora = LocalDate.now();
        System.out.println(agora);
        // é possível ter um método para mudar uma data, mas manter as demais
        // Métodos para mudar coisas pontuais de datas
        agora = agora.withDayOfMonth(31);

        System.out.println(agora);

        // Para o mês tbm

        agora = agora.withMonth(3);

        System.out.println(agora + " " + agora.getMonth());

    // Aqui tudo ainda não é temporal Adjusters

        // Não é um método muito poderoso, não é capaz de retornar dia útil nem nada

        // NÃO CONFUNDIR TemporalAdjusters com TemporalAdjuster
        System.out.println("===== COMEÇOU TEMPORAL ADJUSTERS =====");
        // Começa agora
        LocalDate agorinha = LocalDate.now().with(TemporalAdjusters.nextOrSame(DayOfWeek.TUESDAY)); //Busca a data mais próxima do dia, não importando se é hoje ou próxima semana
        System.out.println(agorinha);
        System.out.println(agorinha.getDayOfWeek());

        System.out.println("========");

        LocalDate agorinha2 = LocalDate.now().with(TemporalAdjusters.next(DayOfWeek.TUESDAY)); //Busca a data mais próxima do dia, ignorando se for hoje, mas buscando na próxima semana
        System.out.println(agorinha2);
        System.out.println(agorinha2.getDayOfWeek());

        System.out.println("===========");

        LocalDate agorinha3 = LocalDate.now().with(TemporalAdjusters.previous(DayOfWeek.TUESDAY)); // Busca o último dia que foi, na última semana
        System.out.println(agorinha3);
        System.out.println(agorinha3.getDayOfWeek());

        System.out.println("===========");

        LocalDate agorinha4 = LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.TUESDAY)); // Funciona igual acima, mas retorna hoje se o dia for hoje
        System.out.println(agorinha4);
        System.out.println(agorinha4.getDayOfWeek());

        LocalDate agorinha5 = LocalDate.now().with(TemporalAdjusters.firstDayOfMonth()); // Buscar o primeiro dia do mês
        System.out.println(agorinha5);
        System.out.println(agorinha5.getDayOfWeek());

        LocalDate agorinha6 = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth()); // Buscar o último dia do mês
        System.out.println(agorinha6);
        System.out.println(agorinha6.getDayOfWeek());

        LocalDate agorinha7 = LocalDate.now().with(TemporalAdjusters.firstDayOfNextYear()); // Buscar o primeiro dia do próximo ano
        System.out.println(agorinha7);
        System.out.println(agorinha7.getDayOfWeek());


    }
}
