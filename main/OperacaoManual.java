package implementador_concreto;

import implementador.ModoOperacao;

public class OperacaoManual implements ModoOperacao {

    public void operar(String maquina) {
        System.out.println(maquina + " operando no modo MANUAL");
    }
}