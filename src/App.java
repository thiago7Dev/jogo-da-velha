import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.Objects;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class App {
    public static final String RESET = "\u001B[0m";
    public static final String VERMELHO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AZUL = "\u001B[34m";
    public static String dimensãoVencedora = "";
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) throws EntradaInvalidaException {

        boolean continua = true;
        while (continua) {
            String[][] matrizTabuleiro = {{"a00", "a01", "a02"}, {"a10", "a11", "a12"}, {"a20", "a21", "a22"}};
            int rodada = 1;
            telaPrincipal();
            String[] jogador = new String[2];
            try {
                jogador[0] = definirJogador1().toUpperCase();
            } catch (EntradaInvalidaException e) {
                limparConsole();
                delay(500);
                System.out.println(e.getMessage());
                delay(2000);
                limparConsole();
                continue;
            }
            jogador[1] = definirJogador2(jogador[0]).toUpperCase();
            limparConsole();
            delay(1000);
            int quemJoga = startGame(jogador[0], jogador[1]);

            while (true) {
                tabuleiro(matrizTabuleiro);
                delay(200);
                String jogadorDaVez = (quemJoga == 1) ? String.format("%s%s%s", VERMELHO, jogador[quemJoga - 1], RESET) :
                        String.format("%s%s%s", AZUL, jogador[quemJoga - 1], RESET);
                System.out.printf("    Jogador %d [%s], escolha uma posição: a", quemJoga, jogadorDaVez);
                try {
                    String validacao = "0010211220";
                    String inputPosicao = input.nextLine();
                    if (inputPosicao.length() != 2) {
                        throw new EntradaInvalidaException(VERMELHO + "Digite um posição válida!" + RESET);
                    }
                    char[] posicao = inputPosicao.toCharArray();
                    int i = posicao[0] - '0';
                    int j = posicao[1] - '0';
                    if (!validacao.contains(inputPosicao) || !matrizTabuleiro[i][j].equals("a" + inputPosicao)) {
                        throw new EntradaInvalidaException(VERMELHO + "Digite um posição válida!" + RESET);
                    }
                    matrizTabuleiro[i][j] = " " + jogadorDaVez + " ";

                } catch (EntradaInvalidaException e) {
                    limparConsole();
                    delay(500);
                    System.out.println(e.getMessage());
                    delay(2000);
                    limparConsole();
                    continue;
                }
                if (temVencedor(matrizTabuleiro)) {
                    telaVencedor(matrizTabuleiro, quemJoga, jogador);
                    break;
                } else if (rodada == 9) {
                    telaEmpate(matrizTabuleiro);
                    break;
                }
                rodada++;
                quemJoga = (quemJoga == 1) ? 2 : 1;
            }
            continua = telaReinicio();
            limparConsole();
            delay(500);
        }


    }

    private static boolean telaReinicio() {
        limparConsole();
        delay(500);
        System.out.println("++++++++++++++++++++++++");
        System.out.println("1 - NOVA PARTIDA");
        System.out.println("2 - ENCERRAR JOGO");
        System.out.println("++++++++++++++++++++++++");
        System.out.print("ESCOLHA UMA OPÇÃO → ");
        char opcao = input.nextLine().charAt(0);
        return opcao != '2';
    }

    private static void telaEmpate(String[][] a) {
        tabuleiro(a);
        System.out.println("               JOGO EMPATADO!!        ");
        System.out.println("      Pressione ENTER para continuar...");
        input.nextLine();
    }

    private static void telaVencedor(String[][] a, int vencedor, String[] jogador) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (a[i][j].contains("a")) {
                    a[i][j] = "   ";
                }
                if (dimensãoVencedora.equals("linha " + i)) {
                    a[i][j] = VERDE + " " + jogador[vencedor - 1] + " " + RESET;
                } else if (dimensãoVencedora.equals("coluna " + j)) {
                    a[i][j] = VERDE + " " + jogador[vencedor - 1] + " " + RESET;
                } else if (dimensãoVencedora.equals("diagonal 1")) {
                    if (i == j) {
                        a[i][j] = VERDE + " " + jogador[vencedor - 1] + " " + RESET;
                    }
                } else if (dimensãoVencedora.equals("diagonal 2")) {
                    a[2][0] = VERDE + " " + jogador[vencedor - 1] + " " + RESET;
                    a[1][1] = VERDE + " " + jogador[vencedor - 1] + " " + RESET;
                    a[0][2] = VERDE + " " + jogador[vencedor - 1] + " " + RESET;
                }
            }
        }
        tabuleiro(a);
        String corVencedor = (vencedor == 1) ? VERMELHO : AZUL;
        System.out.println("                CONGRATULATIONS!!           ");
        System.out.printf("%sJOGADOR %s [%s]%s É O VENCEDOR DA PARTIDA, na %s!!", corVencedor, vencedor, jogador[vencedor - 1], RESET, dimensãoVencedora);
        System.out.println("\n\nPressione ENTER para continuar...");
        input.nextLine();
    }

    private static boolean temVencedor(String[][] a) {
        for (int i = 0, j = 0; i < 3; i++) {
            if (Objects.equals(a[i][j], a[i][j + 1]) && Objects.equals(a[i][j + 1], a[i][j + 2])) {
                dimensãoVencedora = "linha " + i;
                return true;
            }
        }
        for (int j = 0, i = 0; j < 3; j++) {
            if (Objects.equals(a[i][j], a[i + 1][j]) && Objects.equals(a[i + 1][j], a[i + 2][j])) {
                dimensãoVencedora = "coluna " + j;
                return true;
            }
        }
        if (Objects.equals(a[0][0], a[1][1]) && Objects.equals(a[1][1], a[2][2])) {
            dimensãoVencedora = "diagonal 1";
            return true;
        } else if (Objects.equals(a[2][0], a[1][1]) && Objects.equals(a[1][1], a[0][2])) {
            dimensãoVencedora = "diagonal 2";
            return true;
        }
        return false;

    }

    private static void tabuleiro(String[][] tabuleiro) {
        limparConsole();
        delay(1000);
        System.out.println("                |           |         ");
        System.out.printf("          %s   |    %s    |   %s   ", tabuleiro[0][0], tabuleiro[0][1], tabuleiro[0][2]);
        System.out.println();
        System.out.println("       ─────────┼───────────┼─────────");
        System.out.printf("          %s   |    %s    |   %s   ", tabuleiro[1][0], tabuleiro[1][1], tabuleiro[1][2]);
        System.out.println();
        System.out.println("       ─────────┼───────────┼─────────");
        System.out.printf("          %s   |    %s    |   %s   ", tabuleiro[2][0], tabuleiro[2][1], tabuleiro[2][2]);
        System.out.println();
        System.out.println("                |           |         ");
        System.out.println();
    }

    private static int startGame(String jogador1, String jogador2) {
        System.out.println("JOGADORES DEFINIDOS:");
        System.out.printf("JOGADOR 1 --> %s%s%s", VERMELHO, jogador1, RESET);
        System.out.printf("\nJOGADOR 2 --> %s%s%s", AZUL, jogador2, RESET);
        delay(2000);
        limparConsole();
        System.out.println("SORTEANDO QUEM COMEÇA...");
        System.out.println();
        int sorteio = ThreadLocalRandom.current().nextInt(1, 3);
        delay(1500);
        limparConsole();
        System.out.println("QUEM COMEÇA É O...");
        delay(1000);
        System.out.printf("JOGADOR %d!!!\n", sorteio);
        delay(2000);
        return sorteio;
    }

    private static void delay(int tempo) {

        try {
            Thread.sleep(tempo); // 2000 ms = 2 segundos
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }


    public static void telaPrincipal() {
        System.out.println("++++++++++++++++++++++++++++++++++++++");
        System.out.println("++++++++++++JOGO DA VELHA+++++++++++++");
        System.out.println("++++++++++++++++++++++++++++++++++++++");
        System.out.println();
        System.out.println("===PARA INICIAR DEFINA OS JOGADORES===");
        System.out.println("\n");
    }

    public static String definirJogador1() throws EntradaInvalidaException {

        System.out.print("Defina o simbolo (X ou O) do Jogador 1: ");
        String simbol = input.nextLine();
        if (!simbol.equalsIgnoreCase("x") && !simbol.equalsIgnoreCase("o")) {
            throw new EntradaInvalidaException(VERMELHO + "Símbolo inválido. Digite X ou O!" + RESET);
        }
        return simbol;
    }

    private static String definirJogador2(String jogador1) {
        if (jogador1.equals("X")) {
            return "O";
        }
        return "X";
    }


    public static void limparConsole() {
        try {
            Robot robot = new Robot();

            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_L);
            robot.keyRelease(KeyEvent.VK_L);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            // Exemplo 1: Digitar "Oi"
            // Pressionar e soltar letras (Maiúsculas precisam de SHIFT)
//                robot.keyPress(KeyEvent.VK_SHIFT);
//                robot.keyPress(KeyEvent.VK_O);
//                robot.keyRelease(KeyEvent.VK_O);
//                robot.keyRelease(KeyEvent.VK_SHIFT);
//
//                robot.keyPress(KeyEvent.VK_I);
//                robot.keyRelease(KeyEvent.VK_I);
//
//                // Exemplo 2: Pressionar Enter
//                robot.keyPress(KeyEvent.VK_ENTER);
//                robot.keyRelease(KeyEvent.VK_ENTER);

        } catch (AWTException e) {
            e.printStackTrace();
        }
    }

    public static class EntradaInvalidaException extends Exception {


        public EntradaInvalidaException(String mensagem) {
            super(mensagem);
        }
    }


}
