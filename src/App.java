import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class App {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String[][] matrizTabuleiro = {{"a00", "a01", "a02"}, {"a10", "a11", "a12"}, {"a20", "a21", "a22"}};
        telaInicial();
        String[] jogador = new String[2];
        jogador[0] = definirJogador1().toUpperCase();
        jogador[1] = definirJogador2(jogador[0]).toUpperCase();
        limparConsole();
        delay(2000);
        int quemJoga = startGame(jogador[0], jogador[1]);
        boolean vencedor = false;

        while (!vencedor) {
            tabuleiro(matrizTabuleiro);
            delay(2000);
            System.out.printf("Jogador %d [%s], escolha uma posição: a", quemJoga, jogador[quemJoga - 1]);
            char[] posicao = input.nextLine().toCharArray();
            int i = posicao[0] - '0';
            int j = posicao[1] - '0';
            matrizTabuleiro[i][j] = String.format(" %s ", jogador[quemJoga - 1]);
            quemJoga = (quemJoga == 1) ? 2 : 1;
            vencedor = temVencedor(matrizTabuleiro);

        }


    }

    private static boolean temVencedor(String[][]a) {
        for (int i = 0, j = 0; i < 3; i++) {
            if (Objects.equals(a[i][j], a[i][j + 1]) && Objects.equals(a[i][j + 1], a[i][j + 2])) {
                return true;
            }
        }
        for (int j = 0, i = 0; j < 3; j++) {
            if (Objects.equals(a[i][j], a[i + 1][j]) && Objects.equals(a[i + 1][j], a[i + 2][j])) {
                return true;
            }
        }
        for (int i = 0, j = 0; i < 3; i++, j++) {
            if (Objects.equals(a[i][j], a[i + 1][j]) && Objects.equals(a[i + 1][j], a[i + 2][j])) {
                return true;
        }
        return false;

    }

    private static void tabuleiro(String[][] tabuleiro) {
        limparConsole();
        delay(2000);
        System.out.println("         |           |         ");
        System.out.printf("   %s   |    %s    |   %s   ", tabuleiro[0][0], tabuleiro[0][1], tabuleiro[0][2]);
        System.out.println();
        System.out.println("─────────┼───────────┼─────────");
        System.out.printf("   %s   |    %s    |   %s   ", tabuleiro[1][0], tabuleiro[1][1], tabuleiro[1][2]);
        System.out.println();
        System.out.println("─────────┼───────────┼─────────");
        System.out.printf("   %s   |    %s    |   %s   ", tabuleiro[2][0], tabuleiro[2][1], tabuleiro[2][2]);
        System.out.println();
        System.out.println("         |           |         ");
        System.out.println();
        delay(500);
    }

    private static int startGame(String jogador1, String jogador2) {
        System.out.println("JOGADORES DEFINIDOS:");
        System.out.printf("JOGADOR 1 --> %s", jogador1);
        System.out.printf("\nJOGADOR 2 --> %s", jogador2);
        delay(3000);
        limparConsole();
        System.out.println("SORTEANDO QUEM COMEÇA...");
        System.out.println();
        int sorteio = ThreadLocalRandom.current().nextInt(1, 3);
        delay(3000);
        limparConsole();
        System.out.println("QUEM COMEÇA É O...");
        delay(2000);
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


    public static void telaInicial() {
        System.out.println("++++++++++++++++++++++++++++++++++++++");
        System.out.println("++++++++++++JOGO DA VELHA+++++++++++++");
        System.out.println("++++++++++++++++++++++++++++++++++++++");
        System.out.println();
        System.out.println("===PARA INICIAR DEFINA OS JOGADORES===");
        System.out.println("\n");
    }

    public static String definirJogador1() {
        System.out.print("Defina o simbolo (X ou O) do Jogador 1: ");
        return input.nextLine();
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


}
