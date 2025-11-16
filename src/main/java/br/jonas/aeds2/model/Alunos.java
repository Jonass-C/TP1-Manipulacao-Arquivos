package br.jonas.aeds2.model;

import lombok.AllArgsConstructor;
import lombok.NonNull;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
public class Alunos {

    private @NonNull int matricula;
    private @NonNull String nome; // máximo 50
    private @NonNull String cpf;
    private @NonNull String curso; // máximo 30
    private @NonNull String nomeMae; // máximo 30
    private @NonNull String nomePai; // máximo 30
    private @NonNull int anoIngresso;
    private @NonNull double coeficiente;

    public byte[] bytesFixos() {

        StringBuilder builder = new StringBuilder();

        builder.append(String.format("%09d", matricula)).append(';');
        builder.append(preencherEspaco(nome, 50)).append(';');
        builder.append(cpf).append(';');
        builder.append(preencherEspaco(curso, 30)).append(';');
        builder.append(preencherEspaco(nomeMae, 30)).append(';');
        builder.append(preencherEspaco(nomePai, 30)).append(';');
        builder.append(String.format("%04d", anoIngresso)).append(';');
        builder.append(String.format("%05.2f", coeficiente)).append(';');

        byte[] registro = builder.toString().getBytes(StandardCharsets.ISO_8859_1);

        // Garante que terá exatamente 176 bytes
        if (registro.length > 176) {
            byte[] finalBytes = new byte[176];
            System.arraycopy(registro, 0, finalBytes, 0, 176);
            return finalBytes;
        }

        return registro;
    }

    private String preencherEspaco(String campo, int maximoCaracteres) {

        if (campo.length() >= maximoCaracteres) {
            return campo.substring(0, maximoCaracteres);
        }

        return String.format("%-" + maximoCaracteres + "s", campo).replace(' ', '#');
    }

    public byte[] bytesVariaveis() {

        StringBuilder builder = new StringBuilder();

        builder.append(matricula).append(';');
        builder.append(nome).append(';');
        builder.append(cpf).append(';');
        builder.append(curso).append(';');
        builder.append(nomeMae).append(';');
        builder.append(nomePai).append(';');
        builder.append(anoIngresso).append(';');
        builder.append(String.format("%.2f", coeficiente)).append(';');

        return builder.toString().getBytes();
    }

    public List<byte[]> bytesAtributos() {

        List<byte[]> atributos = new ArrayList<>();

        atributos.add((matricula + ";").getBytes());
        atributos.add((nome + ";").getBytes());
        atributos.add((cpf + ";").getBytes());
        atributos.add((curso + ";").getBytes());
        atributos.add((nomeMae + ";").getBytes());
        atributos.add((nomePai + ";").getBytes());
        atributos.add((anoIngresso + ";").getBytes());
        atributos.add((String.format("%.2f;", coeficiente)).getBytes());

        return atributos;
    }

}