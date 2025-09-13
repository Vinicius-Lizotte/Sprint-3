import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Quantidade de equipes
        System.out.print("Digite a quantidade de equipes: ");
        int qtdEquipes = sc.nextInt();

        int[] numerosEquipes = new int[qtdEquipes];
        int[] pontos = new int[qtdEquipes];
        double[] notasDesign = new double[qtdEquipes];

        // Garantir que o número da equipe é único e entre 10 e 99
        for (int i = 0; i < qtdEquipes; i++) {
            int numeroEquipe;
            boolean repetido;

            do {
                repetido = false;
                System.out.print("Digite o número da equipe " + (i + 1) + " (10 a 99): ");
                numeroEquipe = sc.nextInt();

                if (numeroEquipe < 10 || numeroEquipe > 99) {
                    System.out.println("Número inválido! Deve estar entre 10 e 99.");
                    repetido = true;
                } else {
                    for (int j = 0; j < i; j++) {
                        if (numerosEquipes[j] == numeroEquipe) {
                            System.out.println("Número já utilizado! Escolha outro.");
                            repetido = true;
                            break;
                        }
                    }
                }
            } while (repetido);

            numerosEquipes[i] = numeroEquipe;
        }

        // Quantidade de combates
        System.out.print("Digite a quantidade de combates: ");
        int qtdCombates = sc.nextInt();

        // Coletar resultados e calcular pontos
        for (int i = 0; i < qtdEquipes; i++) {
            System.out.println("\n--- Resultados da Equipe " + numerosEquipes[i] + " ---");
            for (int j = 0; j < qtdCombates; j++) {
                char resultado;
                do {
                    System.out.print("Combate " + (j + 1) + " (V/E/D): ");
                    resultado = sc.next().toUpperCase().charAt(0);
                } while (resultado != 'V' && resultado != 'E' && resultado != 'D');

                if (resultado == 'V') {
                    pontos[i] += 5;
                } else if (resultado == 'E') {
                    pontos[i] += 3;
                }
            }

            // Nota de design
            double nota;
            do {
                System.out.print("Digite a nota de design (0 a 10): ");
                nota = sc.nextDouble();
            } while (nota < 0 || nota > 10);

            notasDesign[i] = nota;
        }

        // Ordenar equipes (bolha)
        for (int i = 0; i < qtdEquipes - 1; i++) {
            for (int j = 0; j < qtdEquipes - 1 - i; j++) {
                boolean troca = false;

                if (pontos[j] < pontos[j + 1]) {
                    troca = true;
                } else if (pontos[j] == pontos[j + 1] && notasDesign[j] < notasDesign[j + 1]) {
                    troca = true;
                }

                if (troca) {
                    // Troca pontos
                    int tempPontos = pontos[j];
                    pontos[j] = pontos[j + 1];
                    pontos[j + 1] = tempPontos;

                    // Troca notas
                    double tempNota = notasDesign[j];
                    notasDesign[j] = notasDesign[j + 1];
                    notasDesign[j + 1] = tempNota;

                    // Troca números
                    int tempNum = numerosEquipes[j];
                    numerosEquipes[j] = numerosEquipes[j + 1];
                    numerosEquipes[j + 1] = tempNum;
                }
            }
        }

        // Exibir ranking
        System.out.println("\n===== RANKING FINAL =====");
        for (int i = 0; i < qtdEquipes; i++) {
            System.out.println((i + 1) + "º lugar - Equipe " + numerosEquipes[i] +
                    " | Pontos: " + pontos[i] +
                    " | Design: " + notasDesign[i]);
        }

        sc.close();
    }
}
