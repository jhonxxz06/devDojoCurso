package ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios;

import java.time.*;
import java.time.chrono.JapaneseDate;

public class ZonasDatas {
    public static void main(String [] args) {
        // Zonas são os fuso-horários do mundo, a partir do ponto 0 de fusos UTC

        System.out.println(ZoneId.SHORT_IDS); // retorna o ID das zonas
        // Java é diferente do Windows, no windows o nosso é Brasília, no Java é São Paulo

        System.out.println(ZoneId.systemDefault()); // Retorna a zona que seu sistema está

        // Como pegar uma zona? Exemplo: Tókyo
       ZoneId zonaTokyo = ZoneId.of("Asia/Tokyo");
        System.out.println(zonaTokyo);

        // com essa zona, podemos usar o LocalDateTime para trocar nosso horário
        LocalDateTime agora = LocalDateTime.now(zonaTokyo);

        System.out.println(agora); // Assim não funciona :c

        // a mudança correta é assim
        ZonedDateTime agoraTokyo = agora.atZone(zonaTokyo);
        System.out.println(agoraTokyo); // meu horário, mas indicando a zona que está retornando e as horas acrescidas
        // se eu quiser saber o horário em tokyo portanto é só acrescer 9 horas para meu horário

        // Podemos estender para outras classes
        Instant instanteAgora = Instant.now(); // Lembrando que a instant já traz formatado para a timeZone
        System.out.println(instanteAgora);

        // Adicionar a mesma zona de Tókyo
        ZonedDateTime agoraTokyo2 = instanteAgora.atZone(zonaTokyo); // mesmo Zoned, com diferença que trará o mesmo
        System.out.println(agoraTokyo2); // retorna o horário e data com a Zona, mas também a tag de Zona


        // para casos que não sabe a Zona que quer, embora saiba o horário UTC que seja essa zona
        // exp Manaus -04:00
        System.out.println(ZoneOffset.MAX);
        System.out.println(ZoneOffset.MIN);
        // os máximos e mínimos que pode adicionar em uma determinada hora

        // para Manaus por exemplo
        ZoneOffset zonaManaus = ZoneOffset.of("-04:00"); // se colocar fora dessa sintaxe vai dar erro
        LocalDateTime horarioAgora = LocalDateTime.now();
        OffsetDateTime AgoraZonaManaus = horarioAgora.atOffset(zonaManaus);
        System.out.println(AgoraZonaManaus); // retorna -4 mas não indica nada no horário em si

        OffsetDateTime passarAgoraManaus = OffsetDateTime.of(horarioAgora,zonaManaus);
        System.out.println(passarAgoraManaus);

        //é possível aplicar o instant aqui também, retorna o horário exatamente como está
        OffsetDateTime agoraManausPassar = instanteAgora.atOffset(zonaManaus);

        System.out.println(agoraManausPassar);

        // Também é possível trabalhar com diferentes calendários
        JapaneseDate dataJapao = JapaneseDate.from(LocalDate.now());
        System.out.println(dataJapao); // retorna a data e a Era que o Japão se encontra
        // Hoje 27/10/2026 -> Japanese Reiwa 8-10-27

        // também é possível consultar eras em outros anos
        JapaneseDate dataJapaoPassado = JapaneseDate.from(LocalDate.of(1940,3,4));
        System.out.println(dataJapaoPassado);





    }
}
