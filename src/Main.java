

    public static void main() {
        // 1. Criar instâncias
        Conta cc = new CC("1001-1", "0001", "Mariana", 500.00);
        Conta cp = new CP("2002-2", "0001", "Lucas", 1200.00);
        Conta pj = new PJ("3003-3", "0001", "Tech Ltda", 3000.00);

        // 2. Operações de depósito e saque
        cc.depositar(200.00);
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
