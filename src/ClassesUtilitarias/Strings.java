package ClassesUtilitarias;

public class Strings {
    public static void main(String[] args) {
        // Strings são imutáveis
        String nome = "William"; // String constant poll
        String nome2 = "William";

       nome = nome.concat(" Suane");
            // quando está nome.concat(" Suane"); o resultado continua sendo true pois o espaço da variável continua mantendo seu valor
        // sem o concat
        // sempre lembrar de reassociar o valor em caso de alguma mudança
        System.out.println(nome);
        System.out.println(nome == nome2);

        String nome3 = new String("William");  // geralmente nunca vai se ver isso no mundo real | 1 variável de referência
        // 2 objeto do tipo String, 3 uma string no pool de String

        System.out.println(nome2 == nome3);

        // vai printar "false" pois mesmo sendo o mesmo valor, a var nome3 está fazendo referência em outro local fora da pool de strings

        System.out.println(nome2 == nome3.intern());
        // comparado com o valor dentro do pool de string, pegando nele a referência.


    }
}
