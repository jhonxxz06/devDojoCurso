package Exercicios;

public class NormalizarNomes {
    public static void main(String[] args) {
        System.out.println( normalizarNome("  JoÃO   pEdro"));
    }
    public static String normalizarNome(String nome){
        if(nome == null){
            return "";
        }
        String normalizado = nome.trim();

        if(normalizado.isEmpty()){
            return "";
        }

        String palavras[] = normalizado.split("\\s+");
        StringBuilder sb = new StringBuilder();

        for(String palavra : palavras) {
            String primeiraLetra = palavra.substring(0,1).toUpperCase();
            String restante = palavra.substring(1).toLowerCase();

            sb.append(primeiraLetra).append(restante).append(" ");
        }
        return sb.toString().trim();
    }
}
