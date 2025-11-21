# Jogo de Batalha – Padrões de Projeto

Este projeto implementa um jogo simples de batalha em Java, utilizado para demonstrar a aplicação prática de quatro padrões de projeto clássicos: Factory Method, Strategy, State e Observer.

O jogador escolhe um personagem e enfrenta um inimigo gerado automaticamente. Durante a batalha, ataques, estados e notificações são tratados por diferentes componentes do sistema, cada um representando um padrão de projeto.

---

## Funcionalidades do Jogo

- Escolha de classe do personagem (Guerreiro, Mago ou Arqueiro)
- Inimigos gerados aleatoriamente
- Sistema de ataques variados
- Estados aplicados dinamicamente (Normal, Envenenado, Enraivecido)
- Sistema de notificações para HUD, log e estatísticas
- Exibição do vencedor e resumo da batalha

---

## Como Executar

1. Compile todos os arquivos Java:

```bash
javac *.java
```

2. Execute o programa principal:

```bash
java Main
```

---

## Estrutura do Projeto

```
Main.java
Batalha.java
Personagem.java
Guerreiro.java
Mago.java
Arqueiro.java
PersonagemFactory.java
Ataque.java
AtaqueFisico.java
AtaqueMagico.java
AtaqueCritico.java
Estado.java
EstadoNormal.java
EstadoEnvenenado.java
EstadoEnraivecido.java
Observador.java
LoggerBatalha.java
HUD.java
Estatisticas.java
```

---

## Padrões de Projeto Implementados

### 1. Factory Method – Criação de Personagens  
Arquivo: PersonagemFactory.java  
Permite criar personagens sem expor a lógica de instanciação no código principal.

---

### 2. Strategy – Tipos de Ataque  
Arquivos: Ataque.java, AtaqueFisico.java, AtaqueMagico.java, AtaqueCritico.java  
Define diferentes tipos de ataque que podem ser atribuídos dinamicamente aos personagens.

---

### 3. State – Estados do Personagem  
Arquivos: Estado.java, EstadoNormal.java, EstadoEnvenenado.java, EstadoEnraivecido.java  
Altera o comportamento dos personagens dependendo de seus estados atuais.

---

### 4. Observer – Sistema de Notificação  
Arquivos: Observador.java, LoggerBatalha.java, HUD.java, Estatisticas.java  
Permite que a classe de batalha notifique múltiplos observadores sobre eventos relevantes.

---

## Conclusão

O projeto demonstra como os padrões de projeto facilitam a organização, manutenção e escalabilidade de sistemas, mesmo em aplicações pequenas como um jogo simples de batalha.
