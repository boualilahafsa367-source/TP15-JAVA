
// Indique que cette interface est fonctionnelle.
// Elle doit contenir une seule méthode abstraite.
@FunctionalInterface
public interface Calculateur {

    // Méthode qui reçoit deux entiers et retourne un entier.
    int calculer(int a, int b);
}
