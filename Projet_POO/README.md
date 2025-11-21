# Projet POO — Documentation

Ce README décrit l’organisation complète du projet **POO (Programmation Orientée Objet)** contenu dans le dossier `poo_tpl`.  
Il explique la structure, le rôle de chaque dossier, les dépendances, ainsi que les commandes pour compiler et exécuter l'application.

---

##  Structure générale

Le projet utilise une architecture Java organisée autour de trois grands axes :

- **Automates** → logique métier (Conway, Immigration, Schelling…)
- **Simulateurs** → exécution et affichage via `GUISimulator`
- **Bibliothèques** → fichiers `.jar` nécessaires (GUI, JUnit)

---

##  Description des principaux dossiers

### **1. `src/` — Code source Java**

Répertoire principal contenant tout le code Java du projet.

#### Sous-dossier `automates/`

Contient les différentes implémentations d'automates :

- **`Automate.java`** — Interface commune
- **`AutomateAbstrait.java`** — Classe abstraite gérant :
  - la copie de grille  
  - le redémarrage (`restart`)  
  - l’accès aux états  
- **`Conway.java`** — Jeu de la vie classique  
- **`Immigration.java`** — Automate multi-états avec règles spécifiques  
- **`Schelling.java`** — Modèle de ségrégation  

Des sous-dossiers peuvent contenir les tests liés à chaque automate.

---

### **2. `lib/` — Bibliothèques externes**

Ce dossier contient tous les `.jar` nécessaires à la compilation et à l’exécution du projet :

- **`gui.jar`** → fourni par l’enseignant, gère l’affichage graphique  
- **`junit-4.13.2.jar`** → framework de tests unitaires  
- **`hamcrest-core-1.3.jar`** → dépendance de JUnit  

---

### **3. `bin/` — Fichiers compilés**

Tous les `.class` sont générés automatiquement ici après compilation via :

```bash
make
