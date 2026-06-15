import colaQueue.CEjercicio1;
import pilaStack.PEjercicio1;
import pilaStack.PEjercicio2;


public class App {
    public static void main(String[] args) throws Exception {
        pEjercicio1();
        runEjercicio1();
        runSEjercicio2();
    }

    private static void pEjercicio1 (){
        PEjercicio1 ejercicio1 = new PEjercicio1();
        String text = "((()))";
        String text2 = "(())()";
        String text3 = "(()))";
        System.out.println("Ejercicio 1: " + ejercicio1.parentesisBalanceados(text));
        System.out.println("Ejercicio 1: " + ejercicio1.parentesisBalanceados(text2));
        System.out.println("Ejercicio 1: " + ejercicio1.parentesisBalanceados(text3));
    }

    private static void runEjercicio1(){
        CEjercicio1 ej1 = new CEjercicio1();
        String texto1 = "Pepe";
        String texto2 = "MaTEO";
        String texto3 = "COMputacion";

        System.out.println("ejercicio 1: " + ej1.contarVocales(texto1));
        System.out.println("ejercicio 1: " + ej1.contarVocales(texto2));
        System.out.println("ejercicio 1: " + ej1.contarVocales(texto3));
    }

    private static void runSEjercicio2(){
        PEjercicio2 pEjer2 = new PEjercicio2();
        String texto1 = "Computadora";
        System.out.println("Ejercicio2: " + pEjer2.invertString(texto1));
    }


}
