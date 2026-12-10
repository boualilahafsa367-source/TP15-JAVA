
package Exercice8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Validation {

    public static void main(String[] args) {

        // Création d'une liste de conditions de validation.
        List<Predicate<String>> validations = Arrays.asList(

                // Condition 1 : la chaîne doit contenir @.
                email -> email.contains("@"),

                // Condition 2 : la longueur doit être supérieure à 5.
                email -> email.length() > 5,

                // Condition 3 : la chaîne ne doit pas commencer par -.
                email -> !email.startsWith("-")
        );

        // Adresse utilisée pour le premier test.
        String emailValide = "lina@example.com";

        // Adresse utilisée pour le deuxième test.
        String emailInvalide = "x@a";

        // Vérifier si toutes les conditions sont respectées.
        boolean resultatValide = validations.stream()
                .allMatch(condition -> condition.test(emailValide));

        boolean resultatInvalide = validations.stream()
                .allMatch(condition -> condition.test(emailInvalide));

        // Affichage des résultats.
        System.out.println("Premier email valide : "
                + resultatValide);

        System.out.println("Deuxième email valide : "
                + resultatInvalide);
    }
}
