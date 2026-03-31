package testes;

import abstracao_refinada.Torno;
import implementador.ModoOperacao;
import implementador_concreto.OperacaoManual;

public class TornoTeste {

    public static void main(String[] args) {
        ModoOperacao manual = new OperacaoManual();
        Torno torno = new Torno(manual);
        torno.operar();
    }
}