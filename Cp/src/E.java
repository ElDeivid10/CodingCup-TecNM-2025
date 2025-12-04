import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;
public class E {
    public static void main(String[] args) {
        FastReader entrada = new FastReader();
        PrintWriter salida = new PrintWriter(System.out);

        String cadenaDeEntrada;
        while((cadenaDeEntrada = entrada.next()) != null){
            int ultimoIndiceCaracter = cadenaDeEntrada.length() - 1;
            String cadenaPrefija = cadenaDeEntrada.substring(0, ultimoIndiceCaracter);
            char letra = cadenaDeEntrada.charAt(ultimoIndiceCaracter);
            long p = Long.parseLong(cadenaPrefija);
            int valorLetra = letra - 'a';
            long posicion = (p * 26) + valorLetra + 1;
            salida.println(posicion);
            salida.flush();
            break;
        }
        salida.close();
    }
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
    }
}
