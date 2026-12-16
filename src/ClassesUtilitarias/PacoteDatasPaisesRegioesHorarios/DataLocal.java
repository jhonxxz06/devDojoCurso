package ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios;

import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.ChronoField;
import java.util.Calendar;
import java.util.Date;

public class DataLocal {
    static void main() {
        // LocalDate surgiu na Java 8 e é uma alternativa mais potente do pacote data
        // SEMPRE Prefira a localDate

        System.out.println(new Date());
        System.out.println(Calendar.getInstance());
        // ambos retornam Strings bem distintas entre si

        // agora a nova classe de datas
        LocalDate  data = LocalDate.of(2026, Month.OCTOBER, 22); //  só trabalha com a data em si, não tendo a hora
        // no campo de mês também é possível usar numero, 1 = Janeiro

        // e surgem varios métodos que facilitam a vida
        System.out.println(data.getYear()); // pega o ano direto, antes tinha que ter o parse
        System.out.println(data.getMonth());
        System.out.println(data.getMonthValue());
        System.out.println(data.getDayOfWeek());
        System.out.println(data.getDayOfMonth());
        System.out.println(data.lengthOfMonth()); // saber se o mês tem 28,29,30 ou 31 dias
        System.out.println(data.isLeapYear()); // saber se é ano bissexto ( booleano)
        System.out.println(data.get(ChronoField.YEAR_OF_ERA)); // buscas pontuais
        System.out.println(data.get(ChronoField.DAY_OF_MONTH));

        // outra mudança foi a formatação
        System.getLogger("Agora a saída é assim: ");
        System.out.println(data); // como fica no bd yyyy-dd-mm
        // não retorna como o sout(new Date());
        // Thu Oct 22 14:05:15 GMT-03:00 2026

        // Como pegar a data de agora
        LocalDate dataAgora =  LocalDate.now(); // A local date msm não sendo abstrata, seu construtor é privado
        // por isso não se usa "new" LocalDate data = new LocalDate

        System.out.println(dataAgora);

        // a classe é imutável, se necesária fazer mudanças, deve-se atribuir a um objeto =
        // agora = agora.plusWeeks(4) -> assim adicionaria / agora.plusWeeks(4) -> não adicionaria

    }
}
