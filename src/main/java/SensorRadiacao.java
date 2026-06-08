import java.util.Random;

public class SensorRadiacao extends ComponenteEspacial implements Sensor {
    private double limiteAlerta;
    private Random random;

    public SensorRadiacao(String id, String nome, String status, double temperatura) {
        super(id, nome, status, temperatura);
        this.random = new Random();
    }

    @Override
    public double lerValor() {
        // Simula a leitura de um sensor de radiação com valores aleatórios
        double valorLido = 0.1 + (0.5 * random.nextDouble()); // Ex: 0.1 a 0.6 mSv
        // Usamos a temperatura como um atributo genérico para o valor do sensor neste caso
        setTemperatura(valorLido);
        return valorLido;
    }

    @Override
    public boolean verificarFuncionamento() {
        // Simula a verificação de funcionamento
        return true; // Sempre funcionando para simulação
    }

    @Override
    public String retornarTipo() {
        return "Radiação";
    }

    @Override
    public void definirLimiteAlerta(double limite) {
        this.limiteAlerta = limite;
        System.out.println("Limite de alerta para Radiação definido para: " + limite);
    }

    @Override
    public boolean estaAcimaDoLimite() {
        return getTemperatura() > limiteAlerta;
    }

    @Override
    public double getLimiteAlerta() {
        return limiteAlerta;
    }

    @Override
    public void verificarEstado() {
        System.out.println("Sensor de Radiação (ID: " + getId() + ") - Status: " + getStatus() + ", Radiação: " + String.format("%.2f", getTemperatura()) + " mSv");
        if (estaAcimaDoLimite()) {
            System.out.println("   ALERTA: Radiação acima do limite! Valor: " + String.format("%.2f", getTemperatura()) + " mSv, Limite: " + limiteAlerta + " mSv");
        }
    }
}
