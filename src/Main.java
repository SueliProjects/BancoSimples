public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco(5); 
        conta cc = new ContaCorrente();
        conta cp = new ContaPoupanca();

        banco.criarConta(cc);
        banco.criarConta(cp);

        try {
            cc.depositar(500);
            cp.depositar(1000);

            banco.listarContas();

            cc.sacar(100);
            cp.sacar(200);

            banco.processarMes();
            banco.listarContas();

        }catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}

