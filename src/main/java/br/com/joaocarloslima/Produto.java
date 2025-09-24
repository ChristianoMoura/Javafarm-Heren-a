package br.com.joaocarloslima;

public class Produto {
    protected int tamanho;
    protected int tempoDeVida;
    protected int tempoDeCrescimento;

    public boolean podeColher() {
        if (tamanho == 4) {
            return true;
        }
        return false;
    }
    public int getTamanho() {
        return tamanho;
    }

    public int getTempoDeVida() {
        return tempoDeVida;
    }

    public int getTempoDeCrescimento() {
        return tempoDeCrescimento;
    }
}
