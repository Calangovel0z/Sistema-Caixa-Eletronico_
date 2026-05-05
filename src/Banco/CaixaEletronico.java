package Banco;

public class CaixaEletronico implements ICaixaEletronico {
    // Define o valor mínimo que deve sobrar no caixa após um saque
    private int cotaMinima = 0;
    
    // Matriz que armazena as cédulas: {Valor da Nota, Quantidade em Estoque}
    // Organizado da maior para a menor para facilitar a lógica de saque
    private final int[][] cedulas = {
        {100, 10}, {50, 20}, {20, 30}, {10, 40}, {5, 50}, {2, 60}
    };

    @Override
    public String pegaRelatorioCedulas() {
        StringBuilder resposta = new StringBuilder();
        // Percorre a matriz e monta uma lista com a quantidade atual de cada nota
        for (int[] c : cedulas) {
            resposta.append("Nota ").append(c[0]).append(": ").append(c[1]).append("\n");
        }
        return resposta.toString();
    }

    @Override
    public String pegaValorTotalDisponivel() {
        int total = 0;
        // Multiplica o valor da nota pela sua quantidade e soma ao total geral
        for (int[] c : cedulas) total += c[0] * c[1];
        return "Total disponivel: R$ " + total;
    }

    @Override
    public String sacar(Integer valor) {
        // Validação inicial: evita valores nulos, zero ou negativos
        if (valor == null || valor <= 0) return "Valor invalido.";

        // Verifica se o saque deixará o caixa com menos dinheiro que a cota mínima definida
        int total = 0;
        for (int[] c : cedulas) total += c[0] * c[1];
        if (total - valor < cotaMinima) return "Caixa abaixo da cota minima.";

        int restante = valor;
        int[] usadas = new int[cedulas.length]; // Array temporário para simular a contagem de notas

        // Lógica Gananciosa (Greedy): Tenta usar o máximo possível das notas maiores primeiro
        for (int i = 0; i < cedulas.length; i++) {
            int nota = cedulas[i][0], qtd = cedulas[i][1];
            // Calcula quantas notas deste valor são necessárias e estão disponíveis
            int usar = Math.min(restante / nota, qtd);
            usadas[i] = usar;
            restante -= usar * nota; // Subtrai o valor "pago" do restante do saque
        }

        // Se após percorrer todas as notas ainda sobrar valor, o saque é impossível com as notas atuais
        if (restante != 0) return "Saque nao realizado por falta de cedulas.";

        // Verifica o limite físico de saída de notas (máximo 30 cédulas por operação)
        int totalCedulas = 0;
        for (int u : usadas) totalCedulas += u;
        if (totalCedulas > 30) return "Saque nao permitido (mais de 30 cedulas).";

        // Se chegou aqui, o saque é válido. Agora atualizamos o estoque real e montamos o recibo
        StringBuilder resposta = new StringBuilder("Saque realizado com sucesso.\n");
        for (int i = 0; i < cedulas.length; i++) {
            if (usadas[i] > 0) {
                cedulas[i][1] -= usadas[i]; // Subtrai as notas do inventário do caixa
                resposta.append("Nota ").append(cedulas[i][0]).append(": ").append(usadas[i]).append("\n");
            }
        }
        return resposta.toString();
    }

    @Override
    public String reposicaoCedulas(Integer cedula, Integer quantidade) {
        // Valida se os dados de entrada são coerentes
        if (cedula == null || quantidade == null || quantidade <= 0) return "Dados invalidos.";
        
        // Procura a cédula correspondente na matriz e adiciona a nova quantidade
        for (int[] c : cedulas) {
            if (c[0] == cedula) {
                c[1] += quantidade;
                return "Reposicao realizada.";
            }
        }
        return "Cedula invalida.";
    }

    @Override
    public String armazenaCotaMinima(Integer minimo) {
        // Define o limite de segurança financeira do caixa
        if (minimo == null || minimo < 0) return "Cota minima invalida.";
        cotaMinima = minimo;
        return "Cota minima definida.";
    }

    public static void main(String[] args) {
        // Ponto de entrada: inicializa a interface gráfica de login
        TelaLogin janela = new TelaLogin();
        janela.setLocationRelativeTo(null); // Centraliza a janela na tela
        janela.setVisible(true);
    }
}