package Exercicios;

public class NumeroUtil {
    public static void main(String[] args) {
        System.out.println(isNumeroInteiro("Jorge"));
    }

    public static boolean isNumeroInteiro(String valor){
        if(valor == null){
            return false;
        }
        valor = valor.trim();

        if(valor.isEmpty()){
            return false;
        }
        try {
          Integer inteiro = Integer.parseInt(valor);
          return true;
        } catch(NumberFormatException e){
            System.out.println("Impossível");
            System.out.println(e);
            return false;
        }
    }
}
