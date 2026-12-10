
package Exercice6;

import java.util.function.Function;

public class Composition {

    public static void main(String[] args) {

        // Première fonction : multiplier le nombre par 2.
        Function<Integer, Integer> multiplier =
                nombre -> nombre * 2;

        // Deuxième fonction : ajouter 1 au nombre.
        Function<Integer, Integer> ajouter =
                nombre -> nombre + 1;

        // andThen() : multiplier d'abord, puis ajouter 1.
        Function<Integer, Integer> resultatAndThen =
                multiplier.andThen(ajouter);

        // compose() : ajouter 1 d'abord, puis multiplier par 2.
        Function<Integer, Integer> resultatCompose =
                multiplier.compose(ajouter);

        // Valeur utilisée pour les tests.
        int nombre = 5;

        // Affichage des résultats.
        System.out.println("Résultat avec andThen : "
                + resultatAndThen.apply(nombre));

        System.out.println("Résultat avec compose : "
                + resultatCompose.apply(nombre));
    }
}
