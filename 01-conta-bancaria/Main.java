public class Main {
    public static void main(String[] args) {

       ContaCorrente cliente1 = new ContaCorrente(800.00);
       System.out.println("Seu saldo é de: " + cliente1.consultarSaldo());

       cliente1.sacar(1000.00);
       System.out.println("Seu saldo é de: " + cliente1.consultarSaldo());

       System.out.println("Você possui: " + cliente1.consultarLimiteChequeEspecial() + " de limite no Cheque Especial.");

        if (cliente1.estaUsandoChequeEspecial()) {
            System.out.println("Sim.");
        } else {
            System.out.println("Não está usando.");
        }

        cliente1.depositar(300.00);
        System.out.println("Seu saldo é de: " + cliente1.consultarSaldo());

        if (cliente1.estaUsandoChequeEspecial()) {
            System.out.println("Sim.");
        } else {
            System.out.println("Não está usando.");
        }

        cliente1.pagarBoleto(200.00);
        System.out.println("Seu saldo é de: " + cliente1.consultarSaldo());
    }
}