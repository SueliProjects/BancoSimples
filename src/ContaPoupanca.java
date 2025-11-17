public class ContaPoupanca extends conta {
    private final double jurosMensal = 0.05;

    @Override
    public void sacar(double valor) throws IllegalArgumentException {
        if (valor > saldo) throw new IllegalArgumentException("Saldo é insuficiente.");
        saldo -= valor;
    }
    @Override
    public void processarMes() {
        saldo += saldo * jurosMensal;
    }
}

