
public abstract class Conta {
    private String numero;
    private String agencia;
    private String titular;
    protected double saldo;

    public Conta(String numero, String agencia, String titular, double saldoInicial) {
        this.numero = numero;
        this.agencia = agencia;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            IO.println("Depósito de R$ " + valor + " realizado na conta de " + titular);
        } else {
            IO.println("Valor inválido para depósito.");
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && this.saldo >= valor) {
            this.saldo -= valor;
            IO.println("Saque de R$ " + valor + " realizado na conta de " + titular);
        } else {
            IO.println("Saldo insuficiente para saque de R$ " + valor);
        }
    }

    public String getStatus() {
        if (this.saldo > 0) {
            return "Positivo";
        } else if (this.saldo == 0) {
            return "Zerado";
        } else {
            return "Negativo";
        }
    }

    @Override
    public String toString() {
        return "Conta{" +
                "numero='" + numero + '\'' +
                ", agencia='" + agencia + '\'' +
                ", titular='" + titular + '\'' +
                ", saldo=" + saldo +
                ", status=" + getStatus() +
                '}';
    }

    public void exibirSaldo() {
        IO.println(this.toString());
    }

    public abstract void calcularTarifaMensal();

    public String getNumero() {
        return numero;
    }

    public String getAgencia() {
        return agencia;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }



    }


