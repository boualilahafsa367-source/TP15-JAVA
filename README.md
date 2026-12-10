# TP15 : Expressions Lambda en Java

## 1. Introduction

Ce TP a pour objectif de découvrir et de maîtriser les expressions Lambda en Java ainsi que les interfaces fonctionnelles qui permettent de simplifier l'écriture du code.

À travers les différents exercices, nous avons étudié les interfaces fonctionnelles prédéfinies de Java, les différentes syntaxes des expressions Lambda, la capture des variables et les références de méthodes.

Nous avons également découvert les Streams, qui permettent de manipuler et de traiter des collections de données de manière simple et efficace. Enfin, nous avons appliqué ces notions dans plusieurs cas pratiques, notamment la composition de fonctions, la gestion des exceptions, la validation des données, le tri d'objets et la mémorisation des résultats.

Ce TP nous a permis de comprendre comment les expressions Lambda facilitent la programmation fonctionnelle en Java et rendent le code plus concis et lisible.

## 2. Organisation du projet

Pour réaliser ce TP, nous avons créé un projet Java nommé `TP15-JAVA`, organisé en neuf dossiers correspondant aux différents exercices.

Chaque dossier contient les fichiers Java nécessaires à la réalisation de l'exercice concerné. Nous avons également créé un dossier `src`, contenant deux fichiers de test utilisés pour vérifier le comptage des commentaires TODO dans l'exercice 9.2.

Les exercices sont organisés en packages Java afin de faciliter la séparation et l'organisation des classes.

### Structure du projet

```text
TP15-JAVA/
│
├── Exercice1/
│   ├── Calculateur.java
│   └── TestLambda.java
│
├── Exercice2/
│   ├── InterfacesStandard.java
│   └── TypesPrimitifs.java
│
├── Exercice3/
│   ├── SyntaxeLambda.java
│   └── CaptureLambda.java
│
├── Exercice4/
│   └── ReferencesMethodes.java
│
├── Exercice5/
│   ├── StreamBasique.java
│   └── StreamAvance.java
│
├── Exercice6/
│   └── Composition.java
│
├── Exercice7/
│   └── ExceptionsLambda.java
│
├── Exercice8/
│   └── Validation.java
│
├── Exercice9/
│   ├── TriFunction.java
│   ├── TestTriFunction.java
│   ├── ComptageTodo.java
│   ├── Comparateur.java
│   ├── FactorielleStream.java
│   └── Memoizer.java
│
└── src/
    ├── Test1.java
    └── Test2.java
```

## 3. Réalisation et exécution des exercices

### Exercice 1 : Interface fonctionnelle et expression Lambda

Cet exercice a pour objectif de créer une interface fonctionnelle personnalisée et de l'utiliser avec des expressions Lambda.

**Fichier 1 : Calculateur.java**

Ce fichier contient l'interface fonctionnelle `Calculateur`, définie avec l'annotation `@FunctionalInterface`. Elle possède une seule méthode abstraite `calculer()`, qui reçoit deux nombres entiers et retourne un entier.

**Fichier 2 : TestLambda.java**

Ce fichier contient la méthode principale `main()`. Nous y avons créé plusieurs expressions Lambda permettant d'effectuer des opérations mathématiques : addition, multiplication et soustraction.

**Exécution de Calculateur.java et TestLambda.java**

<img width="416" height="113" alt="image" src="https://github.com/user-attachments/assets/30d710f7-5676-4671-ab1a-9b93cf501916" />

L'exécution permet de vérifier que les expressions Lambda peuvent implémenter une interface fonctionnelle et réaliser différentes opérations à partir de la même méthode `calculer()`.

### Exercice 2 : Interfaces fonctionnelles standard

Cet exercice permet de découvrir les interfaces fonctionnelles prédéfinies dans Java et leur utilisation avec les expressions Lambda.

**Fichier 1 : InterfacesStandard.java**

Dans ce fichier, nous avons utilisé les interfaces `Predicate`, `Function`, `Consumer` et `Supplier`.

Chaque interface réalise une opération différente : tester une condition, transformer une valeur, effectuer une action ou fournir une valeur.

**Exécution de InterfacesStandard.java**
<img width="452" height="119" alt="image" src="https://github.com/user-attachments/assets/43f04254-3c58-4ae0-a241-74997a0e1a6f" />


L'exécution permet de vérifier le fonctionnement des quatre interfaces fonctionnelles standard et de comprendre le rôle de leurs méthodes principales : `test()`, `apply()`, `accept()` et `get()`.

**Fichier 2 : TypesPrimitifs.java**

Ce fichier présente les interfaces fonctionnelles spécialisées pour les types primitifs, notamment `IntPredicate` et `IntUnaryOperator`.

Nous avons utilisé `IntPredicate` pour vérifier si un nombre est pair et `IntUnaryOperator` pour multiplier un nombre par trois.

**Exécution de TypesPrimitifs.java**

<img width="449" height="115" alt="image" src="https://github.com/user-attachments/assets/79c656bb-eacd-4261-9abf-01d186d66802" />

L'exécution permet de vérifier l'utilisation des interfaces spécialisées sur les entiers et de comprendre comment elles permettent de réaliser des opérations sans utiliser directement les interfaces génériques.

### Exercice 3 : Syntaxe des expressions Lambda

Cet exercice permet de découvrir les différentes formes d'écriture des expressions Lambda et la capture des variables locales.

**Fichier 1 : SyntaxeLambda.java**

Dans ce fichier, nous avons étudié plusieurs syntaxes Lambda : une expression avec un seul paramètre, une expression avec deux paramètres et une expression contenant plusieurs instructions.

Nous avons utilisé ces expressions pour afficher un texte, effectuer une addition et réaliser un calcul.

**Exécution de SyntaxeLambda.java**

<img width="430" height="113" alt="image" src="https://github.com/user-attachments/assets/9255ccb2-d1a3-41f7-bfba-718c0af00ffa" />

L'exécution permet de vérifier les différentes syntaxes des expressions Lambda et de comprendre comment elles peuvent simplifier l'écriture des opérations.

**Fichier 2 : CaptureLambda.java**

Ce fichier présente la capture des variables locales par une expression Lambda.

Nous avons déclaré une variable à l'extérieur de la Lambda, puis nous l'avons utilisée dans une fonction pour effectuer une multiplication.

**Exécution de CaptureLambda.java**

<img width="448" height="100" alt="image" src="https://github.com/user-attachments/assets/358570a0-c384-48ba-b1f9-fc6580e3d8dd" />


L'exécution permet de vérifier qu'une expression Lambda peut utiliser une variable locale lorsqu'elle est `final` ou effectivement finale, c'est-à-dire lorsque sa valeur n'est pas modifiée après son initialisation.

### Exercice 4 : Références de méthodes

Cet exercice permet de remplacer certaines expressions Lambda par des références de méthodes en utilisant l'opérateur `::`.

**Fichier : ReferencesMethodes.java**

Dans ce fichier, nous avons étudié trois formes de références de méthodes :

- La référence à une méthode statique.
- La référence à une méthode d'instance.
- La référence à un constructeur.

Nous avons utilisé ces références pour calculer la valeur absolue d'un nombre, convertir un texte en majuscules et créer un objet `StringBuilder`.

**Exécution de ReferencesMethodes.java**

<img width="422" height="126" alt="image" src="https://github.com/user-attachments/assets/f88ef9e5-a60d-4667-9ec5-278f3b8a1217" />


L'exécution permet de vérifier que les références de méthodes peuvent remplacer certaines expressions Lambda et simplifier davantage le code Java.

### Exercice 5 : Les Streams en Java

Cet exercice permet de manipuler des collections à l'aide des Streams et de découvrir différentes opérations de traitement des données.

**Fichier 1 : StreamBasique.java**

Dans ce fichier, nous avons créé une liste de nombres entiers et appliqué trois opérations principales :

- `filter()` pour conserver uniquement les nombres pairs.
- `map()` pour multiplier les nombres sélectionnés par deux.
- `collect()` pour récupérer les résultats dans une nouvelle liste.

**Exécution de StreamBasique.java**

<img width="436" height="105" alt="image" src="https://github.com/user-attachments/assets/9454e548-b19a-48ab-ab98-b1f252e6e60f" />

L'exécution permet de vérifier le filtrage et la transformation des éléments d'une collection à l'aide des Streams.

**Fichier 2 : StreamAvance.java**

Ce fichier présente des opérations avancées sur les Streams. Nous avons utilisé `groupingBy()` pour regrouper les prénoms selon leur longueur, `counting()` pour compter les éléments de chaque groupe et `mapToInt()` avec `sum()` pour calculer la somme des longueurs.

**Exécution de StreamAvance.java**

<img width="436" height="109" alt="image" src="https://github.com/user-attachments/assets/31e7029c-ec03-4616-957e-b4b4935c5fed" />

L'exécution permet de vérifier le regroupement des données, le comptage des éléments et le calcul d'une somme à partir d'une collection.

### Exercice 6 : Composition des fonctions

Cet exercice a pour objectif de combiner plusieurs fonctions afin de réaliser des opérations successives.

**Fichier : Composition.java**

Dans ce fichier, nous avons utilisé l'interface `Function` ainsi que les méthodes `andThen()` et `compose()`.

Nous avons créé deux fonctions : la première multiplie un nombre par deux et la deuxième ajoute un à ce nombre.

Nous avons ensuite combiné ces fonctions en utilisant les deux méthodes.

**Exécution de Composition.java**

<img width="430" height="104" alt="image" src="https://github.com/user-attachments/assets/e06c7965-ac62-4624-9454-83ad7418a6f4" />

L'exécution permet de vérifier la composition des fonctions et de comprendre la différence entre `andThen()`, qui exécute la fonction actuelle avant l'autre, et `compose()`, qui inverse cet ordre.

### Exercice 7 : Gestion des exceptions dans les expressions Lambda

Cet exercice permet d'apprendre à gérer les exceptions pouvant se produire lors de l'exécution d'une expression Lambda.

**Fichier : ExceptionsLambda.java**

Dans ce fichier, nous avons utilisé une expression Lambda pour lire le contenu d'un fichier texte avec `Files.readString()`.

Nous avons intégré un bloc `try/catch` afin de gérer une éventuelle exception `IOException` pouvant se produire pendant la lecture du fichier.

Nous avons également créé le fichier `message.txt`, contenant un texte utilisé pour tester la lecture.

**Exécution de ExceptionsLambda.java**

<img width="443" height="123" alt="image" src="https://github.com/user-attachments/assets/45361cf6-9b7e-4dee-80bb-62ceba3c5de1" />

L'exécution permet de vérifier la lecture du contenu d'un fichier texte et de comprendre comment gérer les exceptions à l'intérieur d'une expression Lambda.

### Exercice 8 : Validation avec les expressions Lambda

Cet exercice permet d'utiliser les interfaces fonctionnelles pour effectuer plusieurs vérifications sur une chaîne de caractères.

**Fichier : Validation.java**

Dans ce fichier, nous avons utilisé une liste de `Predicate<String>` contenant plusieurs conditions de validation.

Les conditions vérifient la présence du caractère `@`, la longueur de la chaîne et le fait qu'elle ne commence pas par un tiret.

Nous avons ensuite utilisé `allMatch()` pour vérifier si toutes les conditions sont respectées.

**Exécution de Validation.java**

<img width="433" height="119" alt="image" src="https://github.com/user-attachments/assets/e14a6e1a-ad57-45d6-bfe1-a4984b1128b6" />

L'exécution permet de vérifier la validation de plusieurs chaînes de caractères et de comprendre comment combiner plusieurs conditions à l'aide des expressions Lambda et des Streams.

### Exercice 9 : Cas pratiques avancés

Cet exercice regroupe plusieurs applications pratiques des expressions Lambda, des interfaces fonctionnelles et des Streams.

**Fichier 1 : TriFunction.java**

Ce fichier contient une interface fonctionnelle personnalisée appelée `TriFunction`. Elle permet de recevoir trois paramètres et de retourner un résultat.

Nous avons également ajouté la méthode par défaut `andThen()` pour permettre de composer le résultat avec une autre fonction.

**Fichier 2 : TestTriFunction.java**

Ce fichier permet de tester l'interface `TriFunction`. Nous avons créé une expression Lambda qui additionne trois nombres, puis utilisé `andThen()` pour doubler le résultat obtenu.

**Exécution de TestTriFunction.java**

<img width="440" height="114" alt="image" src="https://github.com/user-attachments/assets/43fa7950-68b5-4f1c-a13f-b165306cc713" />

L'exécution permet de vérifier le fonctionnement d'une interface fonctionnelle personnalisée à trois paramètres ainsi que la composition des fonctions.

**Fichier 3 : ComptageTodo.java**

Ce fichier permet de parcourir les fichiers Java présents dans un dossier et de compter les lignes contenant le mot `TODO`.

Nous avons utilisé `Files.list()` pour parcourir le dossier, `filter()` pour sélectionner les fichiers Java, `Files.lines()` pour lire leurs lignes et `mapToLong()` avec `sum()` pour calculer le nombre total de commentaires TODO.

**Fichiers de test : Test1.java et Test2.java**

Ces deux fichiers ont été créés dans le dossier `src` afin de fournir des exemples de fichiers Java contenant des commentaires TODO.

- `Test1.java` contient deux commentaires TODO.
- `Test2.java` contient un commentaire TODO.

**Exécution de ComptageTodo.java**

<img width="433" height="92" alt="image" src="https://github.com/user-attachments/assets/07cf927c-e45e-4377-b07a-40ec02671fa3" />


L'exécution permet de vérifier le parcours des fichiers Java et le comptage automatique des lignes contenant le mot `TODO`. Le résultat obtenu est de trois commentaires TODO au total.

**Fichier 4 : Comparateur.java**

Ce fichier présente le tri d'une liste d'objets de type `Personne` selon plusieurs critères.

Nous avons utilisé `Comparator.comparingInt()` pour trier les personnes selon leur âge et `thenComparing()` pour effectuer un deuxième tri selon leur nom lorsque plusieurs personnes ont le même âge.

**Exécution de Comparateur.java**

<img width="425" height="151" alt="image" src="https://github.com/user-attachments/assets/080fd643-d59c-467b-9f5b-b76957615b9d" />

L'exécution permet de vérifier le tri des objets selon deux critères successifs : l'âge, puis le nom par ordre alphabétique.

**Fichier 5 : FactorielleStream.java**

Ce fichier permet de calculer la factorielle d'un nombre entier en utilisant `IntStream`.

Nous avons utilisé `IntStream.rangeClosed()` pour générer les nombres de 1 jusqu'au nombre choisi, puis `reduce()` pour effectuer leur multiplication.

**Exécution de FactorielleStream.java**

<img width="434" height="123" alt="image" src="https://github.com/user-attachments/assets/4470b100-69b5-4af7-bd35-3946dfea6ef3" />


L'exécution permet de vérifier le calcul de la factorielle à l'aide des Streams et de l'opération de réduction `reduce()`.

**Fichier 6 : Memoizer.java**

Ce fichier présente le principe de la mémorisation des résultats à l'aide d'un cache.

Nous avons utilisé `ConcurrentHashMap` pour stocker les résultats calculés et `computeIfAbsent()` pour calculer une valeur uniquement lorsqu'elle n'existe pas déjà dans le cache.

La fonction utilisée permet de calculer la factorielle d'un nombre et de conserver le résultat afin de pouvoir le réutiliser lors d'un nouvel appel.

**Exécution de Memoizer.java**

<img width="402" height="115" alt="image" src="https://github.com/user-attachments/assets/b533720e-1abf-49dc-b8c3-543a9c2948a8" />


L'exécution permet de vérifier que le résultat de la factorielle est conservé dans le cache et qu'une deuxième demande pour le même nombre peut récupérer le résultat déjà mémorisé.

## 4. Conclusion

Ce TP nous a permis d'approfondir notre compréhension des expressions Lambda et de la programmation fonctionnelle en Java.

Nous avons appris à utiliser les interfaces fonctionnelles standard et spécialisées, à écrire différentes expressions Lambda, à manipuler les références de méthodes et à combiner plusieurs fonctions.

Nous avons également découvert les Streams et leurs principales opérations pour filtrer, transformer, regrouper et traiter des collections de données.

Enfin, les cas pratiques du dernier exercice nous ont permis d'appliquer ces notions dans des situations concrètes, notamment la validation des données, le tri des objets, le calcul de la factorielle, le comptage des commentaires TODO et la mémorisation des résultats.

Ainsi, ce TP nous a permis de mieux comprendre l'intérêt des expressions Lambda pour écrire un code Java plus simple, plus lisible et plus réutilisable.
