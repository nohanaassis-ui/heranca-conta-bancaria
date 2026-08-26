

    public static void main() {
        // 1. Criar instâncias
        Conta cc = new CC("1001-1", "0001", "Mariana");
        Conta cp = new CP("2002-2", "0001", "Lucas");
        Conta pj = new PJ("3003-3", "0001", "Tech Ltda");

        // 2. Operações de depósito e saque
        cp.depositar(200.00);
        cc.depositar(200.00);
        pj.depositar(200.00);
        cp.sacar(150.00);
        cp.sacar(150.00);
        pj.sacar(500.00); // Cobra R$ 500 + R$ 1,50 de taxa

        // 3. Tarifas mensais
        cc.calcularTarifaMensal();
        cp.calcularTarifaMensal();
        pj.calcularTarifaMensal();

        // 4. Exibir saldos finais
        cc.exibirSaldo();
        cp.exibirSaldo();
        pj.exibirSaldo();
    }
