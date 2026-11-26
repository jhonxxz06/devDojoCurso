package Exercicios;

public class BenchmarkSimples {
    public static void main(String[] args) {
        long inicio = System.currentTimeMillis();
        BenchString(100_000);
        long fim = System.currentTimeMillis();
        System.out.println(fim - inicio + " Duração em ms");
        inicio = System.currentTimeMillis();
        BenchBuilder(100_000);
        fim = System.currentTimeMillis();
        System.out.println(fim - inicio + " Duração em ms");
    }
    public static void BenchString(int tamanho){
        String concatenar = "";
        for(int i = 0; i < tamanho; i++){
            concatenar += i;
        }

    }
    public static void BenchBuilder(int tamanho){
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < tamanho; i++) {
            sb.append(i);
        }
    }
}
