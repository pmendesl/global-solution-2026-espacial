public class DadosMissao {
    private String coordenadas;
    private double nivelCombustivel;
    private String senhaAcesso;
    private String trajetoriaMissao;
    private int numeroTripulantes;

    public DadosMissao(String coordenadas, double nivelCombustivel, String senhaAcesso, String trajetoriaMissao, int numeroTripulantes) {
        this.coordenadas = coordenadas;
        this.setNivelCombustivel(nivelCombustivel); // Usa o setter para validação inicial
        this.senhaAcesso = senhaAcesso;
        this.trajetoriaMissao = trajetoriaMissao;
        this.setNumeroTripulantes(numeroTripulantes); // Usa o setter para validação inicial
    }

    // Getters e Setters com validação

    public String getCoordenadas(String senha) {
        if (this.senhaAcesso.equals(senha)) {
            return coordenadas;
        } else {
            System.out.println("Acesso negado: Senha incorreta para coordenadas.");
            return "Acesso negado";
        }
    }

    public void setCoordenadas(String coordenadas, String senha) {
        if (this.senhaAcesso.equals(senha)) {
            this.coordenadas = coordenadas;
            System.out.println("Coordenadas atualizadas com sucesso.");
        } else {
            System.out.println("Acesso negado: Senha incorreta para atualizar coordenadas.");
        }
    }

    public double getNivelCombustivel() {
        return nivelCombustivel;
    }

    public void setNivelCombustivel(double nivelCombustivel) {
        if (nivelCombustivel >= 0 && nivelCombustivel <= 100) {
            this.nivelCombustivel = nivelCombustivel;
            if (this.nivelCombustivel < 20) {
                System.out.println("ALERTA: Nível de combustível abaixo de 20%! Nível atual: " + this.nivelCombustivel + "%");
            }
        } else {
            System.out.println("Erro: Nível de combustível inválido. Deve ser entre 0 e 100.");
        }
    }

    public String getTrajetoriaMissao() {
        return trajetoriaMissao;
    }

    public void setTrajetoriaMissao(String trajetoriaMissao) {
        this.trajetoriaMissao = trajetoriaMissao;
    }

    public int getNumeroTripulantes() {
        return numeroTripulantes;
    }

    public void setNumeroTripulantes(int numeroTripulantes) {
        if (numeroTripulantes >= 0) {
            this.numeroTripulantes = numeroTripulantes;
        } else {
            System.out.println("Erro: Número de tripulantes inválido. Deve ser um valor positivo.");
        }
    }

    // Método para alterar a senha de acesso
    public void alterarSenha(String senhaAntiga, String novaSenha) {
        if (this.senhaAcesso.equals(senhaAntiga)) {
            this.senhaAcesso = novaSenha;
            System.out.println("Senha de acesso alterada com sucesso.");
        } else {
            System.out.println("Erro: Senha antiga incorreta.");
        }
    }

    public void exibirDadosMissao(String senha) {
        if (this.senhaAcesso.equals(senha)) {
            System.out.println("\n--- Dados da Missão ---");
            System.out.println("Coordenadas: " + this.coordenadas);
            System.out.println("Nível de Combustível: " + this.nivelCombustivel + "%");
            System.out.println("Trajetória: " + this.trajetoriaMissao);
            System.out.println("Número de Tripulantes: " + this.numeroTripulantes);
            System.out.println("-----------------------");
        } else {
            System.out.println("Acesso negado: Senha incorreta para exibir dados da missão.");
        }
    }
}
