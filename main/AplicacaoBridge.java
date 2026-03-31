package aplicacao;

import abstracao.Maquina;
import abstracao_refinada.Esteira;
import abstracao_refinada.Furadeira;
import abstracao_refinada.Torno;
import implementador.ModoOperacao;
import implementador_concreto.OperacaoAutomatica;
import implementador_concreto.OperacaoCNC;
import implementador_concreto.OperacaoManual;

public class AplicacaoBridge {

    public static void main(String[] args) {

        ModoOperacao manual = new OperacaoManual();
        ModoOperacao automatica = new OperacaoAutomatica();
        ModoOperacao cnc = new OperacaoCNC();

        Maquina torno = new Torno(manual);
        torno.operar();

        Maquina esteira = new Esteira(automatica);
        esteira.operar();

        Maquina furadeira = new Furadeira(cnc);
        furadeira.operar();
    }
}