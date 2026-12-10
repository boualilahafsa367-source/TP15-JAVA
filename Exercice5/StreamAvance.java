
package Exercice5;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamAvance {

    public static void main(String[] args) {

        // Création d'une liste de prénoms.
        List<String> noms = Arrays.asList(
                "Lina", "Adam", "Salma", "Yassine", "Nora"
        );

        // Regrouper les prénoms selon leur longueur.
        // counting() permet de compter les éléments de chaque groupe.
        Map<Integer, Long> groupes = noms.stream()
                .collect(Collectors.groupingBy(
                        String::length,
                        Collectors.counting()
                ));

        // Calculer la somme des longueurs de tous les prénoms.
        int sommeLongueurs = noms.stream()
                .mapToInt(String::length)
                .sum();

        // Affichage des résultats.
        System.out.println("Groupes par longueur : " + groupes);
        System.out.println("Somme des longueurs : "
                + sommeLongueurs);
    }
}

