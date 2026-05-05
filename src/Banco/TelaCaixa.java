package Banco;

import java.awt.Font;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 * Classe responsável pela interface gráfica do Caixa Eletrônico.
 * Estende JFrame para criar a janela principal.
 */
public class TelaCaixa extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    // Instância da lógica de negócio que criamos anteriormente
    private final CaixaEletronico caixaEletronico = new CaixaEletronico();

    // Atributos para controle do saldo do cliente e histórico
    private int saldoInicial;
    private int saldoAtual;
    private final List<Integer> saques = new ArrayList<>(); // Armazena o valor de cada saque feito
    
    // Componentes da Interface Gráfica (Swing)
    private JLabel lblSaldo;
    private JLabel lblTitulo;
    private JLabel lblSaldoTexto;
    private JButton btnSaque;
    private JButton btnRelatorio;
    private JButton btnTotal;
    private JButton btnReposicao;
    private JButton btnCota;
    private JButton btnSair;

    public TelaCaixa() {
        // Inicializa o saldo do cliente com um valor aleatório entre 500 e 5000
        saldoInicial = gerarSaldoInicial();
        saldoAtual = saldoInicial;

        // Configuração dos componentes visuais
        lblTitulo = new JLabel("Banco Master - Caixa");
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 14));
        
        lblSaldoTexto = new JLabel("Saldo da conta:");
        lblSaldo = new JLabel(formatarMoeda(saldoAtual));
        lblSaldo.setFont(new Font("Tahoma", Font.BOLD, 12));
        
        // Configuração dos botões e seus respectivos eventos (ActionListeners)
        btnSaque = new JButton("Efetuar Saque");
        btnSaque.addActionListener(e -> efetuarSaque());
        
        btnRelatorio = new JButton("Relatorio Cedulas");
        btnRelatorio.addActionListener(e -> mostrar(caixaEletronico.pegaRelatorioCedulas()));
        
        btnTotal = new JButton("Valor Total Disponivel");
        btnTotal.addActionListener(e -> mostrar(caixaEletronico.pegaValorTotalDisponivel()));
        
        btnReposicao = new JButton("Reposicao de Cedulas");
        btnReposicao.addActionListener(e -> reposicaoCedulas());
        
        btnCota = new JButton("Definir Cota Minima");
        btnCota.addActionListener(e -> definirCotaMinima());
        
        btnSair = new JButton("Sair");
        btnSair.addActionListener(e -> sairComExtrato());

        // Configurações da Janela (Título, tamanho e fechamento)
        setTitle("Caixa Eletronico - Banco Master");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 280, 370);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(8, 8, 8, 8));
        setContentPane(contentPane);
        
        // Gerenciamento de Layout (Organização dos componentes na tela)
        javax.swing.GroupLayout contentPaneLayout = new javax.swing.GroupLayout(contentPane);
        contentPane.setLayout(contentPaneLayout);
        
        // Define a organização horizontal
        contentPaneLayout.setHorizontalGroup(
            contentPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPaneLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(contentPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 256, Short.MAX_VALUE)
                    .addComponent(lblSaldoTexto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSaldo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSaque, javax.swing.GroupLayout.DEFAULT_SIZE, 256, Short.MAX_VALUE)
                    .addComponent(btnRelatorio, javax.swing.GroupLayout.DEFAULT_SIZE, 256, Short.MAX_VALUE)
                    .addComponent(btnTotal, javax.swing.GroupLayout.DEFAULT_SIZE, 256, Short.MAX_VALUE)
                    .addComponent(btnReposicao, javax.swing.GroupLayout.DEFAULT_SIZE, 256, Short.MAX_VALUE)
                    .addComponent(btnCota, javax.swing.GroupLayout.DEFAULT_SIZE, 256, Short.MAX_VALUE)
                    .addComponent(btnSair, javax.swing.GroupLayout.DEFAULT_SIZE, 256, Short.MAX_VALUE))
                .addContainerGap())
        );
        
        // Define a organização vertical
        contentPaneLayout.setVerticalGroup(
            contentPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPaneLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSaldoTexto)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSaldo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSaque, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnRelatorio, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnReposicao, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCota, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSair, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );
    }

    // Gera um saldo simulado para o cliente
    private int gerarSaldoInicial() {
        return 500 + new Random().nextInt(4501);
    }

    // Formata o número inteiro para String com prefixo R$
    private String formatarMoeda(int valor) {
        return "R$ " + valor;
    }

    // Atualiza o texto do saldo na tela após operações
    private void atualizarSaldo() {
        lblSaldo.setText(formatarMoeda(saldoAtual));
    }

    // Atalho para mostrar mensagens em pop-ups
    private void mostrar(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem);
    }

    // Método auxiliar para ler entrada do usuário e converter para número de forma segura
    private Integer lerInteiro(String mensagem) {
        String entrada = JOptionPane.showInputDialog(this, mensagem);
        if (entrada == null) return null; // Se o usuário clicar em Cancelar
        try {
            return Integer.parseInt(entrada.trim());
        } catch (NumberFormatException e) {
            return null; // Se o usuário digitar letras em vez de números
        }
    }

    /**
     * Lógica do botão de saque: verifica saldo do cliente e chama a lógica do caixa eletrônico.
     */
    private void efetuarSaque() {
        Integer valor = lerInteiro("Digite o valor do saque:");
        if (valor == null || valor <= 0) {
            mostrar("Valor invalido.");
            return;
        }

        // Verifica se o cliente tem saldo na conta bancária antes de tentar tirar do caixa físico
        if (valor > saldoAtual) {
            mostrar("Saldo insuficiente. Saldo atual: " + formatarMoeda(saldoAtual));
            return;
        }

        // Chama o método sacar da classe CaixaEletronico
        String resposta = caixaEletronico.sacar(valor);
        
        // Se a resposta não for sucesso, exibe o erro retornado pela classe lógica
        if (!resposta.startsWith("Saque realizado com sucesso")) {
            mostrar(resposta);
            return;
        }

        // Se deu certo, atualiza os dados locais do cliente
        saldoAtual -= valor;
        saques.add(valor); // Adiciona ao histórico para o extrato final
        atualizarSaldo();
        mostrar(resposta + "\nSaldo atualizado: " + formatarMoeda(saldoAtual));
    }

    // Lê os dados e chama a reposição de notas na lógica do caixa
    private void reposicaoCedulas() {
        Integer cedula = lerInteiro("Cedula (100, 50, 20, 10, 5, 2):");
        Integer quantidade = lerInteiro("Quantidade:");
        if (cedula == null || quantidade == null) {
            mostrar("Valores invalidos para reposicao.");
            return;
        }
        mostrar(caixaEletronico.reposicaoCedulas(cedula, quantidade));
    }

    // Lê o valor e define a cota mínima na lógica do caixa
    private void definirCotaMinima() {
        Integer minimo = lerInteiro("Digite a cota minima:");
        if (minimo == null) {
            mostrar("Valor invalido para cota minima.");
            return;
        }
        mostrar(caixaEletronico.armazenaCotaMinima(minimo));
    }

    /**
     * Gera um extrato detalhado de todos os saques feitos durante a sessão e encerra o programa.
     */
    private void sairComExtrato() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String dataHora = LocalDateTime.now().format(formato);

        StringBuilder extrato = new StringBuilder();
        extrato.append("EXTRATO - BANCO MASTER\n");
        extrato.append(dataHora).append("\n");

        if (saques.isEmpty()) {
            extrato.append("Sem saques\n");
        } else {
            int saldoParcial = saldoInicial;
            // Reconstrói a jornada do saldo para exibir no extrato
            for (int saque : saques) {
                saldoParcial -= saque;
                extrato.append("Saque ").append(formatarMoeda(saque))
                       .append(" | Saldo ").append(formatarMoeda(saldoParcial))
                       .append("\n");
            }
        }

        extrato.append("Final: ").append(formatarMoeda(saldoAtual));

        // Exibe o extrato em uma caixa de diálogo antes de fechar o sistema
        JOptionPane.showMessageDialog(this, extrato.toString(), "Extrato", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }
}