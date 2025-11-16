package br.jonas.aeds2.io;

import br.jonas.aeds2.blocos.Bloco;
import br.jonas.aeds2.blocos.Estatisticas;
import br.jonas.aeds2.model.Alunos;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.List;

@NoArgsConstructor
public class GravadorRegistros {

    public void gerarBlocosFixos(List<Alunos> registros, int tamanhoBloco) throws IOException {

        Bloco bloco = new Bloco(tamanhoBloco);
        int numBloco = 0;

        for (Alunos alunos : registros) {
            byte[] bytesRegistro = alunos.bytesFixos();

            if (!bloco.cabeNovoRegistro(bytesRegistro.length)) {
                GeradorArquivo.gravarBloco(bloco, ++numBloco);
                Estatisticas.estatisticasBloco(bloco);
                bloco = new Bloco(tamanhoBloco);
            }

            bloco.adicionarRegistro(alunos.bytesFixos());
        }

        GeradorArquivo.gravarBloco(bloco, ++numBloco);
        Estatisticas.estatisticasBloco(bloco);
    }

    public void gerarBlocosVariaveisContiguos(List<Alunos> registros, int tamanhoBloco) throws IOException {

        Bloco bloco = new Bloco(tamanhoBloco);
        int numBloco = 0;

        for (Alunos alunos : registros) {
            byte[] bytesRegistro = alunos.bytesVariaveis();

            if (!bloco.cabeNovoRegistro(bytesRegistro.length)) {
                GeradorArquivo.gravarBloco(bloco, ++numBloco);
                Estatisticas.estatisticasBloco(bloco);
                bloco = new Bloco(tamanhoBloco);
            }

            bloco.adicionarRegistro(alunos.bytesVariaveis());
        }

        GeradorArquivo.gravarBloco(bloco, ++numBloco);
        Estatisticas.estatisticasBloco(bloco);
    }

    public void gerarBlocosVariaveisEspalhados(List<Alunos> registros, int tamanhoBloco) throws IOException {

        Bloco bloco = new Bloco(tamanhoBloco);
        int numBloco = 0;

        for (Alunos aluno : registros) {
            byte[] bytesRegistro = aluno.bytesVariaveis();

            if (bloco.cabeNovoRegistro(bytesRegistro.length)) {
                bloco.adicionarRegistro(bytesRegistro);
                continue;
            }

            for (byte[] atributo : aluno.bytesAtributos()) {
                if (!bloco.adicionarAtributo(atributo)) {
                    bloco.flushAtributos();
                    GeradorArquivo.gravarBloco(bloco, ++numBloco);
                    Estatisticas.estatisticasBloco(bloco);
                    bloco = new Bloco(tamanhoBloco);

                    bloco.adicionarAtributo(atributo);
                }
            }
        }

        bloco.flushAtributos();
        GeradorArquivo.gravarBloco(bloco, ++numBloco);
        Estatisticas.estatisticasBloco(bloco);
    }

}