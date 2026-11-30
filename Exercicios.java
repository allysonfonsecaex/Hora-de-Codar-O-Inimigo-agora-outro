import java.time.Year;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Exercicios {
    private static final Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n=== Exercicios de logica em Java ===");
            System.out.println("1. Baby Steps");
            System.out.println("2. Hello Clarice");
            System.out.println("3. A Bit of Information");
            System.out.println("4. Areas de figuras planas");
            System.out.println("5. Positivo, negativo ou neutro");
            System.out.println("6. Maior de 3 valores");
            System.out.println("7. Soma dos 2 maiores de 3 valores");
            System.out.println("8. Divisao com segundo valor positivo");
            System.out.println("9. Media de 10 valores");
            System.out.println("10. Media de 4 avaliacoes");
            System.out.println("11. Contagem regressiva");
            System.out.println("12. Numeros de 10 a 1");
            System.out.println("13. Media de uma sequencia de inteiros");
            System.out.println("14. Media de 6 notas e aprovacao");
            System.out.println("15. Crescimento de Anacleto e Felisberto");
            System.out.println("16. Percentual de votos");
            System.out.println("17. Custo final de um carro");
            System.out.println("18. Salario de vendedor");
            System.out.println("19. Verificar triangulo");
            System.out.println("20. Recibo de compra");
            System.out.println("21. Verificar aposentadoria");
            System.out.println("22. Sequencias numeradas");
            System.out.println("23. Sequencias repetidas");
            System.out.println("24. Salario com horas extras");
            System.out.println("25. Inverter 12 valores");
            System.out.println("26. 6.1 - Maior de 4 valores");
            System.out.println("27. 7.1 - Soma dos 2 maiores de 5 valores");
            System.out.println("0. Sair");
            opcao = lerInt("Escolha um exercicio: ");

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
                case 16: exercicio16(); break;
                case 17: exercicio17(); break;
                case 18: exercicio18(); break;
                case 19: exercicio19(); break;
                case 20: exercicio20(); break;
                case 21: exercicio21(); break;
                case 22: exercicio22(); break;
                case 23: exercicio23(); break;
                case 24: exercicio24(); break;
                case 25: exercicio25(); break;
                case 26: exercicio6_1(); break;
                case 27: exercicio7_1(); break;
                case 0: System.out.println("Programa encerrado."); break;
                default: System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private static void exercicio1() {
        String Planeta = "Plutao";
        System.out.println(Planeta);
    }

    private static void exercicio2() {
        String nome = lerTexto("Digite seu nome: ");
        System.out.println("Ola, " + nome);
    }

    private static void exercicio3() {
        String nome = lerTexto("Digite seu nome: ");
        int idade = lerInt("Digite sua idade: ");
        System.out.println("Ola, " + nome + ", sua idade e " + idade);
    }

    private static void exercicio4() {
        System.out.println("\nAreas de figuras planas:");
        System.out.println("1. Circulo");
        System.out.println("2. Quadrado");
        System.out.println("3. Retangulo");
        System.out.println("4. Triangulo");
        System.out.println("5. Trapezio");
        System.out.println("6. Losango");
        System.out.println("7. Paralelogramo");
        int figura = lerInt("Escolha uma figura: ");
        double area;

        switch (figura) {
            case 1:
                double raio = lerDouble("Raio: ");
                area = Math.PI * raio * raio;
                break;
            case 2:
                double lado = lerDouble("Lado: ");
                area = lado * lado;
                break;
            case 3:
                double largura = lerDouble("Base: ");
                double alturaRetangulo = lerDouble("Altura: ");
                area = largura * alturaRetangulo;
                break;
            case 4:
                double baseTriangulo = lerDouble("Base: ");
                double alturaTriangulo = lerDouble("Altura: ");
                area = baseTriangulo * alturaTriangulo / 2;
                break;
            case 5:
                double baseMaior = lerDouble("Base maior: ");
                double baseMenor = lerDouble("Base menor: ");
                double alturaTrapezio = lerDouble("Altura: ");
                area = (baseMaior + baseMenor) * alturaTrapezio / 2;
                break;
            case 6:
                double diagonalMaior = lerDouble("Diagonal maior: ");
                double diagonalMenor = lerDouble("Diagonal menor: ");
                area = diagonalMaior * diagonalMenor / 2;
                break;
            case 7:
                double baseParalelogramo = lerDouble("Base: ");
                double alturaParalelogramo = lerDouble("Altura: ");
                area = baseParalelogramo * alturaParalelogramo;
                break;
            default:
                System.out.println("Figura invalida.");
                return;
        }

        System.out.printf("Area: %.2f%n", area);
    }

    private static void exercicio5() {
        double valor = lerDouble("Digite um valor: ");
        if (valor > 0) {
            System.out.println("Positivo");
        } else if (valor < 0) {
            System.out.println("Negativo");
        } else {
            System.out.println("Neutro");
        }
    }

    private static void exercicio6() {
        System.out.println("Maior valor: " + maiorValor(3));
    }

    private static void exercicio6_1() {
        System.out.println("Maior valor: " + maiorValor(4));
    }

    private static void exercicio7() {
        double[] valores = lerValores(3);
        ordenarDecrescente(valores);
        System.out.println("Soma dos 2 maiores: " + (valores[0] + valores[1]));
    }

    private static void exercicio7_1() {
        double[] valores = lerValores(5);
        ordenarDecrescente(valores);
        System.out.println("Soma dos 2 maiores: " + (valores[0] + valores[1]));
    }

    private static void exercicio8() {
        double primeiro = lerDouble("Digite o primeiro valor: ");
        double segundo;
        do {
            segundo = lerDouble("Digite um segundo valor positivo: ");
            if (segundo <= 0) {
                System.out.println("O segundo valor deve ser maior que zero.");
            }
        } while (segundo <= 0);
        System.out.println("Resultado da divisao: " + (primeiro / segundo));
    }

    private static void exercicio9() {
        double[] valores = lerValores(10);
        double soma = 0;
        System.out.print("Valores informados: ");
        for (double valor : valores) {
            System.out.print(valor + " ");
            soma += valor;
        }
        System.out.printf("%nMedia aritmetica: %.2f%n", soma / valores.length);
    }

    private static void exercicio10() {
        double soma = 0;
        for (int i = 1; i <= 4; i++) {
            soma += lerDouble("Nota " + i + ": ");
        }
        double media = soma / 4;
        System.out.printf("Media do semestre: %.2f%n", media);
        if (media >= 6) {
            System.out.println("PARABENS! Voce foi aprovado!");
        }
    }

    private static void exercicio11() {
        for (int i = 30; i >= 0; i--) {
            System.out.println(i);
        }
        System.out.println("EXPLOSAO");
    }

    private static void exercicio12() {
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
    }

    private static void exercicio13() {
        int primeiro = lerInt("Digite o primeiro inteiro (menor): ");
        int segundo = lerInt("Digite o segundo inteiro (maior): ");
        while (segundo < primeiro) {
            System.out.println("O segundo numero deve ser maior ou igual ao primeiro.");
            primeiro = lerInt("Digite o primeiro inteiro (menor): ");
            segundo = lerInt("Digite o segundo inteiro (maior): ");
        }

        long soma = 0;
        long quantidade = (long) segundo - primeiro + 1;
        for (long numero = primeiro; numero <= segundo; numero++) {
            soma += numero;
        }
        System.out.printf("Media dos inteiros no intervalo: %.2f%n", (double) soma / quantidade);
    }

    private static void exercicio14() {
        int aprovados = 0;
        String resposta;
        do {
            double soma = 0;
            for (int i = 1; i <= 6; i++) {
                soma += lerDouble("Nota " + i + ": ");
            }
            double media = soma / 6;
            System.out.printf("Media final: %.2f%n", media);
            if (media >= 6.5) {
                System.out.println("Aluno aprovado.");
                aprovados++;
            } else {
                System.out.println("Aluno nao aprovado.");
            }
            resposta = lerTexto("Calcular a media de outro aluno? Sim/Nao: ");
        } while (resposta.equalsIgnoreCase("S") || resposta.equalsIgnoreCase("Sim"));
        System.out.println("Quantidade de alunos aprovados: " + aprovados);
    }

    private static void exercicio15() {
        double anacleto = 1.50;
        double felisberto = 1.10;
        int anos = 0;
        while (felisberto <= anacleto) {
            anacleto += 0.02;
            felisberto += 0.03;
            anos++;
        }
        System.out.println("Felisberto sera mais alto que Anacleto em " + anos + " anos.");
    }

    private static void exercicio16() {
        int eleitores = lerInt("Numero total de eleitores: ");
        while (eleitores <= 0) {
            System.out.println("O total deve ser maior que zero.");
            eleitores = lerInt("Numero total de eleitores: ");
        }
        int brancos = lerInt("Votos brancos: ");
        int validos = lerInt("Votos validos: ");
        int nulos = lerInt("Votos nulos: ");
        while (brancos < 0 || validos < 0 || nulos < 0
                || (long) brancos + validos + nulos > eleitores) {
            System.out.println("Revise os votos: nao podem ser negativos nem exceder o total de eleitores.");
            brancos = lerInt("Votos brancos: ");
            validos = lerInt("Votos validos: ");
            nulos = lerInt("Votos nulos: ");
        }

        System.out.printf("Brancos: %d (%.2f%%)%n", brancos, brancos * 100.0 / eleitores);
        System.out.printf("Validos: %d (%.2f%%)%n", validos, validos * 100.0 / eleitores);
        System.out.printf("Nulos: %d (%.2f%%)%n", nulos, nulos * 100.0 / eleitores);
    }

    private static void exercicio17() {
        double custoFabrica = lerDouble("Custo de fabrica: R$ ");
        double custoFinal = custoFabrica + custoFabrica * 0.28 + custoFabrica * 0.45;
        System.out.printf("Custo final ao consumidor: R$ %.2f%n", custoFinal);
    }

    private static void exercicio18() {
        int carros = lerInt("Numero de carros vendidos: ");
        double totalVendas = lerDouble("Valor total das vendas: R$ ");
        double comissaoPorCarro = lerDouble("Comissao fixa por carro: R$ ");
        double salarioFixo = 5000.00;
        double comissaoCarros = carros * comissaoPorCarro;
        double percentualVendas = totalVendas * 0.05;
        double salarioFinal = salarioFixo + comissaoCarros + percentualVendas;

        System.out.printf("Salario fixo: R$ %.2f%n", salarioFixo);
        System.out.printf("Comissao por %d carro(s): R$ %.2f%n", carros, comissaoCarros);
        System.out.printf("Comissao de 5%% sobre as vendas: R$ %.2f%n", percentualVendas);
        System.out.printf("Salario final: R$ %.2f%n", salarioFinal);
    }

    private static void exercicio19() {
        double a = lerDouble("Lado A: ");
        double b = lerDouble("Lado B: ");
        double c = lerDouble("Lado C: ");
        if (a > 0 && b > 0 && c > 0 && a < b + c && b < a + c && c < a + b) {
            System.out.println("Os lados formam um triangulo.");
        } else {
            System.out.println("Os lados nao formam um triangulo.");
        }
    }

    private static void exercicio20() {
        String produto = lerTexto("Nome do produto: ");
        int quantidade = lerInt("Quantidade adquirida: ");
        double precoUnitario = lerDouble("Preco unitario: R$ ");
        double valorVenda = quantidade * precoUnitario;
        double percentualDesconto;

        if (quantidade <= 5) {
            percentualDesconto = 0.02;
        } else if (quantidade <= 10) {
            percentualDesconto = 0.03;
        } else {
            percentualDesconto = 0.05;
        }

        double desconto = valorVenda * percentualDesconto;
        double imposto = valorVenda * 0.20;
        double totalPagar = valorVenda - desconto;

        System.out.println("\n========== RECIBO ==========");
        System.out.println("Produto: " + produto);
        System.out.println("Quantidade: " + quantidade);
        System.out.printf("Preco unitario: R$ %.2f%n", precoUnitario);
        System.out.printf("Valor da venda: R$ %.2f%n", valorVenda);
        System.out.printf("Desconto (%.0f%%): R$ %.2f%n", percentualDesconto * 100, desconto);
        System.out.printf("Imposto (20%%): R$ %.2f%n", imposto);
        System.out.printf("Total a pagar: R$ %.2f%n", totalPagar);
        System.out.println("============================");
    }

    private static void exercicio21() {
        int codigo = lerInt("Numero do empregado: ");
        int nascimento = lerInt("Ano de nascimento: ");
        int ingresso = lerInt("Ano de ingresso na empresa: ");
        int anoAtual = Year.now().getValue();
        int idade = anoAtual - nascimento;
        int tempoTrabalho = anoAtual - ingresso;
        boolean requerer = idade >= 65 || tempoTrabalho >= 30
                || (idade >= 60 && tempoTrabalho >= 25);

        System.out.println("Empregado: " + codigo);
        System.out.println("Idade: " + idade);
        System.out.println("Tempo de trabalho: " + tempoTrabalho + " anos");
        System.out.println(requerer ? "Requerer aposentadoria" : "Nao requerer");
    }

    private static void exercicio22() {
        for (int grupo = 1; grupo <= 20; grupo++) {
            System.out.print("(" + grupo + ", ");
            int inicio = (grupo - 1) * 10 + 1;
            for (int numero = inicio; numero < inicio + 10; numero++) {
                System.out.print(numero);
                if (numero < inicio + 9) {
                    System.out.print(" ");
                }
            }
            System.out.println(")");
        }
    }

    private static void exercicio23() {
        for (int grupo = 1; grupo <= 20; grupo++) {
            System.out.print("(" + grupo + ", ");
            for (int numero = 1; numero <= 10; numero++) {
                System.out.print(numero);
                if (numero < 10) {
                    System.out.print(" ");
                }
            }
            System.out.println(")");
        }
    }

    private static void exercicio24() {
        double horasMes = lerDouble("Horas trabalhadas no mes: ");
        double valorHora = lerDouble("Salario por hora: R$ ");
        double horasRegulares = Math.min(horasMes, 160);
        double horasExtras = Math.max(0, horasMes - 160);
        double salario = horasRegulares * valorHora + horasExtras * valorHora * 1.5;

        System.out.printf("Horas regulares: %.2f%n", horasRegulares);
        System.out.printf("Horas extras: %.2f%n", horasExtras);
        System.out.printf("Salario total: R$ %.2f%n", salario);
    }

    private static void exercicio25() {
        List<String> valores = new ArrayList<>();
        for (int i = 1; i <= 12; i++) {
            valores.add(lerTexto("Digite o valor " + i + " (numero ou texto): "));
        }

        List<String> invertidos = new ArrayList<>(valores);
        Collections.reverse(invertidos);
        System.out.println("Ordem invertida: " + String.join(", ", invertidos));

        List<String> numeros = new ArrayList<>();
        List<String> textos = new ArrayList<>();
        for (String valor : valores) {
            if (ehNumero(valor)) {
                numeros.add(valor);
            } else {
                textos.add(valor);
            }
        }
        Collections.reverse(numeros);
        Collections.reverse(textos);
        System.out.println("Separados por tipo: " + String.join(", ", numeros)
                + " - " + String.join(", ", textos));
    }

    private static double[] lerValores(int quantidade) {
        double[] valores = new double[quantidade];
        for (int i = 0; i < quantidade; i++) {
            valores[i] = lerDouble("Digite o " + (i + 1) + "o valor: ");
        }
        return valores;
    }

    private static double maiorValor(int quantidade) {
        double maior = lerDouble("Digite o 1o valor: ");
        for (int i = 2; i <= quantidade; i++) {
            double valor = lerDouble("Digite o " + i + "o valor: ");
            if (valor > maior) {
                maior = valor;
            }
        }
        return maior;
    }

    private static void ordenarDecrescente(double[] valores) {
        for (int i = 0; i < valores.length - 1; i++) {
            for (int j = i + 1; j < valores.length; j++) {
                if (valores[j] > valores[i]) {
                    double temporario = valores[i];
                    valores[i] = valores[j];
                    valores[j] = temporario;
                }
            }
        }
    }

    private static boolean ehNumero(String valor) {
        try {
            Double.parseDouble(valor.replace(',', '.'));
            return true;
        } catch (NumberFormatException erro) {
            return false;
        }
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return entrada.nextLine().trim();
    }

    private static int lerInt(String mensagem) {
        while (true) {
            String valor = lerTexto(mensagem);
            try {
                return Integer.parseInt(valor);
            } catch (NumberFormatException erro) {
                System.out.println("Digite um numero inteiro valido.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            String valor = lerTexto(mensagem).replace(',', '.');
            try {
                return Double.parseDouble(valor);
            } catch (NumberFormatException erro) {
                System.out.println("Digite um numero valido.");
            }
        }
    }
}
