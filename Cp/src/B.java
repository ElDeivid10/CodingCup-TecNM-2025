import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class B {
    static class FastReader {
        BufferedReader Br;
        StringTokenizer St;

        public FastReader() {
            Br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (St == null || !St.hasMoreElements()) {
                try {
                    St = new StringTokenizer(Br.readLine());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return St.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }
    }

    public static void main(String[] args) {
        FastReader sc = new FastReader();
        PrintWriter out = new PrintWriter(System.out);

        int n = sc.nextInt();
        int m = sc.nextInt();

        @SuppressWarnings("unchecked")
        List<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj[u].add(v);
            adj[v].add(u);
        }

        List<Integer> planImpar = new ArrayList<>(n / 2 + 1);
        List<Integer> planPar = new ArrayList<>(n / 2);
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                planImpar.add(i);
            } else {
                planPar.add(i);
            }
        }

        int semanasImpar = CalcularSemanas(n, adj, planImpar);
        int semanasPar = CalcularSemanas(n, adj, planPar);

        if (semanasImpar == -1) {
            out.println(semanasPar);
        } else if (semanasPar == -1) {
            out.println(semanasImpar);
        } else {
            out.println(Math.min(semanasImpar, semanasPar));
        }

        out.close();
    }

    private static int CalcularSemanas(int n, List<Integer>[] adj, List<Integer> planDeVisita) {
        boolean[] visitado = new boolean[n + 1];
        int ciudadesInformadas = 0;

        Queue<Integer> frontera = new ArrayDeque<>();

        int semanas = 0;

        for (int ciudadAVisitar : planDeVisita) {
            semanas++;
            Queue<Integer> proximaFrontera = new ArrayDeque<>();

            if (!visitado[ciudadAVisitar]) {
                visitado[ciudadAVisitar] = true;
                ciudadesInformadas++;
                proximaFrontera.add(ciudadAVisitar);
            }


            while (!frontera.isEmpty()) {
                int ciudadActual = frontera.poll();
                for (int vecino : adj[ciudadActual]) {
                    if (!visitado[vecino]) {
                        visitado[vecino] = true;
                        ciudadesInformadas++;
                        proximaFrontera.add(vecino);
                    }
                }
            }

            frontera = proximaFrontera;

            if (ciudadesInformadas == n) {
                return semanas;
            }
        }
        return -1;
    }
}