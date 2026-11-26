package ClassesUtilitarias;

public class StringBuilder01 {
    public static void main(String[] args) {
        String nome = "William Suane";
        nome.concat(" DevDojo");
        System.out.println(nome);

     //   StringBuilder sb = new StringBuilder(16); // não é mais imutável pois não é + uma String
        StringBuilder sb = new StringBuilder("William Suane");

        // sb = nome;
        // não acontece pois são objetos diferentes, mesma coisa com a atribuição, se usa Append

        sb.append(" DevDojo");
        // também é possível fazer um append em um append...
        sb.append("Joao").append(" Pedro");
        // append  funciona como um concat
        System.out.println(sb);
        // prestar atenção com o retorno dos métodos em stringbuilder, pode ser que o retorno seja em String e nao aconteça nada...
    }
}
