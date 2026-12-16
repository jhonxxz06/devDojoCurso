package ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios;

import java.time.LocalDate;
import java.time.Period;

public class Periodo {
    static void main() {
        // Period é similar a instant, entretanto baseado em dias, meses e anos
        LocalDate agora = LocalDate.now();
        LocalDate futuro = LocalDate.now().plusYears(2).plusDays(12);

        Period p1 = Period.between(agora, futuro);  // não aceita DateTime, só local date

        System.out.println(p1);

        // temos também outra maneira:

        Period p2 = Period.ofDays(10); // retornar em dias

        Period p3 = Period.ofWeeks(55); // retornar em dias a quantidade de semanas

        Period p4 = Period.ofMonths(44); // retorna a quantidade de meses

        Period p5 = Period.ofYears(45); // retorna a quantidade em anos

        System.out.println(p2);

        System.out.println(p3);

        System.out.println(p4);

        System.out.println(p5);

        // O java não retorna a quantidades de outros = quantidade de meses em semanas etc
        // a Classe que faz isso é a ChronoUnit






    }
}
