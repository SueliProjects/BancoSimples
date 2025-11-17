public class ContaCorrente extends conta {
    private final double tarifaMensal = 10.0;

    @Override
    public void sacar(double valor) throws IllegalArgumentException {
        if (valor > saldo) throw new IllegalArgumentException("Saldo é insuficiente.");
        saldo -= valor;
    }

    @Override
    public void processarMes() {
        saldo -= tarifaMensal;
    }
}

