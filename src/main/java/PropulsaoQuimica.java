public class PropulsaoQuimica extends SistemaPropulsao {
    private double taxaQueimaCombustivel;

    public PropulsaoQuimica(double taxaQueimaCombustivel) {
        super("Propulsão Química");
        this.taxaQueimaCombustivel = taxaQueimaCombustivel;
    }

    @Override
    public void acelerar(int porcentagemPotencia) {
        if (isLigado()) {
            if (porcentagemPotencia >= 0 && porcentagemPotencia <= 100) {
                setPotenciaAtual(porcentagemPotencia);
                System.out.println("Propulsão Química acelerando para " + porcentagemPotencia + "% de potência.");
            } else {
                System.out.println("Erro: Porcentagem de potência inválida (0-100).");
            }
        } else {
            System.out.println("Erro: Motores de Propulsão Química estão desligados.");
        }
    }

    @Override
    public double calcularEmpuxo() {
        // Exemplo de cálculo de empuxo para propulsão química
        return getPotenciaAtual() * taxaQueimaCombustivel * 10; // Valor de exemplo
    }

    public double getTaxaQueimaCombustivel() {
        return taxaQueimaCombustivel;
    }

    public void setTaxaQueimaCombustivel(double taxaQueimaCombustivel) {
        this.taxaQueimaCombustivel = taxaQueimaCombustivel;
    }
}
