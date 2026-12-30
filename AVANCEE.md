# AVANCEE

*Je complète cette section au fil du projet : pour chaque étape, le problème rencontré, la solution retenue et la raison de mon choix.*
<br><br>

## Arborescence finale

arcadock/
├── compose.yaml
├── .env                  (jamais versionné)
├── .gitignore
├── README.md
├── nginx/
│   ├── Dockerfile
│   ├── conf.d/default.conf
│   └── html/index.html
├── game/
│   ├── Dockerfile
│   └── src/Main.java
├── monitoring/
│   ├── prometheus/prometheus.yml
│   ├── prometheus/alerts.yml
│   └── grafana/
│       ├── provisioning/
│       └── dashboards/
├── scripts/backup.sh
└── .github/workflows/deploy.yml

### Rappel de la construction du projet :

- Première page servie par Nginx
- Jeu jouable dans le navigateur
- Supervision et alertes
- Sécurisation
- Mise en ligne
- Déploiement automatisé


## Ressources

|Liens de ressources | Description de contenu |
|-|-|
| [Ressource](https://hub.docker.com/_/nginx), [Ressource](https://www.stephane-robert.info/docs/conteneurs/images-conteneurs/ecrire-dockerfile/#workdir--fixer-le-r%C3%A9pertoire-de-travail) | Édition d'un Dockerfile pour mon image Nginx, selon le modèle de la documentation officielle (dockerhub), ainsi que le build + lancement de mon image, qui inclus une page de test pour le moment. Au même niveau que mon Dockerfile (`docker build -t mon_image . && docker run -d -p 8090:80 mon_image`) |