package br.com.joaocarloslima;

public class Cenoura extends Produto {


    public void crescer() {

        tempoDeVida++;

        if (tempoDeVida == tempoDeCrescimento) {
            if (tamanho < 4) {
                tamanho++;
            }
            tempoDeCrescimento += tempoDeCrescimento;
        }

    }

    public boolean podeColher() {
        if (tamanho == 4) {
            return true;
        }
        return false;
    }
        public String getImagem(){
            return "imagem/cenoura" + tamanho +".png";
        }

    }