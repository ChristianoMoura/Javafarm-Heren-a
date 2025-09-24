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
    public String getImagem(){
       return "imagem/batata" + tamanho +".png";
    }

}
