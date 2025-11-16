package br.jonas.aeds2.io;

import br.jonas.aeds2.blocos.Bloco;
import lombok.NoArgsConstructor;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@NoArgsConstructor
public class GeradorArquivo {

    private static FileOutputStream file;

    public static void gravarArquivo(Bloco bloco) throws IOException {

        for (byte[] registro : bloco.getRegistros()) {
            file.write(registro);
            file.write('\n');
        }

    }

    private static void criarArquivo() throws FileNotFoundException {
        file = new FileOutputStream("src/main/resources/alunos.dat");
    }

    public void fecharArquivo() throws IOException {
        file.close();
    }

    public static void gravarBloco(Bloco bloco, int numBloco) throws IOException {

        if (numBloco == 1) {
            limparPasta();
            criarArquivo();
        }

        FileOutputStream file = new FileOutputStream(String.format("src/main/resources/bloco%d.dat", numBloco));

        for (byte[] registro : bloco.getRegistros()) {
            file.write(registro);
            file.write('\n');
        }

        file.close();
        gravarArquivo(bloco);
    }

    public static void limparPasta() throws IOException {
        Path pasta = Paths.get("src/main/resources");
        if (Files.exists(pasta)) {
            try (var arquivos = Files.list(pasta)) {
                arquivos.filter(Files::isRegularFile).forEach(path -> {
                    try {
                        Files.delete(path);
                    } catch (IOException e) {
                        System.err.println("Erro ao deletar " + path.getFileName());
                    }
                });
            }
        }
    }

}