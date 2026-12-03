import java.util.Scanner;

public class completo {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("===== JAVA BÁSICO - PARTE 3: MÉTODOS =====");
            for (int i = 1; i <= 15; i++) System.out.println(i + " - Exercício " + i);
            System.out.println("0 - Sair");
            System.out.print("Escolha um exercício: ");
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
        ola();
        ola();
        ola();
    }

    private static void ola() {
        System.out.println("Olá, Java!");
    }

    public static void exercicio2() {
        mostrarNome("Ana");
        mostrarNome("Bruno");
    }

    private static void mostrarNome(String nome) {
        System.out.println("Nome: " + nome);
    }

    public static void exercicio3() {
        System.out.print("Digite um número: ");
        int numero = lerInteiro();
        System.out.println("Dobro: " + dobro(numero));
    }

    private static int dobro(int numero) {
        return numero * 2;
    }

    public static void exercicio4() {
        System.out.print("Digite um número: ");
        int numero = lerInteiro();
        System.out.println("É positivo? " + ehPositivo(numero));
    }

    private static boolean ehPositivo(int numero) {
        return numero > 0;
    }

    public static void exercicio5() {
        System.out.print("Digite o primeiro número: ");
        int a = lerInteiro();
        System.out.print("Digite o segundo número: ");
        int b = lerInteiro();
        System.out.println("Soma: " + somar(a, b));
    }

    private static int somar(int a, int b) {
        return a + b;
    }

    public static void exercicio6() {
        exibirIdade("Ana", 20);
    }

    private static void exibirIdade(String nome, int idade) {
        System.out.println(nome + " tem " + idade + " anos.");
    }

    public static void exercicio7() {
        System.out.print("Digite um número: ");
        double numero = lerDouble();
        System.out.println("Quadrado: " + quadrado(numero));
    }

    private static double quadrado(double numero) {
        return numero * numero;
    }

    public static void exercicio8() {
        System.out.print("Digite o primeiro número: ");
        int a = lerInteiro();
        System.out.print("Digite o segundo número: ");
        int b = lerInteiro();
        System.out.println("Maior: " + maiorDeDois(a, b));
    }

    private static int maiorDeDois(int a, int b) {
        return Math.max(a, b);
    }

    public static void exercicio9() {
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();
        System.out.println(saudacao(nome));
    }

    private static String saudacao(String nome) {
        return "Olá, " + nome + "! Seja bem-vindo(a).";
    }

    public static void exercicio10() {
        System.out.print("Digite um número: ");
        int numero = lerInteiro();
        System.out.println(parOuImpar(numero));
    }

    private static String parOuImpar(int numero) {
        return numero % 2 == 0 ? "PAR" : "IMPAR";
    }

    public static void exercicio11() {
        System.out.print("Preço do produto: R$ ");
        double preco = lerDouble();
        System.out.print("Quantidade: ");
        int quantidade = lerInteiro();
        double subtotal = calcularSubtotal(preco, quantidade);
        double desconto = calcularDesconto(subtotal);
        System.out.printf("Subtotal: R$ %.2f%nDesconto: R$ %.2f%nTotal: R$ %.2f%n", subtotal, desconto, calcularTotal(subtotal, desconto));
    }

    private static double calcularSubtotal(double preco, int quantidade) {
        return preco * quantidade;
    }

    private static double calcularDesconto(double subtotal) {
        return subtotal * 0.10;
    }

    private static double calcularTotal(double subtotal, double desconto) {
        return subtotal - desconto;
    }

    public static void exercicio12() {
        System.out.print("Digite a primeira nota: ");
        double n1 = lerDouble();
        System.out.print("Digite a segunda nota: ");
        double n2 = lerDouble();
        System.out.print("Digite a terceira nota: ");
        double n3 = lerDouble();
        double media = media(n1, n2, n3);
        System.out.printf("Média: %.2f%nSituação: %s%n", media, situacao(media));
    }

    private static double media(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3.0;
    }

    private static String situacao(double media) {
        return media >= 6.0 ? "Aprovado" : "Reprovado";
    }

    public static void exercicio13() {
        System.out.print("Temperatura em Celsius: ");
        double celsius = lerDouble();
        System.out.printf("Temperatura em Fahrenheit: %.2f °F%n", converterCelsius(celsius));
    }

    private static double converterCelsius(double celsius) {
        return celsius * 9.0 / 5.0 + 32.0;
    }

    public static void exercicio14() {
        System.out.print("Digite sua idade: ");
        int idade = lerInteiro();
        if (podeVotar(idade)) System.out.println("Pode votar.");
        else System.out.println("Não pode votar.");
    }

    private static boolean podeVotar(int idade) {
        return idade >= 16;
    }

    public static void exercicio15() {
        System.out.print("Peso em kg: ");
        double peso = lerDouble();
        System.out.print("Altura em metros: ");
        double altura = lerDouble();
        if (peso <= 0 || altura <= 0) {
            System.out.println("Peso e altura devem ser positivos.");
            return;
        }
        double imc = calcularIMC(peso, altura);
        System.out.printf("IMC: %.2f%nClassificação: %s%n", imc, classificarIMC(imc));
    }

    private static double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }

    private static String classificarIMC(double imc) {
        if (imc < 18.5) return "Baixo peso";
        if (imc < 25.0) return "Peso adequado";
        if (imc < 30.0) return "Sobrepeso";
        return "Obesidade";
    }

    private static double lerDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Digite um número válido: ");
            scanner.nextLine();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }
}
