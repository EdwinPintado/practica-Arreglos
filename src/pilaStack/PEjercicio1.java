package pilaStack;

import java.util.Stack;

public class PEjercicio1 {

    public boolean parentesisBalanceados(String texto) {
        Stack <Character> pila = new Stack<>(); 
        for ( char text : texto.toCharArray()){
            if (text == '('){
                pila.push(text);
            } else{
                if (text == ')'){
                    if(pila.isEmpty()){
                        return false;
                    }else{
                        pila.pop(); 
                    }
                }
            }
        }
        return pila.isEmpty();
    }
}
