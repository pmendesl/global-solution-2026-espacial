import java.util.Random;

public class SensorPressao extends ComponenteEspacial implements Sensor {
    private double limiteAlerta;
    private Random random;

    public SensorPressao(String id, String nome, String status, double temperatura) {
        super(id, nome, status, temperatura);
        this.random = new Random();
    }

    @Override
    public double lerValor() {
        // Simula a leitura de um sensor de pressão com valores aleatórios
        double valorLido = 90.0 + (20.0 * random.nextDouble()); // Ex: 90.0 a 110.0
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
        return "Pressão";
    }

    @Override
    public void definirLimiteAlerta(double limite) {
        this.limiteAlerta = limite;
        System.out.println("Limite de alerta para Pressão definido para: " + limite);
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
        System.out.println("Sensor de Pressão (ID: " + getId() + ") - Status: " + getStatus() + ", Pressão: " + String.format("%.2f", getTemperatura()) + " kPa");
        if (estaAcimaDoLimite()) {
            System.out.println("   ALERTA: Pressão acima do limite! Valor: " + String.format("%.2f", getTemperatura()) + " kPa, Limite: " + limiteAlerta + " kPa");
        }
    }
}
