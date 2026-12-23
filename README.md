# 🏦 Centralic Bank

### Seu dinheiro, seu controle.

O **Centralic Bank** é um simulador bancário desenvolvido em **Java**, com execução pelo terminal.

O projeto permite realizar operações financeiras básicas, como depósitos, saques e consultas de saldo, além de oferecer histórico de movimentações, estatísticas bancárias e validações de operações.

## 🎯 Objetivo do projeto

O objetivo do Centralic Bank é consolidar os fundamentos da linguagem Java por meio do desenvolvimento de um simulador bancário executado pelo terminal.

O projeto busca aplicar conceitos de lógica de programação, organização de métodos, validação de entradas e implementação de regras de negócio relacionadas a operações financeiras.

## ⚙️ Funcionalidades

O Centralic Bank oferece as seguintes funcionalidades:

- **Consultar saldo:** permite visualizar o saldo disponível na conta bancária.
- **Realizar depósitos:** adiciona valores ao saldo, respeitando as regras de validação e confirmação.
- **Realizar saques:** permite retirar valores, desde que exista saldo suficiente.
- **Consultar extrato:** apresenta o histórico de movimentações, incluindo tipo, valor e saldo após cada operação.
- **Estatísticas bancárias:** exibe totais depositados e sacados, quantidades de operações e saldo atual.
- **Minha conta:** apresenta informações do titular, número da conta, agência e tipo de conta.
- **Encerrar sistema:** permite finalizar a execução mediante confirmação, apresentando um resumo da conta.

### Recursos adicionais

- Confirmação e cancelamento de depósitos e saques.
- Validação de valores monetários.
- Limite máximo de R$ 10.000,00 por operação.
- Proteção contra saldo negativo.
- Histórico limitado a 100 movimentações.
- Verificação de consistência financeira.
- Verificação de integridade do extrato.
- Tratamento de entradas inválidas.
- Diagnóstico de inconsistências financeiras e registros inválidos no extrato.
- Limpeza automática do terminal ao retornar ao menu principal.
- Pausa entre operações para facilitar a leitura das informações.
- Interface de terminal com identidade visual Midnight Purple.

## 🛠️ Tecnologias utilizadas

- **Java:** linguagem utilizada no desenvolvimento do simulador.
- **Terminal:** interface de interação com o usuário.
- **Scanner:** leitura de dados informados pelo usuário.
- **ANSI Escape Codes:** aplicação de cores e organização visual do terminal.

## 📚 Conceitos praticados

O desenvolvimento do Centralic Bank permitiu aplicar e consolidar os seguintes conhecimentos:

- Variáveis e tipos de dados (`int`, `double`, `boolean` e `String`).
- Constantes com `static final`.
- Operadores aritméticos, relacionais e lógicos.
- Estruturas condicionais (`if`, `else` e `switch`).
- Estruturas de repetição (`for`, `while` e `do-while`).
- Métodos com parâmetros e valores de retorno.
- Arrays para armazenamento de movimentações.
- Manipulação de Strings.
- Entrada e saída de dados com `Scanner`.
- Tratamento de exceções com `try/catch`.
- Validação de entradas utilizando expressões regulares.
- Formatação de valores com `printf()`.
- Organização e reutilização de código.
- Implementação de regras de negócio.

## 🔐 Regras de negócio

O Centralic Bank utiliza regras de negócio para validar operações financeiras e preservar a consistência dos dados.

### Depósitos

- O valor informado deve ser maior que zero.
- O limite máximo por depósito é de R$ 10.000,00.
- O usuário deve confirmar a operação antes da atualização do saldo.
- Depósitos cancelados ou recusados não alteram o saldo nem são registrados no extrato.

### Saques

- O valor informado deve ser maior que zero.
- O limite máximo por saque é de R$ 10.000,00.
- O valor solicitado não pode ultrapassar o saldo disponível.
- O usuário deve confirmar a operação antes da atualização do saldo.
- Saques cancelados ou recusados não alteram o saldo nem são registrados no extrato.

### Histórico bancário

- O extrato possui capacidade máxima de 100 movimentações.
- Cada movimentação registra o tipo da operação, o valor e o saldo após sua realização.
- Operações recusadas ou canceladas não são registradas.
- Novas movimentações são impedidas quando o histórico atinge sua capacidade máxima.

### Validação monetária

- São aceitos valores inteiros ou com até duas casas decimais.
- São permitidos ponto ou vírgula como separador decimal.
- Entradas não numéricas e formatos monetários inválidos são rejeitados.
- Valores não finitos são recusados.
- Valores negativos ou iguais a zero não são permitidos em operações financeiras.

### Consistência financeira

- O saldo inicial da conta é de R$ 0,00.
- O saldo não pode ficar negativo.
- Os totais de depósitos e saques são atualizados após operações confirmadas.
- O sistema verifica a consistência entre o saldo armazenado e os acumuladores financeiros.
- O extrato possui verificações de integridade dos registros.

## 🚀 Como executar

Para executar o Centralic Bank, é necessário ter o **Java Development Kit (JDK)** instalado no computador.

### Pré-requisitos

- Java Development Kit (JDK).
- Terminal ou ambiente de desenvolvimento compatível com Java.
- Suporte a sequências ANSI para a exibição das cores.

### 1. Compilar o programa

No terminal, execute:

```bash
javac Main.java
```

Esse comando compila o código-fonte e gera o arquivo `Main.class`.

### 2. Executar o programa

Após a compilação, execute:

```bash
java Main
```

O sistema apresentará a interface inicial do Centralic Bank e seu menu principal.

### 3. Utilizar o sistema

No menu principal, escolha uma das opções disponíveis:

- `1` - Consultar saldo.
- `2` - Realizar depósito.
- `3` - Realizar saque.
- `4` - Consultar extrato.
- `5` - Estatísticas bancárias.
- `6` - Minha conta.
- `0` - Encerrar sistema.

Após cada operação, pressione **Enter** para retornar ao menu principal.

> **Observação:** as informações são armazenadas apenas durante a execução do programa. Ao encerrar o sistema, o saldo e o histórico de movimentações são perdidos.

## 🖥️ Exemplos de utilização

Ao executar o Centralic Bank, o usuário encontra um menu principal com as operações disponíveis.

Um exemplo de utilização do sistema seria:

1. Realizar um depósito de R$ 500,00.
2. Confirmar a operação.
3. Realizar um saque de R$ 150,00.
4. Confirmar a operação.
5. Consultar o extrato bancário.
6. Verificar o saldo atualizado.

Após essas operações, o resumo do extrato apresentará os seguintes valores:

```text
========== RESUMO DO EXTRATO ==========

Total de movimentacoes: 2
Total depositado: R$ 500,00
Total sacado: R$ 150,00

Saldo atual: R$ 350,00

=======================================
```

O exemplo considera o saldo inicial de R$ 0,00 e duas movimentações confirmadas.

## 📁 Estrutura do projeto

O Centralic Bank utiliza uma estrutura simples, mantendo suas funcionalidades organizadas em métodos dentro da classe principal.

```text
CentralicBank/
│
├── .gitignore
├── Main.java
└── README.md
```

### Descrição dos arquivos

- **Main.java:** contém a lógica do simulador bancário, incluindo menu, operações financeiras, validações, histórico e estatísticas.
- **README.md:** apresenta a documentação do projeto, suas funcionalidades, regras de negócio e instruções de execução.
- **.gitignore:** define quais arquivos gerados ou desnecessários não devem ser incluídos no versionamento.

O projeto foi desenvolvido sem bibliotecas externas, utilizando recursos da linguagem Java e sua biblioteca padrão.

## ⚠️ Limitações do projeto

O Centralic Bank apresenta algumas limitações técnicas decorrentes das escolhas realizadas durante seu desenvolvimento:

- **Armazenamento temporário:** os dados da conta e o histórico de movimentações são mantidos apenas em memória e reiniciados ao encerrar o programa.
- **Precisão monetária:** os valores financeiros são representados pelo tipo `double`, que pode apresentar pequenas imprecisões em cálculos decimais.
- **Conta fictícia:** o sistema utiliza dados predefinidos de uma única conta bancária.
- **Ausência de autenticação:** não existe login, senha ou controle de acesso.
- **Sem persistência de dados:** o projeto não utiliza arquivos ou banco de dados para armazenar informações.
- **Capacidade limitada:** o histórico permite registrar até 100 movimentações por execução.
- **Interface de terminal:** o sistema não possui interface gráfica e depende do suporte a sequências ANSI para apresentar corretamente as cores e a limpeza da tela.

O projeto não foi desenvolvido para realizar operações financeiras reais. Seu objetivo é exclusivamente educacional.

## 🎯 Aprendizados

O desenvolvimento do Centralic Bank proporcionou uma experiência prática na construção de um sistema com regras de negócio, permitindo evoluir a organização do código e a resolução de problemas.

Durante o projeto, foram desenvolvidas habilidades importantes:

- **Planejamento de funcionalidades:** divisão do desenvolvimento em etapas, implementando e testando cada recurso individualmente.
- **Organização do código:** separação de responsabilidades e criação de métodos reutilizáveis.
- **Implementação de regras de negócio:** definição de condições para permitir ou recusar operações financeiras.
- **Validação e consistência:** prevenção de operações inválidas e verificação da integridade dos dados.
- **Testes e depuração:** identificação de problemas, simulação de falhas e validação das correções.
- **Experiência do usuário:** organização das mensagens, confirmações e navegação pelo terminal.
- **Documentação:** descrição das funcionalidades, regras, limitações e instruções de execução.

O projeto reforçou a importância de desenvolver soluções de maneira gradual, compreender o comportamento do programa e validar cada alteração antes de avançar.