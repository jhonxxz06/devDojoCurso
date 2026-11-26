package Exercicios;

public class ComparadorStrings {
    public static void main(String[] args) {
    String a = "Java";
    String b = new String("Java");

    compararStrings(a,b);
    }
    public static void compararStrings(String a, String b){
        System.out.println("Resultado de a == b");
        System.out.println(a == b);
        System.out.println("Resultado de .equals()");
        System.out.println(a.equals(b));
        System.out.println("Resultado de a.intern() == b.intern()");
        System.out.println(a.intern() == b.intern());
    }
}
