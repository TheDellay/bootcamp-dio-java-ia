public class ContaCorrente {

    private double saldo;
    private double limiteChequeEspecial;

    public ContaCorrente(double depositoInicial) {

        saldo = depositoInicial;

        if (depositoInicial <= 500.00) {
            limiteChequeEspecial = 50.00;
        }else {
            limiteChequeEspecial = depositoInicial / 2.0;
        }
    }

    public double consultarSaldo() {
        return saldo;
    }

    public double consultarLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    public void depositar(double valorDeposito) {
        saldo += valorDeposito;
    }

    public void sacar(double valorSaque) {
        if (valorSaque <= saldo + limiteChequeEspecial) {
            saldo -= valorSaque;
            if (saldo < 0) {
                saldo -= -saldo * 0.20;
            }
        }
    }

    public boolean estaUsandoChequeEspecial() {
        return saldo < 0;
    }

    public void pagarBoleto(double valorPagar) {
        if (valorPagar <= saldo + limiteChequeEspecial) {
            saldo -= valorPagar;
            if (saldo < 0) {
                saldo -= -saldo * 0.20;
            }
        }
    }


}
