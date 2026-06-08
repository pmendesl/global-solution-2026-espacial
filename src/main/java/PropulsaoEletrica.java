public class PropulsaoEletrica extends SistemaPropulsao {
    private double eficienciaEnergetica;

    public PropulsaoEletrica(double eficienciaEnergetica) {
        super("Propulsão Elétrica");
        this.eficienciaEnergetica = eficienciaEnergetica;
    }

    @Override
    public void acelerar(int porcentagemPotencia) {
        if (isLigado()) {
            if (porcentagemPotencia >= 0 && porcentagemPotencia <= 100) {
                setPotenciaAtual(porcentagemPotencia);
                System.out.println("Propulsão Elétrica acelerando para " + porcentagemPotencia + "% de potência.");
            } else {
                System.out.println("Erro: Porcentagem de potência inválida (0-100).");
            }
        } else {
            System.out.println("Erro: Motores de Propulsão Elétrica estão desligados.");
        }
    }

    @Override
    public double calcularEmpuxo() {
        // Exemplo de cálculo de empuxo para propulsão elétrica
        return getPotenciaAtual() * eficienciaEnergetica * 5; // Valor de exemplo
    }

    public double getEficienciaEnergetica() {
        return eficienciaEnergetica;
    }

    public void setEficienciaEnergetica(double eficienciaEnergetica) {
        this.eficienciaEnergetica = eficienciaEnergetica;
    }
}
