
package Exercice9;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class ComptageTodo {

    public static void main(String[] args) throws IOException {

        // Chemin du dossier contenant les fichiers Java.
        Path dossier = Path.of("src");

        // Vérifier que le dossier existe.
        if (!Files.exists(dossier)) {
            System.out.println("Le dossier src n'existe pas.");
            return;
        }

        // Parcourir les fichiers directement présents dans src.
        try (Stream<Path> fichiers = Files.list(dossier)) {

            // Conserver uniquement les fichiers .java.
            long total = fichiers
                    .filter(fichier ->
                            fichier.toString().endsWith(".java"))

                    // Compter les lignes contenant TODO dans chaque fichier.
                    .mapToLong(fichier -> {

                        try (Stream<String> lignes =
                                     Files.lines(fichier)) {

                            return lignes
                                    .filter(ligne ->
                                            ligne.contains("TODO"))
                                    .count();

                        } catch (IOException e) {

                            throw new UncheckedIOException(e);
                        }
                    })

                    // Calculer le nombre total de TODO.
                    .sum();

            // Afficher le résultat.
            System.out.println("Nombre total de TODO : " + total);
        }
    }
}
