public class EsteiraTeste {

    public static void main(String[] args) {

        ModoOperacao manual = new OperacaoManual();
        ModoOperacao automatica = new OperacaoAutomatica();

        Maquina esteiraManual = new Esteira(manual);
        Maquina esteiraAuto = new Esteira(automatica);

        esteiraManual.operar();
        esteiraAuto.operar();
    }
}