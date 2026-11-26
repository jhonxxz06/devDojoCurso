package ClassesUtilitarias;

public class Strings2 {
    public static void main(String[] args) {
        // alguns dos principais métodos
        String nome = "Luffy";
        String numeros = "012345";
        String nome2 = "    Lusofono";
        System.out.println(nome.charAt(0)); //Retorna um char da "string" pelo índice

        System.out.println(nome.length()); // Retorna o tamanho de uma "String"

        System.out.println(nome.replace("L", "T")); // Realoca valores na String, por char

        System.out.println(nome.toLowerCase());

        System.out.println(nome.toUpperCase());

        System.out.println(numeros.substring(0,2)); // o índice final é sempre um a menos do que esta falando

        System.out.println(nome2.trim()); // remote os caracteres em branco
        System.out.println(nome2);
    }
}
