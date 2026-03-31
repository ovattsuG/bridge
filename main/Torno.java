package abstracao_refinada;

import abstracao.Maquina;
import implementador.ModoOperacao;

public class Torno extends Maquina {

    public Torno(ModoOperacao modoOperacao) {
        super(modoOperacao);
    }

    public void operar() {
        modoOperacao.operar("Torno");
    }
}