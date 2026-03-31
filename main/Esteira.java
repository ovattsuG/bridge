package abstracao_refinada;

import abstracao.Maquina;
import implementador.ModoOperacao;

public class Esteira extends Maquina {

    public Esteira(ModoOperacao modoOperacao) {
        super(modoOperacao);
    }

    public void operar() {
        modoOperacao.operar("Esteira");
    }
}