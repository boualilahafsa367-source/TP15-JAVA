package Exercice3;

public class SyntaxeLambda {

    public static void main(String[] args) {

        // 1. Un seul paramètre : les parenthèses sont facultatives.
        java.util.function.Consumer<String> afficher =
                nom -> System.out.println("Nom : " + nom);

        // 2. Deux paramètres : les parenthèses sont obligatoires.
        java.util.function.BiFunction<Integer, Integer, Integer> addition =
                (a, b) -> a + b;

        // 3. Plusieurs instructions : utiliser les accolades
        // et le mot-clé return si la lambda retourne une valeur.
        java.util.function.Function<Integer, Integer> calculer =
                nombre -> {
                    int resultat = nombre * 2;
                    resultat = resultat + 5;
                    return resultat;
                };

        // Exécution des expressions Lambda.
        afficher.accept("Adam");

        System.out.println("Résultat de l'addition : "
                + addition.apply(15, 8));

        System.out.println("Résultat du calcul : "
                + calculer.apply(10));
    }
}
