package Exercice2;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class InterfacesStandard {

    public static void main(String[] args) {

        // Predicate : vérifier si un nombre est positif.
        Predicate<Integer> estPositif = nombre -> nombre > 0;

        // Function : calculer le carré d'un nombre.
        Function<Integer, Integer> carre = nombre -> nombre * nombre;

        // Consumer : afficher un message de bienvenue.
        Consumer<String> afficherMessage =
                nom -> System.out.println("Bienvenue " + nom);

        // Supplier : fournir un nombre sans recevoir de paramètre.
        Supplier<Integer> fournirNombre = () -> 25;

        // Valeur utilisée pour les tests.
        int nombre = 12;

        // Exécution du Predicate.
        System.out.println("Le nombre est positif : "
                + estPositif.test(nombre));

        // Exécution de la Function.
        System.out.println("Le carré de " + nombre + " est : "
                + carre.apply(nombre));

        // Exécution du Consumer.
        afficherMessage.accept("Lina");

        // Exécution du Supplier.
        System.out.println("Nombre fourni : "
                + fournirNombre.get());
    }
}
