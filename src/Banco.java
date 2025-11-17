public class Banco {
    private conta[] contas;
    private int contador;

    public Banco(int capacidade) {
        contas = new conta[capacidade];
        contador = 0;
    }
    public void criarConta(conta conta) {
        if (contador < contas.length) {
            contas[contador++] = conta;
        } else {
            System.out.println("Capacidade máxima de contas foi atingida.");
        }
    }
    public void processarMes() {
        for (int i = 0; i < contador; i++) {
            contas[i].processarMes();
        }
    } public void listarContas() {
        for (int i = 0; i < contador; i++) {
            System.out.println("Conta " + (i + 1) + ": Saldo = " + contas[i].getSaldo());
        }
    }
}

