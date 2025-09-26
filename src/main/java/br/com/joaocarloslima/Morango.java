package br.com.joaocarloslima;

public class Morango extends Produto {

    public void crescer() {

        tempoDeVida++;

        if (tempoDeVida == tempoDeCrescimento) {
            if (tamanho < 5) {
                tamanho++;
            }
            tempoDeCrescimento += tempoDeCrescimento;
        }

    }

    public boolean podeColher() {
        if (tamanho == 5) {
            return true;
        }
        return false;
    }
    public String getImagem(){
        return "imagem/morango" + tamanho +".png";
    }

}
