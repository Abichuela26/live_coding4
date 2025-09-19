// FizzBuzz.java
// Clase que contiene la lógica para imprimir FizzBuzz del 1 al 100
public class FizzBuzz {
    // Método que realiza la impresión en consola
    public void imprimir() {
        
   /*
    * For, recorreo los enteros desde 1 hasta el 100.
    * if, Comprueba si "i" es divisible por 15 (residuo 0), si se cumple se imprime "FizzBuzz".
    * else if (i % 3 ==0), se verifica si no se cumple lo anterior se verifica la multiplicidad por 3, Si es divisible se imprime "Fizz"
    * else if (i % 5 ==0), se verifica si no se cumple ninguno de los dos casos anteriores se verifica la multiplicidad por 5, Si es divisible se imprime "Buzz"
    * else {System.out.println(i));}, si ninguna condición aplica, se imprimero el número mismo.
    */ 	
    	for (int i = 1; i <= 100; i++) {
            if (i % 15 == 0) {              // múltiplo de 3 y 5
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {        // múltiplo de 3
                System.out.println("Fizz");
            } else if (i % 5 == 0) {        // múltiplo de 5
                System.out.println("Buzz");
            } else {
                System.out.println(i);     // no es múltiplo de 3 ni 5
            }//else
        }//for
    }//class imprimir
}//class FizzBuzz
