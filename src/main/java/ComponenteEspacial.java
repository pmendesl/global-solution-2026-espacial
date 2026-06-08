public abstract class ComponenteEspacial {
    private String id;
    private String nome;
    private String status;
    private double temperatura;

    public ComponenteEspacial(String id, String nome, String status, double temperatura) {
        this.id = id;
        this.nome = nome;
        this.status = status;
        this.temperatura = temperatura;
    }

    public void ligar() {
        this.status = "Ligado";
        System.out.println(nome + " (ID: " + id + ") foi ligado.");
    }

    public void desligar() {
        this.status = "Desligado";
        System.out.println(nome + " (ID: " + id + ") foi desligado.");
    }

    // Método abstrato que as subclasses DEVEM implementar
    public abstract void verificarEstado();

    // Getters
    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getStatus() {
        return status;
    }

    public double getTemperatura() {
        return temperatura;
    }

    // Setters (apenas para status e temperatura, id e nome são imutáveis após criação)
    public void setStatus(String status) {
        this.status = status;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }
}
