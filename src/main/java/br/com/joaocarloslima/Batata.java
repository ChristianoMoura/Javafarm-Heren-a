package br.com.joaocarloslima;

public class Batata extends Produto {


    public void crescer() {

        tempoDeVida++;

        if (tempoDeVida == tempoDeCrescimento) {
            if (tamanho < 3) {
                tamanho++;
            }
            tempoDeCrescimento += tempoDeCrescimento;
        }

    }

    public boolean podeColher() {
        if (tamanho == 3) {
            return true;
        }
        return false;
    }
    public String getImagem(){
       return "imagem/batata" + tamanho +".png";
    }

}
