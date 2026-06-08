import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaMonitoramento {
    private List<Sensor> sensores;
    private List<SistemaPropulsao> propulsores;
    private DadosMissao dadosMissao;
    private Scanner scanner;

    public SistemaMonitoramento() {
        sensores = new ArrayList<>();
        propulsores = new ArrayList<>();
        scanner = new Scanner(System.in);
        // Inicializa dados da missão com valores padrão
        dadosMissao = new DadosMissao("0,0,0", 100.0, "senha123", "Órbita Geoestacionária", 3);
    }

    public void adicionarSensor(Sensor sensor) {
        sensores.add(sensor);
    }

    public void adicionarPropulsor(SistemaPropulsao propulsor) {
        propulsores.add(propulsor);
    }

    public void iniciarMonitoramento() {
        int opcao;
        do {
            exibirMenu();
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir a nova linha

            switch (opcao) {
                case 1:
                    verificarSensores();
                    break;
                case 2:
                    controlarPropulsao();
                    break;
                case 3:
                    gerenciarDadosMissao();
                    break;
                case 4:
                    simularAlertas();
                    break;
                case 5:
                    exibirStatusCompleto();
                    break;
                case 0:
                    System.out.println("Saindo do sistema de monitoramento. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
            verificarAlertasAutomaticos(); // Verifica alertas após cada ação
            System.out.println("\n----------------------------------------\n");
        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println("\n--- Menu do Sistema de Monitoramento Espacial ---");
        System.out.println("1. Verificar Sensores");
        System.out.println("2. Controlar Propulsão");
        System.out.println("3. Gerenciar Dados da Missão");
        System.out.println("4. Simular Alertas");
        System.out.println("5. Exibir Status Completo");
        System.out.println("0. Sair");
    }

    private void verificarSensores() {
        System.out.println("\n--- Verificação de Sensores ---");
        if (sensores.isEmpty()) {
            System.out.println("Nenhum sensor cadastrado.");
            return;
        }
        for (Sensor sensor : sensores) {
            System.out.println("Tipo: " + sensor.retornarTipo() + ", Valor: " + String.format("%.2f", sensor.lerValor()) + ", Funcionando: " + sensor.verificarFuncionamento());
            if (sensor.getLimiteAlerta() > 0 && sensor.estaAcimaDoLimite()) {
                emitirAlerta("ALERTA", sensor.retornarTipo() + " acima do limite! Valor: " + String.format("%.2f", sensor.lerValor()) + ", Limite: " + sensor.getLimiteAlerta());
            }
        }
    }

    private void controlarPropulsao() {
        System.out.println("\n--- Controle de Propulsão ---");
        if (propulsores.isEmpty()) {
            System.out.println("Nenhum sistema de propulsão cadastrado.");
            return;
        }

        for (int i = 0; i < propulsores.size(); i++) {
            System.out.println((i + 1) + ". " + propulsores.get(i).getTipo() + " (Status: " + (propulsores.get(i).isLigado() ? "Ligado" : "Desligado") + ", Potência: " + propulsores.get(i).getPotenciaAtual() + "%)");
        }
        System.out.print("Escolha o propulsor para controlar (0 para voltar): ");
        int escolhaPropulsor = scanner.nextInt();
        scanner.nextLine();

        if (escolhaPropulsor == 0) return;

        if (escolhaPropulsor > 0 && escolhaPropulsor <= propulsores.size()) {
            SistemaPropulsao propulsorSelecionado = propulsores.get(escolhaPropulsor - 1);
            System.out.println("\n--- Opções para " + propulsorSelecionado.getTipo() + " ---");
            System.out.println("1. Ligar Motores");
            System.out.println("2. Desligar Motores");
            System.out.println("3. Acelerar");
            System.out.println("4. Calcular Empuxo");
            System.out.print("Escolha uma opção: ");
            int opcaoPropulsor = scanner.nextInt();
            scanner.nextLine();

            switch (opcaoPropulsor) {
                case 1:
                    propulsorSelecionado.ligarMotores();
                    break;
                case 2:
                    propulsorSelecionado.desligarMotores();
                    break;
                case 3:
                    System.out.print("Digite a porcentagem de potência (0-100): ");
                    int potencia = scanner.nextInt();
                    scanner.nextLine();
                    propulsorSelecionado.acelerar(potencia);
                    break;
                case 4:
                    System.out.println("Empuxo gerado: " + String.format("%.2f", propulsorSelecionado.calcularEmpuxo()) + " N");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } else {
            System.out.println("Seleção de propulsor inválida.");
        }
    }

    private void gerenciarDadosMissao() {
        System.out.println("\n--- Gerenciar Dados da Missão ---");
        System.out.print("Digite a senha de acesso: ");
        String senha = scanner.nextLine();

        if (!dadosMissao.getCoordenadas(senha).equals("Acesso negado")) { // Verifica se a senha está correta
            int opcao;
            do {
                System.out.println("\n--- Opções de Dados da Missão ---");
                System.out.println("1. Exibir Dados da Missão");
                System.out.println("2. Atualizar Nível de Combustível");
                System.out.println("3. Atualizar Coordenadas");
                System.out.println("4. Atualizar Trajetória");
                System.out.println("5. Atualizar Número de Tripulantes");
                System.out.println("6. Alterar Senha de Acesso");
                System.out.println("0. Voltar ao Menu Principal");
                System.out.print("Escolha uma opção: ");
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1:
                        dadosMissao.exibirDadosMissao(senha);
                        break;
                    case 2:
                        System.out.print("Novo nível de combustível (0-100): ");
                        double novoCombustivel = scanner.nextDouble();
                        scanner.nextLine();
                        dadosMissao.setNivelCombustivel(novoCombustivel);
                        break;
                    case 3:
                        System.out.print("Novas coordenadas: ");
                        String novasCoordenadas = scanner.nextLine();
                        dadosMissao.setCoordenadas(novasCoordenadas, senha);
                        break;
                    case 4:
                        System.out.print("Nova trajetória: ");
                        String novaTrajetoria = scanner.nextLine();
                        dadosMissao.setTrajetoriaMissao(novaTrajetoria);
                        break;
                    case 5:
                        System.out.print("Novo número de tripulantes: ");
                        int novoNumTripulantes = scanner.nextInt();
                        scanner.nextLine();
                        dadosMissao.setNumeroTripulantes(novoNumTripulantes);
                        break;
                    case 6:
                        System.out.print("Digite a nova senha: ");
                        String novaSenha = scanner.nextLine();
                        dadosMissao.alterarSenha(senha, novaSenha);
                        // Atualiza a senha para as próximas operações nesta sessão
                        senha = novaSenha;
                        break;
                    case 0:
                        System.out.println("Voltando ao menu principal.");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } while (opcao != 0);
        }
    }

    private void simularAlertas() {
        System.out.println("\n--- Simulação de Alertas ---");
        emitirAlerta("ATENÇÃO", "Simulação de alerta de atenção: Pequena anomalia detectada.");
        emitirAlerta("ALERTA", "Simulação de alerta de alerta: Pressão do reator subindo.");
        emitirAlerta("CRÍTICO", "Simulação de alerta crítico: Falha iminente no sistema principal!");
    }

    private void exibirStatusCompleto() {
        System.out.println("\n--- Status Completo do Sistema ---");

        // Sensores
        System.out.println("\n--- Sensores ---");
        if (sensores.isEmpty()) {
            System.out.println("Nenhum sensor cadastrado.");
        } else {
            for (Sensor sensor : sensores) {
                if (sensor instanceof ComponenteEspacial) {
                    ((ComponenteEspacial) sensor).verificarEstado();
                }
            }
        }

        // Propulsão
        System.out.println("\n--- Sistemas de Propulsão ---");
        if (propulsores.isEmpty()) {
            System.out.println("Nenhum sistema de propulsão cadastrado.");
        } else {
            for (SistemaPropulsao propulsor : propulsores) {
                System.out.println("Tipo: " + propulsor.getTipo() + ", Status: " + (propulsor.isLigado() ? "Ligado" : "Desligado") + ", Potência: " + propulsor.getPotenciaAtual() + "%, Empuxo: " + String.format("%.2f", propulsor.calcularEmpuxo()) + " N");
            }
        }

        // Dados da Missão (requer senha para exibir detalhes)
        System.out.println("\n--- Dados da Missão ---");
        System.out.print("Digite a senha para visualizar os dados da missão: ");
        String senha = scanner.nextLine();
        dadosMissao.exibirDadosMissao(senha);
    }

    private void verificarAlertasAutomaticos() {
        // Verifica nível de combustível
        if (dadosMissao.getNivelCombustivel() < 20) {
            emitirAlerta("ALERTA", "Nível de combustível CRÍTICO: " + dadosMissao.getNivelCombustivel() + "%");
        }

        // Verifica sensores
        for (Sensor sensor : sensores) {
            if (sensor.getLimiteAlerta() > 0 && sensor.estaAcimaDoLimite()) {
                emitirAlerta("CRÍTICO", sensor.retornarTipo() + " CRÍTICO: Valor " + String.format("%.2f", sensor.lerValor()) + " acima do limite de " + sensor.getLimiteAlerta());
            }
        }
    }

    private void emitirAlerta(String nivel, String mensagem) {
        String cor = "";
        switch (nivel) {
            case "ATENÇÃO":
                cor = "\u001B[33m"; // Amarelo
                break;
            case "ALERTA":
                cor = "\u001B[31m"; // Vermelho
                break;
            case "CRÍTICO":
                cor = "\u001B[41m\u001B[37m"; // Fundo vermelho, texto branco
                break;
        }
        System.out.println(cor + "[" + nivel + "] " + mensagem + "\u001B[0m"); // Resetar cor
    }

    public static void main(String[] args) {
        SistemaMonitoramento sistema = new SistemaMonitoramento();

        // Adicionando sensores
        SensorTemperatura sensorTemp = new SensorTemperatura("ST001", "Sensor de Temperatura Principal", "Ativo", 25.0);
        sensorTemp.definirLimiteAlerta(28.0);
        sistema.adicionarSensor(sensorTemp);

        SensorPressao sensorPressao = new SensorPressao("SP001", "Sensor de Pressão da Cabine", "Ativo", 100.0);
        sensorPressao.definirLimiteAlerta(105.0);
        sistema.adicionarSensor(sensorPressao);

        SensorRadiacao sensorRadiacao = new SensorRadiacao("SR001", "Sensor de Radiação Externa", "Ativo", 0.2);
        sensorRadiacao.definirLimiteAlerta(0.4);
        sistema.adicionarSensor(sensorRadiacao);

        // Adicionando sistemas de propulsão
        PropulsaoQuimica propQuimica = new PropulsaoQuimica(0.8);
        sistema.adicionarPropulsor(propQuimica);

        PropulsaoEletrica propEletrica = new PropulsaoEletrica(0.95);
        sistema.adicionarPropulsor(propEletrica);

        sistema.iniciarMonitoramento();
    }
}
