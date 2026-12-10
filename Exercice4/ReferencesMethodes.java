package Exercice4;

import java.util.function.Function;
import java.util.function.IntUnaryOperator;
import java.util.function.Supplier;

public class ReferencesMethodes {

    // Méthode statique : retourner la valeur absolue d'un nombre.
    public static int valeurAbsolue(int nombre) {
        return Math.abs(nombre);
    }

    public static void main(String[] args) {

        // 1. Référence à une méthode statique.
        // Équivalent à : nombre -> valeurAbsolue(nombre)
        IntUnaryOperator absolue =
                ReferencesMethodes::valeurAbsolue;

        // 2. Référence à une méthode d'instance.
        String texte = "programmation";

        // Équivalent à : () -> texte.toUpperCase()
        Supplier<String> majuscules =
                texte::toUpperCase;

        // 3. Référence à un constructeur.
        // Équivalent à : contenu -> new StringBuilder(contenu)
        Function<String, StringBuilder> creerTexte =
                StringBuilder::new;

        // Exécution des références de méthodes.
        System.out.println("Valeur absolue : "
                + absolue.applyAsInt(-18));

        System.out.println("Texte en majuscules : "
                + majuscules.get());

        StringBuilder resultat =
                creerTexte.apply("Java Lambda");

        System.out.println("Texte créé : " + resultat);
    }
}

