# Sworld Waystones 1.2.1 — Sources de la mise à jour

Cible conservée depuis le ZIP fourni : **Minecraft 26.3, NeoForge 26.3.0.102, JDK 25**.
Ce projet n'est pas un portage vers Minecraft 1.21.1.

## Correctifs 1.2.1

- Recette Croissant : `minecraft:iron_chain` remplace l’ancien identifiant `minecraft:chain`, absent en 26.3.
- Les trois nouvelles textures sont réencodées en vrais PNG (signature vérifiée) : elles étaient des JPEG renommés avec l’extension PNG.
- Ces erreurs ont été identifiées dans le journal client fourni ; la recette invalide provoquait l’échec du chargement des registres à l’ouverture du menu Solo.
- Les contrôles statiques incluent maintenant la signature et le décodage PNG. La validation en jeu reste à effectuer.

## Correctif du nom invisible

Les couleurs des deux EditBox (nom et recherche) sont maintenant explicitement opaques :
`0xFFD4E1E4` à la place de `0xD4E1E4` (alpha nul).
La couleur du texte non éditable est également explicitement opaque.
Le rendu doit être confirmé dans le client Minecraft, en saisissant, sélectionnant et modifiant un nom.

## Trois modèles ajoutés

- `sworldwaystones:waystone_roots` — Racines anciennes, concept 6.
- `sworldwaystones:waystone_raven` — Corbeau, concept 5.
- `sworldwaystones:waystone_crescent` — Croissant des Échos, concept 8.
- `sworldwaystones:waystone` — modèle original, identifiant conservé.

Le concept 1 (Pilier) n'est pas inclus : son GLB n'était pas fourni.
Les trois GLB fournis sont simplifiés vers 10 000 triangles, puis convertis en OBJ avec texture couleur 1024 px.
Les cartes de normales et de métal ne sont pas utilisées par le rendu OBJ standard de ce projet.
Les modèles atteignent environ deux blocs de haut (maximum 1,90). Les ailes et ornements peuvent dépasser visuellement du bloc central, jusqu’à 1,85 bloc de largeur ; garder de la place autour des pierres.

## Réseau commun et sauvegardes

Tous les modèles utilisent WaystoneBlock, le même registre et les mêmes découvertes individuelles.
Les contrôles de source, de destination et de suppression reconnaissent maintenant toutes les variantes.
Le modèle d'origine et le format du fichier `data/sworldwaystones.json` restent inchangés.
Par précaution, sauvegarder le monde avant la mise à jour.

## Recettes vanilla sans placement imposé

Chaque recette donne une pierre et remplit neuf emplacements de la table de fabrication.

| Modèle | Ingrédients |
|---|---|
| Racines | 3 pierres noires, 2 blocs de mousse, 2 bûches de chêne, 1 perle de l'Ender, 1 éclat d'améthyste |
| Corbeau | 3 pierres noires, 2 plumes, 2 lingots d'or, 1 perle de l'Ender, 1 éclat d'améthyste |
| Croissant | 3 pierres noires, 2 lingots d'or, 1 chaîne, 1 perle de l'Ender, 2 éclats d'améthyste |

Le craft du modèle original ne change pas.

## Compiler sous Windows

Installer le **JDK 25**, ouvrir ce dossier dans VS Code, puis utiliser le terminal PowerShell :

```powershell
java -version
.\gradlew.bat build
```

Le résultat attendu est `build/libs/sworldwaystones-1.2.1.jar`.
Pour lancer un client de développement : `.\gradlew.bat runClient`.
Installer uniquement le nouveau JAR sur le client et le serveur, en retirant l'ancien.

## État de vérification — à lire avant publication

**Aucun JAR compilé n'est fourni.** La tentative Gradle a échoué avant compilation :
le téléchargement de Gradle est bloqué dans l'environnement de préparation. Celui-ci n'a que Java 21.
Les tests Java et le lancement Minecraft n'ont donc pas été exécutés pour cette version.
Les résultats de tests annoncés pour 1.1.0 ne valident pas 1.2.1.

Contrôles locaux : fichiers JSON, références des ressources, géométrie OBJ, UV, textures,
budgets de triangles, recettes vanilla et code de réseau commun. Aperçus Blender inspectés ;
ils ne constituent pas une validation du rendu en jeu.

Avant CurseForge, compiler et vérifier :
1. Nom initial visible, lettres visibles pendant la frappe, recherche lisible, renommage sauvegardé.
2. Poser chaque modèle ; cliquer sur les deux moitiés ; détruire chacune sans duplication d'objet.
3. Se téléporter entre toutes les variantes et le modèle original.
4. Avec un autre joueur, vérifier qu'une pierre non découverte n'apparaît pas.
5. Redémarrer le monde et vérifier noms, découvertes et anciennes pierres.
6. Vérifier les quatre recettes et le rendu des objets dans l'inventaire.
