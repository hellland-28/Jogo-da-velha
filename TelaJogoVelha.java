package Jogo;

import javax.swing.*;
import java.awt.*;

public class TelaJogoVelha extends JFrame {

    private JButton[][] botoes = new JButton[3][3];
    private JLabel lblVez;
    private JButton btnNovoJogo;
    private JButton btnSair;

    private char jogadorAtual = 'X';
    private boolean jogoFinalizado = false;

    public TelaJogoVelha() {

        setTitle("Jogo da Velha");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        criarInterface();

        setVisible(true);
    }

    private void criarInterface() {

        setLayout(new BorderLayout());

        // Título
        JLabel titulo = new JLabel("JOGO DA VELHA", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        add(titulo, BorderLayout.NORTH);

        // Tabuleiro
        JPanel painelTabuleiro = new JPanel();
        painelTabuleiro.setLayout(new GridLayout(3, 3));

        inicializarTabuleiro(painelTabuleiro);

        add(painelTabuleiro, BorderLayout.CENTER);

        // Parte inferior
        JPanel painelInferior = new JPanel();
        painelInferior.setLayout(new FlowLayout());

        lblVez = new JLabel("Vez do jogador: X");
        lblVez.setFont(new Font("Arial", Font.BOLD, 16));

        btnNovoJogo = new JButton("Novo Jogo");
        btnSair = new JButton("Sair");

        btnNovoJogo.addActionListener(e -> novoJogo());

        btnSair.addActionListener(e -> System.exit(0));

        painelInferior.add(lblVez);
        painelInferior.add(btnNovoJogo);
        painelInferior.add(btnSair);

        add(painelInferior, BorderLayout.SOUTH);
    }

    public void inicializarTabuleiro(JPanel painelTabuleiro) {

        for (int linha = 0; linha < 3; linha++) {

            for (int coluna = 0; coluna < 3; coluna++) {

                JButton botao = new JButton();

                botao.setFont(new Font("Arial", Font.BOLD, 50));

                final int l = linha;
                final int c = coluna;

                botao.addActionListener(e -> realizarJogada(l, c));

                botoes[linha][coluna] = botao;

                painelTabuleiro.add(botao);
            }
        }
    }

    public void realizarJogada(int linha, int coluna) {

        // Impede jogar depois que o jogo terminou
        if (jogoFinalizado) {
            return;
        }

        // Impede jogar em uma posição ocupada
        if (!botoes[linha][coluna].getText().equals("")) {
            return;
        }

        // Coloca X ou O no botão
        botoes[linha][coluna].setText(String.valueOf(jogadorAtual));

        // Verifica se existe vencedor
        if (verificarVencedor()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Parabéns!\n\nJogador " + jogadorAtual + " venceu!"
            );

            jogoFinalizado = true;
            bloquearTabuleiro();

            return;
        }

        // Verifica empate
        if (verificarEmpate()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Empate!\n\nNenhum jogador venceu."
            );

            jogoFinalizado = true;
            bloquearTabuleiro();

            return;
        }

        // Troca o jogador
        alternarJogador();
    }

    public boolean verificarVencedor() {

        // Verificar linhas
        for (int linha = 0; linha < 3; linha++) {

            if (!botoes[linha][0].getText().equals("")
                    && botoes[linha][0].getText().equals(botoes[linha][1].getText())
                    && botoes[linha][1].getText().equals(botoes[linha][2].getText())) {

                return true;
            }
        }

        // Verificar colunas
        for (int coluna = 0; coluna < 3; coluna++) {

            if (!botoes[0][coluna].getText().equals("")
                    && botoes[0][coluna].getText().equals(botoes[1][coluna].getText())
                    && botoes[1][coluna].getText().equals(botoes[2][coluna].getText())) {

                return true;
            }
        }

        // Diagonal principal
        if (!botoes[0][0].getText().equals("")
                && botoes[0][0].getText().equals(botoes[1][1].getText())
                && botoes[1][1].getText().equals(botoes[2][2].getText())) {

            return true;
        }

        // Diagonal secundária
        if (!botoes[0][2].getText().equals("")
                && botoes[0][2].getText().equals(botoes[1][1].getText())
                && botoes[1][1].getText().equals(botoes[2][0].getText())) {

            return true;
        }

        return false;
    }

    public boolean verificarEmpate() {

        for (int linha = 0; linha < 3; linha++) {

            for (int coluna = 0; coluna < 3; coluna++) {

                if (botoes[linha][coluna].getText().equals("")) {
                    return false;
                }
            }
        }

        return true;
    }

    public void alternarJogador() {

        if (jogadorAtual == 'X') {
            jogadorAtual = 'O';
        } else {
            jogadorAtual = 'X';
        }

        lblVez.setText("Vez do jogador: " + jogadorAtual);
    }

    public void novoJogo() {

        jogadorAtual = 'X';
        jogoFinalizado = false;

        for (int linha = 0; linha < 3; linha++) {

            for (int coluna = 0; coluna < 3; coluna++) {

                botoes[linha][coluna].setText("");
                botoes[linha][coluna].setEnabled(true);
            }
        }

        lblVez.setText("Vez do jogador: X");
    }

    public void bloquearTabuleiro() {

        for (int linha = 0; linha < 3; linha++) {

            for (int coluna = 0; coluna < 3; coluna++) {

                botoes[linha][coluna].setEnabled(false);
            }
        }
    }
}