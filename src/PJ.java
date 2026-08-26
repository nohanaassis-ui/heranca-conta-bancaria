
public class PJ extends Conta {

    public PJ (String numero, String agencia, String titular, double saldoInicial) {
        super(numero, agencia, titular, saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        double taxaSaque = 1.50;
        double valorTotal = valor + taxaSaque;

        if (valor > 0 && getSaldo() >= valorTotal) {
            this.saldo -= valorTotal;
            IO.println("Saque de R$ " + valor + " (+ taxa de R$ " + taxaSaque + ") na Conta PJ de " + getTitular());
        } else {
            IO.println("Saldo insuficiente para saque de R$ " + valor + " com taxa de R$ " + taxaSaque);
        }
    }

    @Override
    public void calcularTarifaMensal() {
        double tarifa = 20.00;
        this.saldo -= tarifa;
        IO.println("Tarifa mensal de R$ " + tarifa + " aplicada na Conta PJ de " + getTitular());
    }
}
