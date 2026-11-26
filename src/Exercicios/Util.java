package Exercicios;
// aqui é para ser uma classe utilitária, que não tenha atributo, nem instâncias
public final class Util {


    private Util(){

    }

    public static boolean isVazio(String palavra){
        if (palavra.isEmpty()){
            return true;
        }
        else {
            return false;
        }
    }
    public static String inverter(String palavra){
        StringBuilder invertida = new StringBuilder(palavra);
        invertida.reverse();

        return invertida.toString();
    }
    public static int contarCaracteres(String palavra){
        int contagem = palavra.length();
        return contagem;
    }
    public static String removerEspacos(String palavra){
        return palavra.trim();
    }

    public static void main(String[] args) {
        System.out.println(Util.contarCaracteres("carro"));
        System.out.println(Util.inverter("carro"));
        System.out.println(Util.removerEspacos(" carro   "));
        System.out.println(Util.isVazio(""));
        System.out.println(Util.isVazio("Carro"));

    }
}

