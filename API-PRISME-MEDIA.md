# API Prisme Media – Backend

Backend adapté à la plateforme vidéo d’actualité Prisme Media : vidéos (YouTube puis AWS), articles, recherche.

## Vidéos

- **GET** `/api/videos` – Liste des vidéos
- **GET** `/api/videos/latest` – 10 dernières vidéos
- **GET** `/api/videos/trending` – Vidéos tendances (dernières)
- **GET** `/api/videos/search?q=...` – Recherche par titre ou catégorie
- **GET** `/api/videos/{id}` – Détail d’une vidéo (id numérique)
- **GET** `/api/videos/category/{category}` – Par catégorie
- **POST** `/api/videos` – Créer une vidéo (body: `Video` JSON)
- **PUT** `/api/videos/{id}` – Modifier
- **DELETE** `/api/videos/{id}` – Supprimer
- **POST** `/api/videos/sync/youtube` – Synchroniser depuis YouTube (voir ci‑dessous)

Format de réponse (aligné frontend `VideoProps`) :  
`id` (string), `title`, `thumbnail`, `duration`, `category`, `date` (ex. "il y a 2 heures"), `views` (ex. "125K"), `description`, `videoUrl`, `storageType` ("YOUTUBE" | "AWS").

## Synchronisation YouTube

Pour alimenter la plateforme avec des vidéos YouTube (avant passage à AWS) :

1. Créer une clé API **YouTube Data API v3** (Google Cloud Console).
2. Définir la variable d’environnement **`YOUTUBE_API_KEY`** (ou `youtube.api-key` dans `application.properties`).
3. Appeler **POST** `/api/videos/sync/youtube` avec un body JSON :
   - **Par playlist** : `{ "playlistId": "ID_DE_LA_PLAYLIST" }`
   - **Par chaîne** : `{ "channelId": "ID_DE_LA_CHAINE" }`  
   (la playlist "uploads" de la chaîne sera utilisée)

Les vidéos sont enregistrées en base avec `storageType=YOUTUBE` et `videoUrl` en `https://www.youtube.com/embed/{videoId}`. Les doublons (même `externalId`) ne sont pas créés.

## Articles

- **GET** `/api/articles` – Liste
- **GET** `/api/articles/latest` – Derniers
- **GET** `/api/articles/{id}` – Détail
- **GET** `/api/articles/category/{category}` – Par catégorie
- **POST** `/api/articles` – Créer
- **PUT** `/api/articles/{id}` – Modifier
- **DELETE** `/api/articles/{id}` – Supprimer

Format de réponse : aligné sur le frontend (`id` string, `date` formatée, `views` en "125K", `tags` tableau, etc.).

## Évolution vers AWS

Le modèle `Video` comporte déjà un champ `storageType` (`YOUTUBE` | `AWS`). Pour une architecture plus robuste avec AWS :

- Ajouter un service (ex. S3 + CloudFront ou MediaConvert) pour stocker/servir les vidéos.
- Renseigner `videoUrl` avec l’URL CloudFront/S3 et `storageType=AWS` pour les contenus hébergés côté AWS.
- La synchro YouTube peut rester en place pour certaines sources ; les nouvelles vidéos uploadées pourront être en `AWS` uniquement.
