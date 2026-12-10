
package Exercice9;

import java.util.stream.IntStream;

public class FactorielleStream {

    public static void main(String[] args) {

        // Nombre dont on veut calculer la factorielle.
        int n = 5;

        // Calcul de la factorielle avec IntStream.
        int resultat = IntStream.rangeClosed(1, n)
                .reduce(1, (a, b) -> a * b);

        // Affichage du résultat.
        System.out.println("Factorielle de " + n
                + " = " + resultat);
    }
}
