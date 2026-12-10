package Exercice3;

public class CaptureLambda {

    public static void main(String[] args) {

        // Variable locale qui ne sera jamais modifiée.
        int multiplicateur = 4;

        // La lambda capture la variable multiplicateur.
        java.util.function.Function<Integer, Integer> calcul =
                nombre -> nombre * multiplicateur;

        // Exécution de la lambda.
        int resultat = calcul.apply(7);

        System.out.println("Multiplicateur : " + multiplicateur);
        System.out.println("Résultat : " + resultat);
    }
}

