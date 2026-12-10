
package Exercice9;

public class TestTriFunction {

    public static void main(String[] args) {

        // Lambda qui additionne trois nombres.
        TriFunction<Integer, Integer, Integer, Integer> addition =
                (a, b, c) -> a + b + c;

        // Utilisation de andThen() pour doubler le résultat.
        TriFunction<Integer, Integer, Integer, Integer> additionDouble =
                addition.andThen(resultat -> resultat * 2);

        // Exécution avec trois valeurs.
        int resultat1 = addition.apply(1, 2, 3);
        int resultat2 = additionDouble.apply(1, 2, 3);

        // Affichage.
        System.out.println("Somme : " + resultat1);
        System.out.println("Somme doublée : " + resultat2);
    }
}
