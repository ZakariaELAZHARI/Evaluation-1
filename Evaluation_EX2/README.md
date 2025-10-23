# Projet de Gestion des Employés

Ce projet est une application Spring Boot pour la gestion des employés et leurs tâches.

## Prérequis

- JDK 21 (minimum JDK 17)
- MySQL 8.0 ou plus
- Maven (inclus via le wrapper)

## Installation

1. Installer le JDK :
   - Téléchargez et installez JDK 21 depuis [Adoptium](https://adoptium.net/)
   - Configurez JAVA_HOME :
     - Windows : 
       ```powershell
       setx JAVA_HOME "C:\Program Files\Eclipse Adoptium\jdk-21.0.1.12-hotspot"
       setx PATH "%PATH%;%JAVA_HOME%\bin"
       ```
     - Linux/Mac :
       ```bash
       export JAVA_HOME=/path/to/jdk
       export PATH=$JAVA_HOME/bin:$PATH
       ```

2. Configurer la base de données :
   - Installez MySQL 8.0
   - La base de données sera créée automatiquement au démarrage
   - Par défaut : 
     - URL : jdbc:mysql://localhost:3306/base2
     - Utilisateur : root
     - Mot de passe : (vide)
   
   Pour personnaliser, définissez les variables d'environnement :
   - MYSQL_HOST (défaut: localhost)
   - MYSQL_PORT (défaut: 3306)
   - MYSQL_DATABASE (défaut: base2)
   - MYSQL_USER (défaut: root)
   - MYSQL_PASSWORD (défaut: vide)

## Compilation et tests

Utilisez le wrapper Maven inclus :

```bash
# Windows
.\mvnw clean install

# Linux/Mac
./mvnw clean install
```

## Structure du projet

- `src/main/java/ma/projet/` : Code source
  - `classes/` : Entités (Employee, Task, etc.)
  - `service/` : Services métier
  - `dao/` : Interfaces DAO
  - `util/` : Classes utilitaires
- `src/test/java/` : Tests unitaires