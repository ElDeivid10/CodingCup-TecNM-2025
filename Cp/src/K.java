import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.Collections;

public class K {
    record Pelicula(int año, int puntaje, int directorIdentificador) implements Comparable<Pelicula> {
        @Override
        public int compareTo(Pelicula other) {
            if (this.año != other.año) {
                return Integer.compare(this.año, other.año);
            }
            return Integer.compare(this.puntaje, other.puntaje);
        }
    }
    record Pareja(int longitud, int dirIdentificador) {}

    record ActualizarInfo(int puntaje, Pareja data) {}

    static class SegmentTree {
        static class Node {
            Pareja top1, top2;
            Node() {
                this.top1 = new Pareja(0, -1);
                this.top2 = new Pareja(0, -1);
            }
        }
        private final Node[] tree;
        private final int maxScore = 101;
        public SegmentTree() {
            tree = new Node[4 * maxScore];
            for (int i = 0; i < tree.length; i++) {
                tree[i] = new Node();
            }
        }
        private Node merge(Node left, Node right) {
            Node result = new Node();
            List<Pareja> candidatos = new ArrayList<>(4);
            candidatos.add(left.top1);
            candidatos.add(left.top2);
            candidatos.add(right.top1);
            candidatos.add(right.top2);
            Collections.sort(candidatos, (p1, p2) -> Integer.compare(p2.longitud, p1.longitud));
            if (!candidatos.isEmpty()) {
                result.top1 = candidatos.get(0);
                for (int i = 1; i < candidatos.size(); i++) {
                    if (candidatos.get(i).dirIdentificador != result.top1.dirIdentificador) {
                        result.top2 = candidatos.get(i);
                        break;
                    }
                }
            }
            return result;
        }
        public Node query(int queryScore) {
            if (queryScore <= 0) return new Node();
            return query(1, 0, maxScore - 1, 0, queryScore - 1);
        }
        private Node query(int node, int start, int end, int l, int r) {
            if (r < start || end < l || l > r) {
                return new Node();
            }
            if (l <= start && end <= r) {
                return tree[node];
            }
            int mid = start + (end - start) / 2;
            Node p1 = query(2 * node, start, mid, l, r);
            Node p2 = query(2 * node + 1, mid + 1, end, l, r);
            return merge(p1, p2);
        }
        public void update(int score, Pareja value) {
            update(1, 0, maxScore - 1, score, value);
        }
        private void update(int nodo, int inicio, int finaal, int indice, Pareja valor) {
            if (inicio == finaal) {
                // En la hoja, combinamos el valor existente con el nuevo.
                Node tempNode = new Node();
                tempNode.top1 = valor;
                tree[nodo] = merge(tree[nodo], tempNode);
                return;
            }
            int mid = inicio + (finaal - inicio) / 2;
            if (indice <= mid) {
                update(2 * nodo, inicio, mid, indice, valor);
            } else {
                update(2 * nodo + 1, mid + 1, finaal, indice, valor);
            }
            tree[nodo] = merge(tree[2 * nodo], tree[2 * nodo + 1]);
        }
    }
    public static void main(String[] args) {
        FastReader entrada = new FastReader();
        PrintWriter salida = new PrintWriter(System.out);
        int n = entrada.nextInt();
        if (n == 0) {
            salida.println(0);
            salida.close();
            return;
        }
        Pelicula[] peliculas = new Pelicula[n];
        Map<String, Integer> directorMap = new HashMap<>();
        int directorCounter = 0;
        for (int i = 0; i < n; i++) {
            int year = entrada.nextInt();
            String directorName = entrada.next();
            int score = entrada.nextInt();
            directorMap.putIfAbsent(directorName, directorCounter++);
            peliculas[i] = new Pelicula(year, score, directorMap.get(directorName));
        }
        Arrays.sort(peliculas);
        SegmentTree st = new SegmentTree();
        int maxMarathonLength = 0;
        int i = 0;
        while (i < n) {
            int j = i;
            while (j < n && peliculas[j].año == peliculas[i].año && peliculas[j].puntaje == peliculas[i].puntaje) {
                j++;
            }
            List<ActualizarInfo> batchUpdates = new ArrayList<>();
            for (int k = i; k < j; k++) {
                Pelicula currentMovie = peliculas[k];
                SegmentTree.Node bestPrev = st.query(currentMovie.puntaje);
                int newLen;
                if (bestPrev.top1.dirIdentificador != currentMovie.directorIdentificador) {
                    newLen = 1 + bestPrev.top1.longitud;
                } else {
                    newLen = 1 + bestPrev.top2.longitud;
                }
                batchUpdates.add(new ActualizarInfo(currentMovie.puntaje, new Pareja(newLen, currentMovie.directorIdentificador)));
                maxMarathonLength = Math.max(maxMarathonLength, newLen);
            }
            for (ActualizarInfo update : batchUpdates) {
                st.update(update.puntaje, update.data);
            }
            i = j;
        }
        salida.println(maxMarathonLength);
        salida.close();
    }
    static class FastReader {
        BufferedReader br; StringTokenizer st;
        public FastReader() { br = new BufferedReader(new InputStreamReader(System.in)); }
        String next() {
            while (st == null || !st.hasMoreElements()) {
                try { st = new StringTokenizer(br.readLine()); } catch (IOException e) { e.printStackTrace(); }
            }
            return st.nextToken();
        }
        int nextInt() { return Integer.parseInt(next()); }
    }
}