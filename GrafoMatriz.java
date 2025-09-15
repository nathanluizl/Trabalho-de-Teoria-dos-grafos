// Aluno: Nathan Luiz Leite
// Trabalho de Teoria dos Grafos
// Turma: Sistemas de Informação - 4º Semestre
import java.util.*;

public class GrafoMatriz {

    // Método para identificar o tipo do grafo
    public static String tipoDoGrafo(int[][] matriz) {
        int n = matriz.length;
        boolean dirigido = false;
        boolean multigrafo = false;
        boolean simples = true;
        boolean completo = true;
        boolean nulo = true;

        for (int i = 0; i < n; i++) {
            if (matriz[i][i] > 0) {
                simples = false; // laço → não é simples
                if (matriz[i][i] > 1) multigrafo = true;
            }
            for (int j = 0; j < n; j++) {
                if (matriz[i][j] != matriz[j][i]) {
                    dirigido = true; // não é simétrico
                }
                if (i != j && matriz[i][j] > 1) {
                    multigrafo = true;
                }
                if (i != j && matriz[i][j] == 0) {
                    completo = false; // falta aresta
                }
                if (matriz[i][j] > 0) {
                    nulo = false;
                }
            }
        }

        StringBuilder sb = new StringBuilder("O grafo é ");
        sb.append(dirigido ? "dirigido" : "não-dirigido");
        sb.append(", ");
        if (multigrafo) sb.append("multigrafo");
        else if (simples) sb.append("simples");
        sb.append(", ");
        if (completo) sb.append("completo");
        else if (nulo) sb.append("nulo");

        // Verificação se é regular
        int grauRef = grauDoVertice(matriz, 0, dirigido);
        boolean regular = true;
        for (int i = 1; i < n; i++) {
            if (grauDoVertice(matriz, i, dirigido) != grauRef) {
                regular = false;
                break;
            }
        }
        if (regular) sb.append(", regular");

        return sb.toString();
    }

    // Método auxiliar para calcular grau de um vértice
    private static int grauDoVertice(int[][] matriz, int v, boolean dirigido) {
        int grau = 0;
        if (!dirigido) {
            for (int j = 0; j < matriz.length; j++) {
                grau += matriz[v][j];
            }
        } else {
            // grau total = entrada + saída
            for (int j = 0; j < matriz.length; j++) {
                grau += matriz[v][j]; // saída
                grau += matriz[j][v]; // entrada
            }
        }
        return grau;
    }

    // Método para listar as arestas
    public static String arestasDoGrafo(int[][] matriz) {
        int n = matriz.length;
        List<String> arestas = new ArrayList<>();
        boolean dirigido = false;

        // Verifica se é dirigido
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matriz[i][j] != matriz[j][i]) {
                    dirigido = true;
                    break;
                }
            }
        }

        int qtd = 0;
        for (int i = 0; i < n; i++) {
            for (int j = (dirigido ? 0 : i); j < n; j++) {
                for (int k = 0; k < matriz[i][j]; k++) {
                    arestas.add("(" + i + "," + j + ")");
                    qtd++;
                }
            }
        }

        return "O grafo possui " + qtd + " arestas: " + arestas;
    }

    // Método para listar grau de cada vértice e sequência
    public static String grausDoVertice(int[][] matriz) {
        int n = matriz.length;
        boolean dirigido = false;

        // Verifica se é dirigido
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matriz[i][j] != matriz[j][i]) {
                    dirigido = true;
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        int[] graus = new int[n];
        for (int i = 0; i < n; i++) {
            graus[i] = grauDoVertice(matriz, i, dirigido);
            sb.append("Grau do vértice " + i + ": " + graus[i] + "\n");
        }
        sb.append("Sequência de graus: " + Arrays.toString(graus));
        return sb.toString();
    }

    // Método para busca em profundidade (DFS)
    public static String buscaEmProfundidade(int[][] matriz) {
        int n = matriz.length;
        boolean[] visitado = new boolean[n];
        List<Integer> ordem = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (!visitado[i]) {
                dfs(i, matriz, visitado, ordem);
            }
        }

        return "Ordem de exploração (DFS): " + ordem;
    }

    private static void dfs(int v, int[][] matriz, boolean[] visitado, List<Integer> ordem) {
        visitado[v] = true;
        ordem.add(v);
        for (int j = 0; j < matriz.length; j++) {
            if (matriz[v][j] > 0 && !visitado[j]) {
                dfs(j, matriz, visitado, ordem);
            }
        }
    }

    // Exemplo de execução
    public static void main(String[] args) {
        int[][] matriz = {
            {0, 1, 1, 0},
            {1, 0, 1, 1},
            {1, 1, 0, 1},
            {0, 1, 1, 0}
        };

        System.out.println(tipoDoGrafo(matriz));
        System.out.println(arestasDoGrafo(matriz));
        System.out.println(grausDoVertice(matriz));
        System.out.println(buscaEmProfundidade(matriz));
    }
}
