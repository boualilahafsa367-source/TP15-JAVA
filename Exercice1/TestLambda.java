
public class TestLambda {

    public static void main(String[] args) {

        // Lambda qui réalise une addition.
        Calculateur addition = (a, b) -> a + b;

        // Lambda qui réalise une multiplication.
        Calculateur multiplication = (a, b) -> a * b;

        // Lambda qui réalise une soustraction.
        Calculateur soustraction = (a, b) -> a - b;

        // Valeurs personnalisées pour les tests.
        int nombre1 = 18;
        int nombre2 = 6;

        // Exécution des trois opérations.
        System.out.println("Addition : "
                + addition.calculer(nombre1, nombre2));

        System.out.println("Multiplication : "
                + multiplication.calculer(nombre1, nombre2));

        System.out.println("Soustraction : "
                + soustraction.calculer(nombre1, nombre2));
    }
}
