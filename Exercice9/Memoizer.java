
package Exercice9;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.IntStream;

public class Memoizer {

    public static void main(String[] args) {

        // Création d'un cache pour mémoriser les factorielles.
        Map<Integer, Long> cache = new ConcurrentHashMap<>();

        // Fonction qui calcule une factorielle et mémorise son résultat.
        Function<Integer, Long> factorielle = n -> {

            // computeIfAbsent calcule uniquement si la clé est absente.
            return cache.computeIfAbsent(n, nombre -> {

                // Vérifier que le nombre est positif ou nul.
                if (nombre < 0) {
                    throw new IllegalArgumentException(
                            "Le nombre doit être positif ou nul."
                    );
                }

                // Calculer la factorielle avec IntStream.
                return IntStream.rangeClosed(1, nombre)
                        .mapToLong(valeur -> valeur)
                        .reduce(1L, (a, b) -> a * b);
            });
        };

        // Premier calcul de la factorielle de 5.
        System.out.println("Factorielle de 5 : "
                + factorielle.apply(5));

        // Deuxième demande de la même factorielle.
        // Le résultat est déjà présent dans le cache.
        System.out.println("Factorielle de 5 : "
                + factorielle.apply(5));

        // Afficher le contenu du cache.
        System.out.println("Contenu du cache : " + cache);
    }
}
