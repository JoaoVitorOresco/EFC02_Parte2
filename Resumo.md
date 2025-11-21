# RESUMO DE ESTUDO – Padrões de Projeto

Este documento apresenta um resumo técnico dos padrões estudados durante a atividade e uma justificativa detalhada de como cada padrão foi aplicado no projeto "Jogo de Batalha".

---

# 1. Factory Method

## Propósito
Fornecer uma interface para criação de objetos, permitindo que subclasses decidam qual tipo concreto será instanciado.

## Estrutura
Uma classe fábrica centraliza a lógica de criação das classes concretas.

## Aplicação no Projeto
Arquivo: PersonagemFactory.java  
Utilizado para criar personagens como Guerreiro, Mago e Arqueiro sem expor a lógica interna de construção.

## Justificativa
A criação de personagens varia conforme a classe, portanto utilizar Factory Method reduz acoplamento e simplifica a adição de novas classes futuramente.

## Como seria sem o padrão
O programa principal teria vários blocos condicionais instanciando classes diretamente, prejudicando a manutenção.

---

# 2. Strategy

## Propósito
Definir uma família de algoritmos intercambiáveis, permitindo a alteração dinâmica do comportamento sem modificar o cliente.

## Estrutura
Uma interface comum define o método de ataque, enquanto classes concretas implementam comportamentos distintos.

## Aplicação no Projeto
Arquivos: Ataque.java, AtaqueFisico.java, AtaqueMagico.java, AtaqueCritico.java  
Cada personagem possui um tipo de ataque definido por uma estratégia.

## Justificativa
Permite adicionar novos tipos de ataque sem alterar o código dos personagens, além de evitar blocos condicionais.

## Como seria sem o padrão
A lógica de ataque ficaria concentrada dentro das classes de personagem, tornando-as extensas e difíceis de manter.

---

# 3. State

## Propósito
Permitir que um objeto altere seu comportamento quando o seu estado interno muda, substituindo condicionais por classes específicas.

## Estrutura
Uma classe abstrata define o comportamento padrão, enquanto estados concretos implementam ações específicas.

## Aplicação no Projeto
Arquivos: Estado.java, EstadoNormal.java, EstadoEnvenenado.java, EstadoEnraivecido.java  
O personagem pode assumir estados que alteram dano recebido ou causado e efeitos aplicados por turno.

## Justificativa
Evita condicionais espalhadas pelo código e facilita a implementação de novos estados.

## Como seria sem o padrão
Seria necessário verificar o estado atual repetidamente no código do personagem, reduzindo clareza e extensibilidade.

---

# 4. Observer

## Propósito
Definir uma dependência um-para-muitos entre objetos, permitindo que múltiplos observadores sejam notificados automaticamente sobre mudanças.

## Estrutura
Uma lista de observadores é mantida pelo objeto observado, que envia notificações sempre que um evento ocorre.

## Aplicação no Projeto
Arquivos: Observador.java, LoggerBatalha.java, HUD.java, Estatisticas.java  
A classe Batalha notifica automaticamente todos os observadores sobre ataques, mudanças de estado e encerramento da batalha.

## Justificativa
Separa a lógica de batalha da lógica de exibição, registro e estatísticas, reduzindo acoplamento.

## Como seria sem o padrão
A classe Batalha precisaria chamar manualmente cada componente externo, tornando-se rígida e difícil de estender.

---

# Conclusão

A aplicação demonstra os benefícios dos padrões de projeto na prática ao tornar o sistema mais modular, organizado, extensível e fácil de manter. Cada padrão cumpre uma função clara dentro da arquitetura e contribui para uma implementação mais robusta.
