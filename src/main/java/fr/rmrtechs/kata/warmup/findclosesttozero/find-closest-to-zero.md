# Kata — Température la plus proche de zéro

Vous recevez un tableau d'entiers représentant des températures relevées au cours d'une journée.

Écrivez une méthode qui retourne **la température la plus proche de 0°C**.

Si deux températures sont à la même distance de 0, **la température positive doit être choisie**.

## Exemples

```java
int[] temperatures = {-5, -3, 2, 4};
// Résultat : 2
```

```java
int[] temperatures = {-5, -2, 2, 5};
// Résultat : 2
```

```java
int[] temperatures = {-7, -3, -1, -4};
// Résultat : -1
```

## Cas particulier

Si aucune température n'est fournie, la méthode doit retourner `0`.

## Signature

```java
public int findClosestToZero(int[] temperatures) {}
```

## Contraintes

- Le tableau peut contenir des températures négatives, positives ou nulles.
- Le tableau peut contenir plusieurs fois la même température.
- La solution doit parcourir le tableau de manière efficace.