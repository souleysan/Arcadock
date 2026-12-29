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