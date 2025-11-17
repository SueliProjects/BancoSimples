public abstract class conta {
    protected double saldo;

    public void depositar(double valor) throws IllegalArgumentException {
        if (valor <= 0) throw new IllegalArgumentException("Valor inválido para depósito.");
        saldo += valor;
    }

    public abstract void sacar(double valor) throws IllegalArgumentException;

    public double getSaldo() {
        return saldo;
    }
    public abstract void processarMes();
}

