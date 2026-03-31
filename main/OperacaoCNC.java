package implementador_concreto;

import implementador.ModoOperacao;

public class OperacaoCNC implements ModoOperacao {

    public void operar(String maquina) {
        System.out.println(maquina + " operando no modo CNC");
    }
}