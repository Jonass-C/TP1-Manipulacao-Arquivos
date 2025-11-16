package br.jonas.aeds2;

import br.jonas.aeds2.blocos.Estatisticas;
import br.jonas.aeds2.io.GeradorAlunos;
import br.jonas.aeds2.io.GeradorArquivo;
import br.jonas.aeds2.io.GravadorRegistros;
import br.jonas.aeds2.model.Alunos;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner scan = new Scanner(System.in);
    private static GeradorAlunos geradorAlunos = new GeradorAlunos();
    private static GravadorRegistros gravadorRegistros = new GravadorRegistros();
    private static GeradorArquivo geradorArquivo = new GeradorArquivo();
    private static Estatisticas estatisticas = new Estatisticas();

    public static void main(String[] args) throws IOException {

        System.out.print("Quantos alunos serão registrados ? ");
        int qtdAlunos = scan.nextInt();

        if (qtdAlunos <= 0) {
            System.err.println("Quantidade não aceita.");
            System.exit(0);
        }

        List<Alunos> registros = geradorAlunos.gerarAlunos(qtdAlunos);

        System.out.print("Qual o tamanho máximo dos blocos (em bytes) : ");
        int tamanhoBlocos = scan.nextInt();

        System.out.print("Registros em blocos fixos ou variáveis ? ");
        String tipoBloco = scan.next();

        if (tipoBloco.equalsIgnoreCase("fixos")) {
            gravadorRegistros.gerarBlocosFixos(registros, tamanhoBlocos);
        }
        else if (tipoBloco.equalsIgnoreCase("variaveis") || tipoBloco.equalsIgnoreCase("variáveis")) {

            System.out.print("Haverá espalhamento de registro ? ");
            String respostaEspalhamento = scan.next();

            if (respostaEspalhamento.equalsIgnoreCase("sim")) {
                gravadorRegistros.gerarBlocosVariaveisEspalhados(registros, tamanhoBlocos);
            }
            else if (respostaEspalhamento.equalsIgnoreCase("nao")) {
                gravadorRegistros.gerarBlocosVariaveisContiguos(registros, tamanhoBlocos);
            }
            else {
                System.err.println("Tipo não existente.");
                System.exit(0);
            }
        }
        else {
            System.err.println("Tipo não existente.");
            System.exit(0);
        }

        geradorArquivo.fecharArquivo();
        estatisticas.estatisticaFinal();
    }

}