package ClassesUtilitarias;

public class Wrappers {
    // objetos que irão encapsular os tipos primitivos, byte, long, int, short, char, boolean etc
     // encapsular os tipos primitivos e transformá-los em objetos

    // para fazermos um wrapper pegamos o tipo primitivo e começamos com letra maiuscula, mas int vira Integer e char vira Charater
    // Agora não são tipos primitivos, trabalhamos com objetos, regras do polimorfismo etc, mas o tipo primitivo é prioritário
    byte bite = 1;
    Byte bite2 = 1;

    // Autoboxing / boxing ; transformar um tipo primitivo em Wrapper
    int inteiro1 = 12;
    Integer inteiro2 = 12;

    // unboxing Wrapper em primitivo

    int inteiro3 = inteiro2;

    // passar uma string em um valor Wrapper

     Integer inteiro4 = Integer.parseInt("12");

      boolean verdadeiro = Boolean.parseBoolean("true");

    public static void main(String[] args) {
       // System.out.println(inteiro4);
       // System.out.println(verdadeiro);
    }
}
