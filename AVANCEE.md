# AVANCEE

*Je complète cette section au fil du projet : pour chaque étape, le problème rencontré, la solution retenue et la raison de mon choix.*
<br><br>

### Rappel de la construction du projet :

- Première page servie par Nginx
- Jeu jouable dans le navigateur
- Supervision et alertes
- Sécurisation
- Mise en ligne
- Déploiement automatisé

<br>

## Ressources

| Liens de ressources | Description de contenu |
|-|-|
| [Ressource](https://hub.docker.com/_/nginx), [Ressource](https://www.stephane-robert.info/docs/conteneurs/images-conteneurs/ecrire-dockerfile/#workdir--fixer-le-r%C3%A9pertoire-de-travail) | Édition d'un Dockerfile pour mon image Nginx, selon le modèle de la documentation officielle (dockerhub), ainsi que le build + lancement de mon image, qui inclus une page de test pour le moment. Au même niveau que mon Dockerfile (`docker build -t mon_image:tag . (car meme répertoire que le Dockerfile) && docker run -d -p 8090:80 mon_image`) |
| Aucune ressource | Création du src/nginx/compose.yml suivant les informaitons de l'image construite. Attention à l'import de l'image, le nom de celui-ci pourra changer. Lancement, une fois dans le meme répertoire que le compose, avec un `docker compose up -d` |
| [Ressource](https://docs.docker.com/reference/dockerfile/#arg) | Composition du [Dockerfile](./src/game/Dockerfile) du jeu Devine-mot selon la ressource donnée. Énormement de difficultés à construire ce fichier... J'avais une vision très brute, dans le sens où : "chaque composant doit prendre son origine d'une image". Par ce cheminement j'ai omis les étapes primaires de l'objectif final, à savoir : compiler/éxecuter le jeu (/JDK et /JRE) ; au lieu de devoir penser en priorité à l'environnement. **Attention à bien segmenter les objectifs et se poser les bonnes questions à l'avenir !** |