import java.util.Scanner;
import java.util.Optional;

public class completo {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("===== JAVA BÁSICO - PARTE 3 | MÉTODOS PROFISSIONAIS =====");
            for (int i = 1; i <= 15; i++) System.out.println(i + " - Exemplo profissional " + i);
            System.out.println("0 - Sair");
            System.out.print("Escolha um exemplo: ");
            opcao = lerInteiro();
            switch (opcao) {
                case 1: exercicio1(); break;
                case 2: exercicio2(); break;
                case 3: exercicio3(); break;
                case 4: exercicio4(); break;
                case 5: exercicio5(); break;
                case 6: exercicio6(); break;
                case 7: exercicio7(); break;
                case 8: exercicio8(); break;
                case 9: exercicio9(); break;
                case 10: exercicio10(); break;
                case 11: exercicio11(); break;
                case 12: exercicio12(); break;
                case 13: exercicio13(); break;
                case 14: exercicio14(); break;
                case 15: exercicio15(); break;
                case 0: System.out.println("Programa encerrado."); break;
                default: System.out.println("Opção inválida.");
            }
            System.out.println();
        } while (opcao != 0);
    }

    private static int lerInteiro() {
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um número inteiro válido: ");
            scanner.nextLine();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    public static void exercicio1() {
        imprimirStatusSistema();
        imprimirStatusSistema();
        imprimirStatusSistema();
    }

    private static void imprimirStatusSistema() {
        System.out.println("Serviço de pedidos: operacional");
    }

    public static void exercicio2() {
        System.out.print("Informe o nome do responsável: ");
        String nome = scanner.nextLine().trim();
        validarNome(nome);
        System.out.println("Responsável validado: " + nome);
    }

    private static void validarNome(String nome) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome obrigatório.");
    }

    public static void exercicio3() {
        System.out.println("Total do pedido: R$ " + calcularTotal(3, 49.90));
    }

    private static double calcularTotal(int quantidade, double precoUnitario) {
        if (quantidade < 0 || precoUnitario < 0) throw new IllegalArgumentException("Dados inválidos.");
        return quantidade * precoUnitario;
    }

    public static void exercicio4() {
        System.out.println("Total com frete: R$ " + calcularTotalComFrete(149.90, 15.0));
    }

    private static double calcularTotalComFrete(double subtotal, double frete) {
        if (subtotal < 0 || frete < 0) throw new IllegalArgumentException("Valores inválidos.");
        return subtotal + frete;
    }

    public static void exercicio5() {
        System.out.println("Desconto aplicado: R$ " + calcularDesconto(500.0, 10));
    }

    private static double calcularDesconto(double valor, double percentual) {
        if (valor < 0 || percentual < 0 || percentual > 100) throw new IllegalArgumentException("Desconto inválido.");
        return valor * percentual / 100.0;
    }

    public static void exercicio6() {
        int[] quantidades = {10, 15, 8, 20};
        atualizarPrimeiroEstoque(quantidades, 5);
        for (int quantidade : quantidades) System.out.println(quantidade);
    }

    private static void atualizarPrimeiroEstoque(int[] estoque, int entrada) {
        if (estoque == null || estoque.length == 0 || entrada < 0) throw new IllegalArgumentException("Estoque inválido.");
        estoque[0] += entrada;
    }

    public static void exercicio7() {
        System.out.println("Código gerado: " + gerarCodigo("PED", 2026, 125));
    }

    private static String gerarCodigo(String prefixo, int ano, int sequencia) {
        if (prefixo == null || prefixo.isBlank() || ano < 2000 || sequencia < 1) throw new IllegalArgumentException("Dados inválidos.");
        return prefixo + "-" + ano + "-" + String.format("%05d", sequencia);
    }

    public static void exercicio8() {
        System.out.println("Total de itens: " + somarQuantidades(2, 3, 5, 4));
    }

    private static int somarQuantidades(int... quantidades) {
        int total = 0;
        for (int quantidade : quantidades) {
            if (quantidade < 0) throw new IllegalArgumentException("Quantidade negativa.");
            total += quantidade;
        }
        return total;
    }

    public static void exercicio9() {
        System.out.println("Média de vendas: " + calcularMedia(1200, 1500, 1800));
    }

    private static double calcularMedia(double... valores) {
        if (valores.length == 0) return 0;
        double soma = 0;
        for (double valor : valores) soma += valor;
        return soma / valores.length;
    }

    public static void exercicio10() {
        System.out.println("Preço calculado: " + calcularPreco(100, 10));
        System.out.println("Preço calculado: " + calcularPreco(100, 10, 5));
    }

    private static double calcularPreco(double valor, double desconto) {
        return calcularPreco(valor, desconto, 0);
    }

    private static double calcularPreco(double valor, double desconto, double frete) {
        if (valor < 0 || desconto < 0 || desconto > 100 || frete < 0) throw new IllegalArgumentException("Dados inválidos.");
        return valor * (1 - desconto / 100.0) + frete;
    }

    public static void exercicio11() {
        System.out.println("Cliente encontrado: " + buscarCliente(1001).orElse("Não encontrado"));
    }

    private static Optional<String> buscarCliente(int id) {
        if (id == 1001) return Optional.of("Ana Souza");
        return Optional.empty();
    }

    public static void exercicio12() {
        System.out.println("Comissão: " + calcularComissao(2500, 0.05));
    }

    private static double calcularComissao(double vendas, double taxa) {
        if (vendas < 0 || taxa < 0 || taxa > 1) throw new IllegalArgumentException("Parâmetros inválidos.");
        return vendas * taxa;
    }

    public static void exercicio13() {
        System.out.println("Pedido válido: " + validarPedido("PED-100", 250.0));
    }

    private static boolean validarPedido(String codigo, double total) {
        return codigo != null && codigo.matches("PED-\\d{3}") && total > 0;
    }

    public static void exercicio14() {
        System.out.println("Frete: " + calcularFrete(120.0, "SP"));
    }

    private static double calcularFrete(double valor, String estado) {
        if (valor < 0 || estado == null) throw new IllegalArgumentException("Dados inválidos.");
        return estado.equalsIgnoreCase("SP") ? 12.0 : 25.0;
    }

    public static void exercicio15() {
        Pedido pedido = new Pedido("PED-2026-001", 3, 89.90);
        System.out.printf("%s | total R$ %.2f%n", pedido.codigo, pedido.calcularTotal());
    }

    private static class Pedido {
        private final String codigo;
        private final int quantidade;
        private final double precoUnitario;

        private Pedido(String codigo, int quantidade, double precoUnitario) {
            if (codigo == null || quantidade < 1 || precoUnitario < 0) throw new IllegalArgumentException("Pedido inválido.");
            this.codigo = codigo;
            this.quantidade = quantidade;
            this.precoUnitario = precoUnitario;
        }

        private double calcularTotal() {
            return quantidade * precoUnitario;
        }
    }
}
