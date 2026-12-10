package Exercice2;

import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;

public class TypesPrimitifs {

    public static void main(String[] args) {

        // IntPredicate : vérifier si un nombre est pair.
        IntPredicate estPair = nombre -> nombre % 2 == 0;

        // IntUnaryOperator : multiplier un nombre par 3.
        IntUnaryOperator multiplierParTrois =
                nombre -> nombre * 3;

        // Valeur utilisée pour les tests.
        int nombre = 14;

        // Tester si le nombre est pair.
        System.out.println("Le nombre est pair : "
                + estPair.test(nombre));

        // Multiplier le nombre par 3.
        System.out.println("Résultat après multiplication : "
                + multiplierParTrois.applyAsInt(nombre));
    }
}
