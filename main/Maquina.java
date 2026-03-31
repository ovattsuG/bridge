package abstracao;

import implementador.ModoOperacao;

public abstract class Maquina {

    protected ModoOperacao modoOperacao;

    public Maquina(ModoOperacao modoOperacao) {
        this.modoOperacao = modoOperacao;
    }

    public void setModoOperacao(ModoOperacao modoOperacao) {
        this.modoOperacao = modoOperacao;
    }

    public abstract void operar();
}