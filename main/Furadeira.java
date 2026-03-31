package abstracao_refinada;

import abstracao.Maquina;
import implementador.ModoOperacao;

public class Furadeira extends Maquina {

    public Furadeira(ModoOperacao modoOperacao) {
        super(modoOperacao);
    }

    public void operar() {
        modoOperacao.operar("Furadeira");
    }
}