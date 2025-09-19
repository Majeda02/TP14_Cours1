package lambdaexp;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class Memoizer {
    public static void main(String[] args) {
        // Fonction coûteuse: calcul de fibonacci
    	Function<Integer, Long>[] fibSimpleHolder = new Function[1];
        fibSimpleHolder[0] = n -> {
            if (n <= 1) return (long) n;
            System.out.println("Calcul de fibonacci(" + n + ")");
            return fibSimpleHolder[0].apply(n - 1) + fibSimpleHolder[0].apply(n - 2);
        };
        Function<Integer, Long> fibonacci = fibSimpleHolder[0];
        
        // Version memoized
         Function<Integer, Long>[] fibHolder = new Function[1]; 
         fibHolder[0] = memoize(n -> {
             if (n <= 1) return (long) n;
             System.out.println("Calcul de fibonacci(" + n + ")");
             return fibHolder[0].apply(n - 1) + fibHolder[0].apply(n - 2);
         });
         Function<Integer, Long> fibonacciMemoized = fibHolder[0];
        
        // Test avec la version non-memoized (très lent pour n grand)
         System.out.println("Version non-memoized:");
         long start = System.currentTimeMillis();
         System.out.println("fibonacci(10) = " + fibonacci.apply(10));
         System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");
        
        // Test avec la version memoized (beaucoup plus rapide)
        System.out.println("\nVersion memoized:");
        start = System.currentTimeMillis();
        System.out.println("fibonacci(10) = " + fibonacciMemoized.apply(10));
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");
        
        // Deuxième appel (devrait être instantané car en cache)
        System.out.println("\nDeuxième appel memoized:");
        start = System.currentTimeMillis();
        System.out.println("fibonacci(10) = " + fibonacciMemoized.apply(10));
        System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");
    }
    
    // Implémentation du memoizer générique
    public static <T, R> Function<T, R> memoize(Function<T, R> function) {
        Map<T, R> cache = new ConcurrentHashMap<>();
        return input -> cache.computeIfAbsent(input, function);
    }
}
