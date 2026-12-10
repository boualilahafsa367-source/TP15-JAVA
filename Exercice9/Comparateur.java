
package Exercice9;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Comparateur {

    public static void main(String[] args) {

        // Création d'une liste de personnes.
        List<Personne> personnes = Arrays.asList(
                new Personne("Charlie", 30),
                new Personne("Alice", 30),
                new Personne("Bob", 25)
        );

        // Trier par âge, puis par nom.
        personnes.sort(
                Comparator.comparingInt(Personne::getAge)
                        .thenComparing(Personne::getNom)
        );

        // Afficher la liste triée.
        System.out.println("Liste des personnes triées :");

        personnes.forEach(System.out::println);
    }
}

// Classe représentant une personne.
class Personne {

    private String nom;
    private int age;

    // Constructeur.
    public Personne(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }

    // Accesseur du nom.
    public String getNom() {
        return nom;
    }

    // Accesseur de l'âge.
    public int getAge() {
        return age;
    }

    // Représentation textuelle d'une personne.
    @Override
    public String toString() {
        return nom + " (" + age + ")";
    }
}

