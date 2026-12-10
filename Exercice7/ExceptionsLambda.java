
package Exercice7;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.function.Function;

public class ExceptionsLambda {

    public static void main(String[] args) {

        // Lambda qui reçoit le chemin d'un fichier
        // et retourne son contenu.
        Function<Path, String> lireFichier = chemin -> {

            try {
                // Lire le contenu du fichier.
                return Files.readString(chemin);

            } catch (IOException e) {

                // Gérer l'erreur si la lecture échoue.
                return "Erreur lors de la lecture du fichier : "
                        + e.getMessage();
            }
        };

        // Chemin du fichier à lire.
        Path chemin = Path.of("Exercice7/message.txt");

        // Exécution de la lambda.
        String contenu = lireFichier.apply(chemin);

        // Affichage du contenu.
        System.out.println("Contenu du fichier :");
        System.out.println(contenu);
    }
}
