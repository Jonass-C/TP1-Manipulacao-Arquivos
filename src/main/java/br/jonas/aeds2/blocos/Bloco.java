package br.jonas.aeds2.blocos;

import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RequiredArgsConstructor
@Getter
public class Bloco {

    private final @NonNull int tamanhoMaximo;
    private int bytesUsados = 0;
    private List<byte[]> registros = new ArrayList<>();
    private List<byte[]> atributos = new ArrayList<>();
    private byte[] buffer = null;
    private int bufferUsado = 0;

    public boolean cabeNovoRegistro (int tamanhoRegistro) {
        return bytesUsados + tamanhoRegistro <= tamanhoMaximo;
    }

    public void adicionarRegistro(byte[] registro) {
        flushAtributos();
        registros.add(registro);
        bytesUsados += registro.length;
    }

    private void inicializarBuffer() {
        if (buffer == null) {
            buffer = new byte[tamanhoMaximo];
            bufferUsado = 0;
        }
    }

    public boolean adicionarAtributo(byte[] atributo) {
        inicializarBuffer();

        if (!cabeNovoRegistro(atributo.length)) {
            return false;
        }

        System.arraycopy(atributo, 0, buffer, bufferUsado, atributo.length);
        bufferUsado += atributo.length;
        bytesUsados += atributo.length;
        atributos.add(atributo);

        return true;
    }

    public void flushAtributos() {
        if (buffer != null && bufferUsado > 0) {
            registros.add(Arrays.copyOf(buffer, bufferUsado));
            bufferUsado = 0;
        }
    }

}