

public class CP extends Conta {

    public CP(String numero, String agencia, String titular, double saldoInicial) {
        super(numero, agencia, titular, saldoInicial);
    }

    @Override
    public void calcularTarifaMensal() {
        IO.println("Conta Poupança de " + getTitular() + " é isenta de tarifa mensal.");
    }
}