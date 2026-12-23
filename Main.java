import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    // Identidade visual Centralic Bank - Midnight Purple

    // Cores principais
    static final String GRAFITE = "\u001B[38;2;23;25;35m";
    static final String ROXO = "\u001B[38;2;41;36;58m";
    static final String VIOLETA = "\u001B[38;2;139;114;217m";
    static final String LAVANDA = "\u001B[38;2;196;181;253m";
    static final String BRANCO = "\u001B[38;2;244;243;248m";

    // Cores funcionais
    static final String VERDE = "\u001B[38;2;115;214;165m";
    static final String VERMELHO = "\u001B[38;2;240;120;134m";
    static final String AMARELO = "\u001B[38;2;233;189;112m";

    // Limite maximo por operacao
    static final double LIMITE_OPERACAO = 10000.00;

    // Capacidade maxima do historico bancario
    static final int CAPACIDADE_EXTRATO = 100;

    // Dados da conta bancária
    static double saldo = 0.0;

    // Acumuladores financeiros
    static double totalDepositos = 0.0;
    static double totalSaques = 0.0;

    // Arrays para armazenar o historico bancario
    static String[] tiposOperacoes = new String[CAPACIDADE_EXTRATO];
    static double[] valoresOperacoes = new double[CAPACIDADE_EXTRATO];
    static double[] saldosOperacoes = new double[CAPACIDADE_EXTRATO];

    // Dados do titular da conta
    static String titular = "Thiago";
    static String numeroConta = "000123-4";
    static String agencia = "0001";
    static String tipoConta = "Conta Corrente";

    // Quantidade de operacoes realizadas
    static int quantidadeOperacoes = 0;

    // Reset
    static final String RESET = "\u001B[0m";

    public static void main(String[] args) {

        int opcao;

        do {

            limparTela();

            exibirApresentacao();

            exibirMenu();

            System.out.print(LAVANDA + "Escolha uma opcao: " + RESET);
            opcao = lerNumero();

            switch (opcao) {

                case 1:
                    consultarSaldo();
                    break;

                case 2:
                    realizarDeposito();
                    break;
                
                case 3:
                    realizarSaque();
                    break;

                case 4:
                    consultarExtrato();
                    break;

                case 5:
                    exibirEstatisticas();
                    break;

                case 6:
                    exibirDadosConta();
                    break;

                case 0:
                    if (!confirmarEncerramento()) {
                        opcao = -1;
                    }
                    break;

                default:
                    System.out.println();
                    System.out.println(VERMELHO + "Opcao invalida! Tente novamente." + RESET);

            }

            // Aguarda antes de retornar ao menu
            if (opcao != 0) {

                aguardarEnter();

            }

        } while (opcao != 0);

        scanner.close();

    }
    
    // Exibe a apresentacao do Centralic Bank
    public static void exibirApresentacao() {

        System.out.println();

        System.out.println(VIOLETA + "  _____ _____ _   _ _____ ____      _    _     ___ ____  " + RESET);
        System.out.println(LAVANDA + " / ____| ____| \\ | |_   _|  _ \\    / \\  | |   |_ _/ ___| " + RESET);
        System.out.println(LAVANDA + "| |    |  _| |  \\| | | | | |_) |  / _ \\ | |    | | |     " + RESET);
        System.out.println(LAVANDA + "| |____| |___| |\\  | | | |  _ <  / ___ \\| |___ | | |___  " + RESET);
        System.out.println(VIOLETA + " \\_____|_____|_| \\_| |_| |_| \\_\\/_/   \\_\\_____|___\\____| " + RESET);

        System.out.println();

        System.out.println(VIOLETA + "                      B A N K I N G" + RESET);

        System.out.println();

        System.out.println(LAVANDA + "                Seu dinheiro, seu controle." + RESET);

        System.out.println();

    }

    // Exibe o menu principal
    public static void exibirMenu() {

        System.out.println();

        System.out.println(VIOLETA + "========================================================" + RESET);
        System.out.println(LAVANDA + "                    CENTRALIC BANK" + RESET);
        System.out.println(VIOLETA + "========================================================" + RESET);

        System.out.println();

        System.out.println(LAVANDA + "                     MENU PRINCIPAL" + RESET);

        System.out.println();

        System.out.println(BRANCO + "       1 - Consultar saldo" + RESET);
        System.out.println(BRANCO + "       2 - Realizar deposito" + RESET);
        System.out.println(BRANCO + "       3 - Realizar saque" + RESET);
        System.out.println(BRANCO + "       4 - Consultar extrato" + RESET);
        System.out.println(BRANCO + "       5 - Estatisticas bancarias" + RESET);
        System.out.println(BRANCO + "       6 - Minha conta" + RESET);

        System.out.println();

        System.out.println(VERMELHO + "       0 - Encerrar sistema" + RESET);

        System.out.println();

        System.out.println(VIOLETA + "========================================================" + RESET);

    }

    // Exibe o saldo atual da conta
    public static void consultarSaldo() {

        System.out.println();
        System.out.println(VIOLETA + "========== CONSULTAR SALDO ==========" + RESET);

        System.out.println();

        System.out.printf(
            LAVANDA + "Saldo atual: R$ %.2f%n" + RESET,
            saldo
        );

        System.out.println();
        System.out.println(VIOLETA + "=====================================" + RESET);

    }

    // Realiza um deposito na conta
    public static void realizarDeposito() {

        System.out.println();
        System.out.println(VIOLETA + "========== REALIZAR DEPOSITO ==========" + RESET);

        System.out.println();

        System.out.print(LAVANDA + "Digite o valor do deposito: R$ " + RESET);
        double valor = lerValor();

        // Verifica se o valor do deposito e positivo
        if (!validarValorPositivo(valor)) {

            return;

        }

        // Verifica o limite financeiro da operacao
        if (!validarLimiteOperacao(valor)) {

            return;

        }

        // Verifica se existe espaco no extrato
        if (!verificarCapacidadeExtrato()) {

            return;

        }

        // Solicita a confirmacao do deposito
        if (!confirmarOperacao("Deposito", valor)) {

            System.out.println();
            System.out.println(AMARELO + "Deposito cancelado." + RESET);
            return;

        }

        // Armazena o saldo anterior
        double saldoAnterior = saldo;

        // Atualiza o saldo
        saldo += valor;

        // Acumula os depósitos confirmados
        totalDepositos += valor;

        // Registra a operacao
        registrarOperacao("Deposito", valor);

        // Exibe a confirmacao
        System.out.println();
        System.out.println(VERDE + "DEPOSITO REALIZADO COM SUCESSO!" + RESET);

        // Verifica a consistencia financeira
        verificarConsistenciaFinanceira();

        System.out.println();

        System.out.println(LAVANDA + "========== RESUMO DA OPERACAO ==========" + RESET);

        System.out.printf(BRANCO + "Valor depositado: R$ %.2f%n" + RESET, valor);

        System.out.printf(BRANCO + "Saldo anterior: R$ %.2f%n" + RESET, saldoAnterior);

        System.out.printf(VERDE + "Novo saldo: R$ %.2f%n" + RESET, saldo);

        System.out.println();
        System.out.println(VIOLETA + "========================================" + RESET);

    }

    // Realiza um saque na conta
    public static void realizarSaque() {

        System.out.println();
        System.out.println(VIOLETA + "========== REALIZAR SAQUE ==========" + RESET);

        System.out.println();

        System.out.print(LAVANDA + "Digite o valor do saque: R$ " + RESET);
        double valor = lerValor();

        // Verifica se o valor do saque e positivo
        if (!validarValorPositivo(valor)) {

            return;

        }

        // Verifica o limite financeiro da operacao
        if (!validarLimiteOperacao(valor)) {

            return;

        }

        // Verifica se existe saldo suficiente para o saque
        if (!validarSaldoDisponivel(valor)) {

            return;

        }

        // Verifica se existe espaco no extrato
        if (!verificarCapacidadeExtrato()) {

            return;

        }

        // Solicita a confirmacao do saque
        if (!confirmarOperacao("Saque", valor)) {

            System.out.println();
            System.out.println(AMARELO + "Saque cancelado." + RESET);
            return;

        }

        // Armazena o saldo anterior
        double saldoAnterior = saldo;

        // Atualiza o saldo
        saldo -= valor;

        // Acumula os saques confirmados
        totalSaques += valor;

        // Registra a operacao
        registrarOperacao("Saque", valor);

        // Exibe a confirmacao
        System.out.println();
        System.out.println(VERDE + "SAQUE REALIZADO COM SUCESSO!" + RESET);

        // Verifica a consistencia financeira
        verificarConsistenciaFinanceira();

        System.out.println();

        System.out.println(LAVANDA + "========== RESUMO DA OPERACAO ==========" + RESET);

        System.out.printf(BRANCO + "Valor sacado: R$ %.2f%n" + RESET, valor);

        System.out.printf(BRANCO + "Saldo anterior: R$ %.2f%n" + RESET, saldoAnterior);

        System.out.printf(VERDE + "Novo saldo: R$ %.2f%n" + RESET, saldo);

        System.out.println();
        System.out.println(VIOLETA + "========================================" + RESET);

    }

    // Registra uma operacao no historico bancario
    public static void registrarOperacao(String tipo, double valor) {

        if (quantidadeOperacoes >= tiposOperacoes.length) {

            System.out.println(AMARELO + "Limite de operacoes atingido!" + RESET);
            return;

        }

        tiposOperacoes[quantidadeOperacoes] = tipo;
        valoresOperacoes[quantidadeOperacoes] = valor;
        saldosOperacoes[quantidadeOperacoes] = saldo;

        quantidadeOperacoes++;

    }

    // Exibe o historico de movimentacoes da conta
    public static void consultarExtrato() {

        System.out.println();
        System.out.println(VIOLETA + "========== EXTRATO BANCARIO ==========" + RESET);

        System.out.println();

        // Verifica a integridade do historico bancario
        verificarIntegridadeExtrato();

        if (quantidadeOperacoes == 0) {

            System.out.println(AMARELO + "Nenhuma movimentacao registrada." + RESET);

            System.out.println();
            System.out.println(VIOLETA + "======================================" + RESET);

            return;

        }

        for (int i = 0; i < quantidadeOperacoes; i++) {

            System.out.printf(
                LAVANDA + "MOVIMENTACAO Nº %03d%n" + RESET,
                i + 1
            );

            System.out.println(
                BRANCO + "Operacao: " + tiposOperacoes[i] + RESET
            );

            if (tiposOperacoes[i].equals("Deposito")) {

                System.out.printf(
                    VERDE + "Valor: + R$ %.2f%n" + RESET,
                    valoresOperacoes[i]
                );

            } else if (tiposOperacoes[i].equals("Saque")) {

                System.out.printf(
                    VERMELHO + "Valor: - R$ %.2f%n" + RESET,
                    valoresOperacoes[i]
                );

            }

            System.out.printf(
                VERDE + "Saldo apos operacao: R$ %.2f%n" + RESET,
                saldosOperacoes[i]
            );

            System.out.println(
                VIOLETA + "--------------------------------------" + RESET
            );

        }

        System.out.println();

        System.out.println(LAVANDA + "========== RESUMO DO EXTRATO ==========" + RESET);

        System.out.println();

        System.out.println(BRANCO + "Total de movimentacoes: " + quantidadeOperacoes + RESET);

        System.out.printf(
            VERDE + "Total depositado: R$ %.2f%n" + RESET,
            totalDepositos
        );

        System.out.printf(
            VERMELHO + "Total sacado: R$ %.2f%n" + RESET,
            totalSaques
        );

        System.out.println();

        System.out.printf(
            VERDE + "Saldo atual: R$ %.2f%n" + RESET,
            saldo
        );

        System.out.println();
        System.out.println(VIOLETA + "=======================================" + RESET);

    }

    // Verifica a consistencia dos valores financeiros
    public static void verificarConsistenciaFinanceira() {

        double saldoEsperado = totalDepositos - totalSaques;

        double diferenca = Math.abs(saldo - saldoEsperado);

        if (diferenca < 0.001) {

            System.out.println();
            System.out.println(VERDE + "Consistencia financeira verificada!" + RESET);

        } else {

            System.out.println();
            System.out.println(VERMELHO + "Inconsistencia financeira detectada!" + RESET);

            System.out.println();

            System.out.printf(
                BRANCO + "Saldo armazenado: R$ %.2f%n" + RESET,
                saldo
            );

            System.out.printf(
                AMARELO + "Saldo esperado: R$ %.2f%n" + RESET,
                saldoEsperado
            );

            System.out.printf(
                VERMELHO + "Diferenca encontrada: R$ %.2f%n" + RESET,
                diferenca
            );

        }

    }

    // Verifica a integridade dos registros do extrato
    public static void verificarIntegridadeExtrato() {

        for (int i = 0; i < quantidadeOperacoes; i++) {

            boolean tipoValido =
                tiposOperacoes[i].equals("Deposito") ||
                tiposOperacoes[i].equals("Saque");

            boolean valorValido = valoresOperacoes[i] > 0;

            boolean saldoValido = saldosOperacoes[i] >= 0;

            if (!tipoValido || !valorValido || !saldoValido) {

                System.out.println();
                System.out.println(VERMELHO + "Inconsistencia encontrada no extrato!" + RESET);

                System.out.printf(
                    AMARELO + "Movimentacao: %03d%n" + RESET,
                    i + 1
                );

                if (!tipoValido) {

                    System.out.println(VERMELHO + "Tipo de operacao invalido." + RESET);

                }

                if (!valorValido) {

                    System.out.println(VERMELHO + "Valor da movimentacao invalido." + RESET);

                }

                if (!saldoValido) {

                    System.out.println(VERMELHO + "Saldo registrado invalido." + RESET);

                }

                return;

            }

        }

        System.out.println(VERDE + "Integridade do extrato verificada!" + RESET);

    }

    // Exibe as estatisticas bancarias
    public static void exibirEstatisticas() {

        int quantidadeDepositos = 0;
        int quantidadeSaques = 0;

        // Percorre o historico para contar as operacoes
        for (int i = 0; i < quantidadeOperacoes; i++) {

            if (tiposOperacoes[i].equals("Deposito")) {

                quantidadeDepositos++;

            } else if (tiposOperacoes[i].equals("Saque")) {

                quantidadeSaques++;

            }

        }

        // Exibe as estatisticas
        System.out.println();
        System.out.println(VIOLETA + "========== ESTATISTICAS BANCARIAS ==========" + RESET);

        System.out.println();

        System.out.printf(VERDE + "Total de depositos: R$ %.2f%n" + RESET, totalDepositos);
        System.out.printf(VERMELHO + "Total de saques: R$ %.2f%n" + RESET, totalSaques);

        System.out.println();

        System.out.println(LAVANDA + "Quantidade de depositos: " + quantidadeDepositos + RESET);
        System.out.println(LAVANDA + "Quantidade de saques: " + quantidadeSaques + RESET);
        System.out.println(LAVANDA + "Total de movimentacoes: " + quantidadeOperacoes + RESET);

        System.out.println();

        System.out.printf(BRANCO + "Saldo atual: R$ %.2f%n" + RESET, saldo);

        System.out.println();
        System.out.println(VIOLETA + "============================================" + RESET);

    }

    // Exibe os dados da conta bancaria
    public static void exibirDadosConta() {

        System.out.println();
        System.out.println(VIOLETA + "========== MINHA CONTA ==========" + RESET);

        System.out.println();

        System.out.println(LAVANDA + "Titular: " + BRANCO + titular + RESET);
        System.out.println(LAVANDA + "Numero da conta: " + BRANCO + numeroConta + RESET);
        System.out.println(LAVANDA + "Agencia: " + BRANCO + agencia + RESET);
        System.out.println(LAVANDA + "Tipo de conta: " + BRANCO + tipoConta + RESET);

        System.out.println();

        System.out.printf(
            VERDE + "Saldo disponivel: R$ %.2f%n" + RESET,
            saldo
        );

        System.out.println();
        System.out.println(VIOLETA + "==================================" + RESET);

    }

    // Exibe a tela de encerramento do sistema
    public static void exibirEncerramento() {

        System.out.println();
        System.out.println(VIOLETA + "========== CENTRALIC BANK ==========" + RESET);

        System.out.println();

        System.out.println(LAVANDA + "         SESSAO ENCERRADA" + RESET);

        System.out.println();

        System.out.println(BRANCO + "Obrigado por utilizar nossos servicos!" + RESET);

        System.out.println();

        System.out.println(LAVANDA + "Titular: " + BRANCO + titular + RESET);

        System.out.println(LAVANDA + "Movimentacoes realizadas: " + BRANCO + quantidadeOperacoes + RESET);

        System.out.printf(
            VERDE + "Saldo final: R$ %.2f%n" + RESET,
            saldo
        );

        System.out.println();

        System.out.println(VIOLETA + "====================================" + RESET);

        System.out.println();

        System.out.println(LAVANDA + "    Seu dinheiro, seu controle." + RESET);

        System.out.println();

    }

    // Confirma o encerramento do sistema
    public static boolean confirmarEncerramento() {

        int confirmacao;

        do {

            System.out.println();
            System.out.println(VIOLETA + "========== ENCERRAR SISTEMA ==========" + RESET);

            System.out.println();
            System.out.println(BRANCO + "Deseja realmente encerrar o sistema?" + RESET);

            System.out.println();
            System.out.println(BRANCO + "1 - Sim, encerrar" + RESET);
            System.out.println(BRANCO + "2 - Nao, voltar ao menu" + RESET);

            System.out.print(LAVANDA + "Escolha uma opcao: " + RESET);

            confirmacao = lerNumero();

            if (confirmacao != 1 && confirmacao != 2) {

                System.out.println();
                System.out.println(VERMELHO + "Opcao invalida! Tente novamente." + RESET);

            }

        } while (confirmacao != 1 && confirmacao != 2);

        if (confirmacao == 1) {

            exibirEncerramento();
            return true;

        } else {

            System.out.println();
            System.out.println(VERDE + "Retornando ao menu principal..." + RESET);
            return false;

        }

    }

    // Confirma uma operacao bancaria
    public static boolean confirmarOperacao(String tipo, double valor) {

        int confirmacao;

        do {

            System.out.println();
            System.out.println(VIOLETA + "========== CONFIRMAR " + tipo.toUpperCase() + " ==========" + RESET);

            System.out.printf(
                LAVANDA + "Valor da operacao: R$ %.2f%n" + RESET,
                valor
            );

            System.out.println();
            System.out.println(BRANCO + "1 - Confirmar operacao" + RESET);
            System.out.println(BRANCO + "2 - Cancelar operacao" + RESET);

            System.out.print(LAVANDA + "Escolha uma opcao: " + RESET);

            confirmacao = lerNumero();

            if (confirmacao != 1 && confirmacao != 2) {

                System.out.println();
                System.out.println(VERMELHO + "Opcao invalida! Tente novamente." + RESET);

            }

        } while (confirmacao != 1 && confirmacao != 2);

        return confirmacao == 1;

    }

    // Verifica se uma operacao respeita o limite financeiro
    public static boolean validarLimiteOperacao(double valor) {

        if (valor > LIMITE_OPERACAO) {

            System.out.println();
            System.out.println(VERMELHO + "Limite de operacao excedido!" + RESET);

            System.out.println();

            System.out.printf(
                BRANCO + "Valor solicitado: R$ %.2f%n" + RESET,
                valor
            );

            System.out.printf(
                AMARELO + "Valor maximo permitido: R$ %.2f%n" + RESET,
                LIMITE_OPERACAO
            );

            return false;

        }

        return true;

    }

    // Verifica se o valor da operacao e positivo
    public static boolean validarValorPositivo(double valor) {

        if (valor <= 0) {

            System.out.println();
            System.out.println(VERMELHO + "Valor invalido! A operacao deve ser maior que zero." + RESET);

            System.out.println();

            System.out.printf(
                BRANCO + "Valor informado: R$ %.2f%n" + RESET,
                valor
            );

            return false;

        }

        return true;

    }

    // Verifica se existe saldo suficiente para o saque
    public static boolean validarSaldoDisponivel(double valor) {

        if (valor > saldo) {

            System.out.println();
            System.out.println(VERMELHO + "Saldo insuficiente para realizar o saque!" + RESET);

            System.out.println();

            System.out.printf(
                BRANCO + "Valor solicitado: R$ %.2f%n" + RESET,
                valor
            );

            System.out.printf(
                AMARELO + "Saldo disponivel: R$ %.2f%n" + RESET,
                saldo
            );

            return false;

        }
        return true;

    }

    // Verifica se o extrato possui espaco para novas operacoes
    public static boolean verificarCapacidadeExtrato() {

        if (quantidadeOperacoes >= tiposOperacoes.length) {

            System.out.println();
            System.out.println(AMARELO + "Limite de operacoes atingido!" + RESET);
            System.out.println(VERMELHO + "Nao e possivel realizar novas movimentacoes." + RESET);

            System.out.println();

            System.out.println(
                BRANCO + "Movimentacoes registradas: " + quantidadeOperacoes + RESET
            );

            System.out.println(
                LAVANDA + "Capacidade maxima do extrato: " + CAPACIDADE_EXTRATO + RESET
            );

            return false;

        }

        return true;

    }

    // Recebe e valida uma entrada numerica
    public static int lerNumero() {

        while (true) {

            String entrada = scanner.nextLine();

            try {

                return Integer.parseInt(entrada);

            } catch (NumberFormatException e) {

                System.out.println();
                System.out.println(VERMELHO + "Entrada invalida!" + RESET);
                System.out.println(AMARELO + "Digite apenas numeros." + RESET);
                System.out.print(LAVANDA + "Tente novamente: " + RESET);

            }

        }

    }

    // Aguarda o usuario pressionar Enter
    public static void aguardarEnter() {

        System.out.println();
        System.out.print(LAVANDA + "Pressione Enter para voltar ao menu..." + RESET);

        scanner.nextLine();

    }

    // Limpa visualmente o terminal
    public static void limparTela() {

        System.out.print("\u001B[H\u001B[2J\u001B[3J");
        System.out.flush();

    }

    // Recebe e valida uma entrada decimal
    public static double lerValor() {

        while (true) {

            String entrada = scanner.nextLine().trim();

            // Verifica o formato monetario
            if (!entrada.matches("-?\\d+([,.]\\d{1,2})?")) {

                System.out.println();
                System.out.println(VERMELHO + "Valor invalido!" + RESET);
                System.out.println(AMARELO + "Digite um valor valido com ate duas casas decimais." + RESET);
                System.out.print(LAVANDA + "Tente novamente: R$ " + RESET);

                continue;

            }

            try {

                // Converte a entrada em um valor decimal
                double valor = Double.parseDouble(
                    entrada.replace(",", ".")
                );

                // Verifica se o valor e finito
                if (!Double.isFinite(valor)) {

                    System.out.println();
                    System.out.println(VERMELHO + "Valor invalido!" + RESET);
                    System.out.println(AMARELO + "Digite um valor numerico valido." + RESET);
                    System.out.print(LAVANDA + "Tente novamente: R$ " + RESET);

                    continue;

                }

                return valor;

            } catch (NumberFormatException e) {

                System.out.println();
                System.out.println(VERMELHO + "Entrada invalida!" + RESET);
                System.out.println(AMARELO + "Digite um valor numerico." + RESET);
                System.out.print(LAVANDA + "Tente novamente: R$ " + RESET);

            }

        }

    }
}   