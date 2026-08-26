

    public class CC extends Conta {

        public CC(String numero, String agencia, String titular, double saldoInicial) {
            super(numero, agencia, titular, saldoInicial);
        }

        @Override
        public void calcularTarifaMensal() {
            double tarifa = 12.00;
            this.saldo -= tarifa;
            IO.println("Tarifa mensal de R$ " + tarifa + " aplicada na Conta Corrente de " + getTitular());
        }
    }

