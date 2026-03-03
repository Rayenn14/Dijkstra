# 🗺️ Dijkstra & Modélisation de Graphes - Java

Ce projet consiste en l'implémentation de l'algorithme de Dijkstra pour la recherche du plus court chemin, accompagnée d'une modélisation robuste et flexible de différentes structures de graphes orientés et valués en Java.

## 🎯 Objectifs du Projet
* **Algorithmique** : Coder l'algorithme de Dijkstra de manière optimisée en utilisant une file de priorité (`PriorityQueue`).
* **Conception Orientée Objet** : Mettre en œuvre différentes représentations internes d'un graphe tout en respectant une interface commune (`IGraphe`).
* **Traitement de données** : Créer un importateur capable de lire et de parser des fichiers textes pour instancier les graphes dynamiquement.

## 🛠 Structures de Données Implémentées
Le projet explore quatre manières différentes de stocker et manipuler un graphe en mémoire, chacune optimisée pour des cas d'usage spécifiques :

1.  **GrapheMAdj (Matrice d'Adjacence)** : Utilisation d'un tableau à deux dimensions (`int[][]`). Idéal pour les graphes denses où la vérification de l'existence d'un arc doit être immédiate.
2.  **GrapheLAdj (Liste d'Adjacence classique)** : Utilisation de `Map<String, List<Arc>>`. C'est le compromis parfait entre l'espace mémoire et la rapidité de parcours des successeurs.
3.  **GrapheLArcs (Liste d'Arcs)** : Utilisation d'une simple `List<Arc>` et d'un `Set<String>` pour les sommets. Utile pour itérer rapidement sur l'ensemble des arêtes du graphe.
4.  **GrapheHHAdj (Double HashMap)** : Utilisation de `Map<String, Map<String, Integer>>`. Cette structure permet un accès, une insertion et une suppression en temps constant $O(1)$.

## 🚀 Fonctionnalités Clés
* **Interface `IGraphe`** : Définit les contrats d'ajout/suppression de sommets et d'arcs, garantissant l'interchangeabilité des implémentations.
* **Algorithme de Dijkstra** : Calcule les distances minimales et stocke les chemins optimaux depuis un sommet source vers tous les autres sommets accessibles.
* **Import/Export** : Classe `GraphImporter` permettant de charger des graphes depuis des fichiers, avec gestion rigoureuse des exceptions (`IllegalArgumentException`, `IOException`).
* **Parsing de chaînes** : Méthode utilitaire `peupler` permettant de générer un graphe rapidement depuis un format texte structuré (ex: `"A-B(5), A-C(10)"`).

## 💻 Exemple d'utilisation (Algorithme)
L'algorithme de Dijkstra prend en entrée un graphe constant (`IGrapheConst`), un sommet source, et peuple deux `Map` pour stocker les distances et les prédécesseurs :

```java
Map<String, Integer> dist = new HashMap<>();
Map<String, String> prev = new HashMap<>();
Dijkstra.dijkstra(monGraphe, "A", dist, prev);
