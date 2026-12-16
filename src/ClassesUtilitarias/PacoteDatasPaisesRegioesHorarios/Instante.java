package ClassesUtilitarias.PacoteDatasPaisesRegioesHorarios;

import java.time.Instant;

public class Instante {
    static void main() {
        // instant é parecida com a Date ( a que começa em 1970)
        // Mas instant trabalha com nanosegundos
        // Um ponto instantâneo dentro de uma linha do tempo
        Instant agora = Instant.now(); // tudo de 1970 até agora em nanossegundos;

        System.out.println(agora); // o "Z" no final é o Zulu time, que é o horário compartilhado do mundo /
        // de um uso mais militar e conhecida como UTC também

        // O zulu time é bom para salvar / consultar no banco e caso for salvar / consultar
        // considerando diferentes locais por ser neutro, é so fazer a diferença, como para são Paulo:
        // reduziria para -3, já que em Sp: UTC-3

        System.out.println(Instant.ofEpochSecond(3)); // retorna os 3 primeiros segundos de 1970
        System.out.println(Instant.ofEpochSecond(3, 100)); // retorna os 3 primeiros segundos + nanossegundos

        // é uma classe que existe mas que deve possuir pouquíssimas aplicações práticas
        // O instant é voltado para publicação etc







    }
}
