package pilaStack;

import java.util.Stack;

public class PEjercicio2 {
    public String invertString (String texto){
        Stack <Character> pila = new Stack<>();
        for(char text : texto.toCharArray()){
            pila.push(text);
        }
        String invertida = "";
        while (!pila.isEmpty()) {
            invertida += pila.pop();
        }
        return invertida;
    }
}
