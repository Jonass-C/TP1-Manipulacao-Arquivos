package br.jonas.aeds2.blocos;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class Estatisticas {

    private static int totalBlocos = 0;
    private static double eficienciaTotal = 0;

    public static void estatisticasBloco(Bloco bloco) {
        totalBlocos++;
        double porcentagem = (double) (100 * bloco.getBytesUsados()) / bloco.getTamanhoMaximo();
        System.out.printf("Bloco %d: %d bytes (%.2f%% cheio)\n", totalBlocos, bloco.getBytesUsados(), porcentagem);
        eficienciaTotal += porcentagem;
    }

    public void estatisticaFinal() {
        System.out.println("Total de blocos : " + totalBlocos);
        System.out.printf("Eficiência total : %.2f%%",  eficienciaTotal/totalBlocos);
    }

}
