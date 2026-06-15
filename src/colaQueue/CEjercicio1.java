package colaQueue;

import java.util.ArrayDeque;
import java.util.Queue;

public class CEjercicio1 {
    public int contarVocales(String texto){
        String palabra = texto.toLowerCase();
        int numVocales = 0;
        Queue<Character> cola = new ArrayDeque<>();
        for(char text : palabra.toCharArray()){
            cola.offer(text);
        }
        while (!cola.isEmpty()) {
            char letra = cola.poll();
            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u' ){
                numVocales += 1;
            }
        }
        return numVocales;
    }

}
