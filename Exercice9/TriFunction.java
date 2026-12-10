
package Exercice9;

import java.util.function.Function;

// Interface fonctionnelle personnalisée avec trois paramètres.
@FunctionalInterface
public interface TriFunction<A, B, C, R> {

    // Méthode abstraite qui reçoit trois paramètres.
    R apply(A a, B b, C c);

    // Combiner le résultat avec une autre fonction.
    default <V> TriFunction<A, B, C, V> andThen(
            Function<? super R, ? extends V> after) {

        return (a, b, c) -> after.apply(apply(a, b, c));
    }
}


