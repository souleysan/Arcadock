# Arcadock
 
**Une petite plateforme d’arcade conteneurisée : un jeu Java jouable dans le navigateur, surveillé (et sécurisé - on verra plus tard).** <br><br>

## Pourquoi ce projet
 
J’ai de bonnes bases avec Docker Compose et je veux aller plus loin en menant un projet complet, de la première page servie jusqu’à la mise en ligne. Le jeu est un prétexte concret : Mon objectif est d’apprendre à construire, exploiter et protéger le serveur qui l’héberge. <br><br>
 
## Ce que je construis
 
- Un serveur **Nginx** en reverse proxy, comme porte d’entrée du site.
- Une application **Java** accessible depuis le navigateur grâce à **ttyd**.
- Une supervision avec **Prometheus**, **Grafana**, **cAdvisor** et **node_exporter**.
- Un déploiement en ligne en HTTPS, avec des accès différenciés selon les personnes - **Plus tard**. <br><br>
 
```
Navigateur → Nginx (reverse proxy) ─┬→ site web
                                    ├→ jeu Java (ttyd)
                                    └→ Grafana → Prometheus → cAdvisor, node_exporter
```
<br><br>
## Les compétences que je veux travailler
 
| Domaine | En pratique |
|---|---|
| Conteneurisation | Dockerfile, Docker Compose, volumes, réseaux |
| Réseau et web | Reverse proxy, WebSockets, DNS, TLS |
| Observabilité | Métriques, tableaux de bord, alertes |
| Exploitation | Sauvegarde, restauration, déploiement automatisé |
| Sécurité | Utilisateurs non-root, réseaux séparés, gestion des secrets, scan d’images, durcissement SSH |
 <br><br>
 
## Mes contraintes
 
Je vise un projet **entièrement gratuit**, avec des outils et des services accessibles sans abonnement. Cela m’oblige à faire des choix en tenant compte de ressources limitées.

<br><br>

## Avancement
 
Le projet démarre. Les compétences et fonctionnalités ci-dessus sont mes objectifs.
 
- Première page servie par Nginx
- Jeu jouable dans le navigateur
- Supervision et alertes
- Sécurisation
- Mise en ligne
- Déploiement automatisé

<br><br>

## Mes choix et ce que j’ai appris

Cette section sera réservée au fichier [AVANCEE.md](./AVANCEE.md) du répo. 