package implementador_concreto;

import implementador.ModoOperacao;

public class OperacaoAutomatica implements ModoOperacao {

    public void operar(String maquina) {
        System.out.println(maquina + " operando no modo AUTOMATICO");
    }
}