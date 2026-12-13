# Jeu du Yoté

Jeu de Yoté pour deux joueurs humains, réalisé en Java avec une interface graphique Swing.

## Présentation

Le plateau comporte 6 lignes et 5 colonnes. Chaque joueur possède 12 pions : la Lune commence, puis les joueurs jouent à tour de rôle.

À son tour, un joueur peut poser un pion de sa réserve sur une case vide, déplacer un pion d'une case horizontalement ou verticalement, ou capturer un pion adverse en sautant par-dessus lui. Après une capture, il choisit un deuxième pion adverse à retirer, sur le plateau ou dans la réserve. Le but est de prendre tous les pions de l'adversaire.

L'interface propose aussi les boutons **Annuler** et **Réinitialiser**.

## Lancer le jeu avec VS Code

1. Installer un JDK et l'[Extension Pack for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack).
2. Ouvrir le dossier du projet dans VS Code.
3. Ouvrir `source_projet/src/Yote.java`.
4. Cliquer sur **Run** ou sur le bouton de lecture pour lancer la méthode `main`.

Les images des pions se trouvent dans `source_projet/Icones`. Les chemins relatifs supposent que le jeu est lancé depuis le dossier principal du projet.

## Organisation

- `Yote` : lancement du jeu et état de la partie.
- `Fenetre` : interface graphique et boutons.
- `Plateau` : cases du plateau et gestion des coups.
- `StockPion` : réserve de pions d'un joueur.
- `Case` : case cliquable du plateau ou d'une réserve.
- `Pion` et `CouleurPion` : caractéristiques et couleur des pions.

Les fichiers Java se trouvent dans `source_projet/src` et le rapport PDF à la racine du projet.

## Limites

- Le jeu ne comporte pas d'intelligence artificielle.
- La Lune commence toujours.
- La fin de partie liée à un joueur qui ne peut plus bouger n'est pas prise en compte. Des barrages peuvent aussi prolonger la partie sans capture.
- L'image de fond utilise actuellement un chemin propre à l'ordinateur de développement : il faut l'adapter pour l'afficher sur un autre ordinateur.

## Ressources

- [Vidéo de présentation du Yoté](https://www.youtube.com/watch?v=S8DheRNy3PU)
- [Jouer au Yoté sur Dagaz](https://dagazproject.github.io/checkers-like/yote.htm)
- [Documentation Java — W3Schools](https://www.w3schools.com/java/)
- [Tutoriel Swing — Oracle](https://docs.oracle.com/javase/tutorial/uiswing/)

© 2026 
