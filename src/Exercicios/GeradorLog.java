package Exercicios;

public class GeradorLog {
    public static void main(String[] args) {
        System.out.println(gerarLog(3));
    }
    public static String gerarLog(int etapas){
        StringBuilder sb = new StringBuilder();
        String antesetapa = ("[INFO] Etapa ");
        String posnumero = (" iniciada\n");
        for(int i = 1; i <= etapas; i++){
            sb.append(antesetapa).append(i).append(posnumero);
        }
        sb.append("[INFO] Processo finalizado\n");

        return sb.toString();
    }
}
