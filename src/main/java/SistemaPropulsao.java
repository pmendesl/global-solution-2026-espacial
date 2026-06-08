public abstract class SistemaPropulsao {
    private String tipo;
    private boolean ligado;
    private int potenciaAtual;

    public SistemaPropulsao(String tipo) {
        this.tipo = tipo;
        this.ligado = false;
        this.potenciaAtual = 0;
    }

    public void ligarMotores() {
        if (!ligado) {
            ligado = true;
            System.out.println(tipo + " - Motores ligados.");
        } else {
            System.out.println(tipo + " - Motores já estão ligados.");
        }
    }

    public void desligarMotores() {
        if (ligado) {
            ligado = false;
            potenciaAtual = 0;
            System.out.println(tipo + " - Motores desligados.");
        } else {
            System.out.println(tipo + " - Motores já estão desligados.");
        }
    }

    public abstract void acelerar(int porcentagemPotencia);

    public abstract double calcularEmpuxo();

    // Getters
    public String getTipo() {
        return tipo;
    }

    public boolean isLigado() {
        return ligado;
    }

    public int getPotenciaAtual() {
        return potenciaAtual;
    }

    // Setter para potenciaAtual (protegido para uso interno pelas subclasses)
    protected void setPotenciaAtual(int potenciaAtual) {
        this.potenciaAtual = potenciaAtual;
    }
}
