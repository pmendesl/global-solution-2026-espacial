import java.util.Random;

public class SensorTemperatura extends ComponenteEspacial implements Sensor {
    private double limiteAlerta;
    private Random random;

    public SensorTemperatura(String id, String nome, String status, double temperatura) {
        super(id, nome, status, temperatura);
        this.random = new Random();
    }

    @Override
    public double lerValor() {
        // Simula a leitura de um sensor de temperatura com valores aleatórios
        double valorLido = 20.0 + (10.0 * random.nextDouble()); // Ex: 20.0 a 30.0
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
        return "Temperatura";
    }

    @Override
    public void definirLimiteAlerta(double limite) {
        this.limiteAlerta = limite;
        System.out.println("Limite de alerta para Temperatura definido para: " + limite);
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
        System.out.println("Sensor de Temperatura (ID: " + getId() + ") - Status: " + getStatus() + ", Temperatura: " + String.format("%.2f", getTemperatura()) + "°C");
        if (estaAcimaDoLimite()) {
            System.out.println("   ALERTA: Temperatura acima do limite! Valor: " + String.format("%.2f", getTemperatura()) + "°C, Limite: " + limiteAlerta + "°C");
        }
    }
}
