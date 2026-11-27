# TP4 – From Class Diagrams to Java

Projet Maven conforme aux consignes du TP4 (Java 17, JUnit 5).

## Structure
- `library-model.puml` : modèle du domaine (Part A)
- `library-design.puml` : diagramme de conception avec navigabilité et opérations (Part B)
- `src/main/java/library/model/` : implémentation Java (Part C)
- `src/test/java/library/model/ModelTest.java` : tests unitaires (Part D et scénario de la Part E)
- `object-diagram.puml` : diagramme d'objets (Part E)

## Exécuter les tests
Avec JDK 17+ et Maven :

```bash
mvn test
```

## Générer les PNG PlantUML
Avec PlantUML installé :

```bash
plantuml -tpng library-model.puml library-design.puml object-diagram.puml
```

## Publier sur Git
```bash
git init
git add .
git commit -m "Add TP4 library model and tests"
git branch -M main
git remote add origin URL_DU_DEPOT
git push -u origin main
```

Remplacer `URL_DU_DEPOT` par l'URL de votre dépôt GitHub/GitLab.
