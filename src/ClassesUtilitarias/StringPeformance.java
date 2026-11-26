package ClassesUtilitarias;

public class StringPeformance {
    public static void main(String[] args) {
        // melhorar a peformance das strings
        long inicio = System.currentTimeMillis();
        concatString(100_000); // underline para facilitar a vizualização
        long fim = System.currentTimeMillis();

        // salva o inicio -> executa o método -> salva o tempo decorrente, para vermos o tempo de execução

        System.out.println("tempo gasto para String " + (fim - inicio) + "ms");

        // com o tempo melhorado...

        inicio = System.currentTimeMillis();
        concatStringBuilder(100_000);
        fim = System.currentTimeMillis();
        System.out.println("tempo gasto para StringBuilder " + (fim - inicio) + "ms");
    }
    private static void concatString(int tamanho){
        String texto = "";
        for (int i = 0; i < tamanho; i++){
            texto += i; // 0, 01, 012, 013 {...}
        }
    }
    private static void concatStringBuilder(int tamanho){ // tipo de classe criada para melhorar o desempenho das Strings
        StringBuilder sb = new StringBuilder(tamanho);
        for (int i = 0; i < tamanho; i++){
            sb.append(i); // vai dar um append no objeto dentro
        }
    }
    // Existe uma para quem trabalha com acesso de múltiplas threads ao mesmo recurso...
    // só no futuro...

    private static void concatStringBuffer(int tamanho){ // tipo de classe criada para melhorar o desempenho das Strings por threads
        StringBuffer sbfr = new StringBuffer(tamanho);
        for (int i = 0; i < tamanho; i++){
            sbfr.append(i); // vai dar um append no objeto dentro
        }
    }

}
