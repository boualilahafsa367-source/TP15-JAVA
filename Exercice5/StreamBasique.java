
package Exercice5;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamBasique {

    public static void main(String[] args) {

        // Création d'une liste de nombres entiers.
        List<Integer> nombres = Arrays.asList(
                1, 2, 3, 4, 5, 6, 7, 8, 9, 10
        );

        // Étape 1 : filter() conserve uniquement les nombres pairs.
        // Étape 2 : map() multiplie chaque nombre pair par 2.
        // Étape 3 : collect() récupère les résultats dans une liste.
        List<Integer> resultats = nombres.stream()
                .filter(nombre -> nombre % 2 == 0)
                .map(nombre -> nombre * 2)
                .collect(Collectors.toList());

        // Affichage de la liste finale.
        System.out.println("Liste initiale : " + nombres);
        System.out.println("Résultats : " + resultats);
    }
}
