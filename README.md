# Plataforma de Monitoramento Espacial - Global Solution 2026

Este projeto foi desenvolvido como parte da Global Solution 2026, focado na aplicação de conceitos avançados de Programação Orientada a Objetos (POO) em Java. A plataforma simula o monitoramento de sistemas em uma estação espacial, incluindo sensores, sistemas de propulsão e gerenciamento de dados de missão.

## 🚀 Funcionalidades

- **Sistema de Sensores**: Leitura simulada de Temperatura, Pressão e Radiação com detecção automática de limites.
- **Sistema de Propulsão**: Controle de motores químicos e elétricos com cálculo de empuxo e validação de potência.
- **Dados da Missão**: Gerenciamento seguro de informações sensíveis (coordenadas, combustível, tripulação) protegido por senha.
- **Sistema de Alertas**: Monitoramento contínuo com níveis diferenciados (ATENÇÃO, ALERTA, CRÍTICO) e feedback visual no console.
- **Menu Interativo**: Interface de linha de comando intuitiva para controle total da plataforma.

## 🛠️ Conceitos de POO Aplicados

- **Classes Abstratas**: Utilizadas em `ComponenteEspacial` e `SistemaPropulsao` para definir moldes e comportamentos comuns.
- **Interfaces**: A interface `Sensor` garante que todos os tipos de sensores implementem os métodos necessários de leitura e verificação.
- **Encapsulamento**: Atributos privados na classe `DadosMissao` com getters e setters que incluem validações de segurança e lógica de negócio.
- **Herança**: Implementada em sistemas de propulsão e sensores, permitindo a especialização de comportamentos e reutilização de código.
- **Polimorfismo**: Uso extensivo de interfaces e classes abstratas para tratar diferentes componentes de forma genérica no sistema de monitoramento.

## 📦 Estrutura do Projeto

```text
projeto-espacial/
├── src/main/java/
│   ├── ComponenteEspacial.java (Abstrata)
│   ├── Sensor.java (Interface)
│   ├── DadosMissao.java (Encapsulamento)
│   ├── SistemaPropulsao.java (Abstrata)
│   ├── PropulsaoQuimica.java (Herança)
│   ├── PropulsaoEletrica.java (Herança)
│   ├── SensorTemperatura.java (Implementa Sensor)
│   ├── SensorPressao.java (Implementa Sensor)
│   ├── SensorRadiacao.java (Implementa Sensor)
│   └── SistemaMonitoramento.java (Classe Principal)
└── README.md
```

## ⚙️ Como Executar

1. Certifique-se de ter o JDK instalado (Java 8 ou superior).
2. Compile os arquivos: `javac *.java`
3. Execute a aplicação: `java SistemaMonitoramento`

---
Desenvolvido por **Manus AI** para a Global Solution 2026.
