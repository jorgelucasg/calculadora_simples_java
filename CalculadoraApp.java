import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class CalculadoraApp {

    private Calculadora calc = new Calculadora();
    private JTextField display;

    private String operador = "";
    private double numero1 = 0;

    public CalculadoraApp() {
        JFrame frame = new JFrame("Calculadora com Teclado Numérico");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 400);
        frame.setLayout(new BorderLayout(8, 8));

        // ===== Display =====
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 22));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(Color.WHITE);
        frame.add(display, BorderLayout.NORTH);

        // ===== Painel de botões =====
        JPanel painelPrincipal = new JPanel(new GridLayout(1, 2, 8, 8));

        // Painel numérico
        JPanel painelNumerico = new JPanel(new GridLayout(4, 3, 5, 5));
        painelNumerico.setBackground(new Color(245, 245, 245));

        String[] numeros = {
                "7", "8", "9",
                "4", "5", "6",
                "1", "2", "3",
                "0", ".", "C"
        };
        for (String num : numeros) {
            JButton btn = criarBotao(num, new Color(224, 224, 224));
            btn.addActionListener(e -> {
                if (num.equals("C")) {
                    display.setText("");
                } else {
                    display.setText(display.getText() + num);
                }
            });
            painelNumerico.add(btn);
        }

        // Painel operações
        JPanel painelOperacoes = new JPanel(new GridLayout(4, 1, 5, 5));
        painelOperacoes.setBackground(new Color(250, 250, 250));

        JButton btnSoma = criarBotao("+", new Color(100, 181, 246));
        btnSoma.addActionListener(e -> selecionarOperacao("+"));
        JButton btnSub = criarBotao("-", new Color(255, 213, 79));
        btnSub.addActionListener(e -> selecionarOperacao("-"));
        JButton btnMult = criarBotao("×", new Color(129, 199, 132));
        btnMult.addActionListener(e -> selecionarOperacao("×"));
        JButton btnDiv = criarBotao("÷", new Color(239, 154, 154));
        btnDiv.addActionListener(e -> selecionarOperacao("÷"));

        painelOperacoes.add(btnSoma);
        painelOperacoes.add(btnSub);
        painelOperacoes.add(btnMult);
        painelOperacoes.add(btnDiv);

        painelPrincipal.add(painelNumerico);
        painelPrincipal.add(painelOperacoes);

        frame.add(painelPrincipal, BorderLayout.CENTER);

        // Botão igual embaixo
        JButton btnIgual = criarBotao("=", new Color(77, 182, 172));
        btnIgual.setFont(new Font("Arial", Font.BOLD, 24));
        btnIgual.addActionListener(this::calcularResultado);
        frame.add(btnIgual, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton botao = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(cor);
                g.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                super.paintComponent(g);
            }
        };
        botao.setContentAreaFilled(false);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setOpaque(false);
        botao.setFont(new Font("Arial", Font.BOLD, 18));
        botao.setForeground(Color.DARK_GRAY);
        return botao;
    }

    private void selecionarOperacao(String op) {
        try {
            numero1 = Double.parseDouble(display.getText());
            operador = op;
            display.setText("");
        } catch (NumberFormatException e) {
            display.setText("");
        }
    }

    private void calcularResultado(ActionEvent e) {
        try {
            double numero2 = Double.parseDouble(display.getText());
            double resultado = 0;
            switch (operador) {
                case "+":
                    resultado = calc.somar(numero1, numero2);
                    break;
                case "-":
                    resultado = calc.subtrair(numero1, numero2);
                    break;
                case "×":
                    resultado = calc.multiplicar(numero1, numero2);
                    break;
                case "÷":
                    resultado = calc.dividir(numero1, numero2);
                    break;
            }
            display.setText(String.valueOf(resultado));
            operador = "";
        } catch (Exception ex) {
            display.setText("Erro");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CalculadoraApp::new);
    }
}
