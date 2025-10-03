package practica5;

public class ComplejidadTemporal {
    //O(1)-Tiempo constante
    public static int accesoConstante(int[]array) {
        return array[0];//Siempre toma el mismo tiempo
    }

    //O(n)-Tiempo lineal
    public static int sumaLineal(int[]array){
        int suma = 0;
        for (int i = 0; i < array.length; i++) {
            suma += array[i];//Recorre todoel array una vez
        }
        return suma;
    }

    //O(n2)-Tiempo Cuadratico
    public static void bubbleSort(int[]array){
        int n = array.length;
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n-i-1; j++) {
                if (array[j]>array[j + 1]) {
                    //Intercambio de elementos
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    //O(log n)-Busqueda binaria
    public static int busquedaBinaria(int[]array,int objetivo){
        int izquierda = 0;
        int derecha = array.length - 1;
        
        while (izquierda <= derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;

            if (array[medio] == objetivo) {
                izquierda = medio + 1;
            }else{
                derecha= medio-1;
            }
        }
        return-1;
    }

    //O(2n)-Fibonacci recursivo(ineficiente)
    public static int fibonacciExponencial(int n){
        if (n <= 1) {
            return n;
        }
        return fibonacciExponencial(n - 1) + fibonacciExponencial(n -2);
    }
}
