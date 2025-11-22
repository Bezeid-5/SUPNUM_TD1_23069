# Documentation du Service SOAP - Gestion des Serveurs

## Vue d'ensemble

Ce service SOAP permet de gérer et de monitorer un ensemble de serveurs dans un data center. Il expose toutes les fonctionnalités de gestion de serveurs via le protocole SOAP (Simple Object Access Protocol).

## Informations de base

- **Namespace URI**: `http://supnum.td1/soap`
- **URL du service**: `http://localhost:8080/ws`
- **WSDL**: `http://localhost:8080/ws/servers.wsdl`
- **Port Type**: `ServersPort`
- **Style**: Document/Literal

## Opérations disponibles

Le service expose les opérations suivantes :

1. **createServer** - Créer un nouveau serveur
2. **getServer** - Récupérer un serveur par son ID
3. **getAllServers** - Lister tous les serveurs
4. **getServerStatus** - Récupérer le statut d'un serveur
5. **renameServer** - Renommer un serveur
6. **startServer** - Démarrer un serveur (mettre le statut à `true`)
7. **stopServer** - Arrêter un serveur (mettre le statut à `false`)
8. **deleteServer** - Supprimer un serveur (un serveur en cours d'exécution ne peut pas être supprimé)

## Structure des données

### Type Server

```xml
<server>
    <id>long</id>
    <name>string</name>
    <ipAddress>string</ipAddress>
    <status>boolean</status>
</server>
```

## Détails des opérations

### 1. createServer

Crée un nouveau serveur avec un nom et une adresse IP. Le statut est initialisé à `false` par défaut.

**Requête**:
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:createServerRequest>
            <tns:name>Serveur Web Principal</tns:name>
            <tns:ipAddress>192.168.1.100</tns:ipAddress>
        </tns:createServerRequest>
    </soap:Body>
</soap:Envelope>
```

**Réponse**:
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:createServerResponse>
            <tns:server>
                <tns:id>1</tns:id>
                <tns:name>Serveur Web Principal</tns:name>
                <tns:ipAddress>192.168.1.100</tns:ipAddress>
                <tns:status>false</tns:status>
            </tns:server>
        </tns:createServerResponse>
    </soap:Body>
</soap:Envelope>
```

### 2. getServer

Récupère les informations d'un serveur par son ID.

**Requête**:
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:getServerRequest>
            <tns:id>1</tns:id>
        </tns:getServerRequest>
    </soap:Body>
</soap:Envelope>
```

**Réponse**:
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:getServerResponse>
            <tns:server>
                <tns:id>1</tns:id>
                <tns:name>Serveur Web Principal</tns:name>
                <tns:ipAddress>192.168.1.100</tns:ipAddress>
                <tns:status>true</tns:status>
            </tns:server>
        </tns:getServerResponse>
    </soap:Body>
</soap:Envelope>
```

### 3. getAllServers

Récupère la liste de tous les serveurs.

**Requête**:
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:getAllServersRequest/>
    </soap:Body>
</soap:Envelope>
```

**Réponse**:
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:getAllServersResponse>
            <tns:servers>
                <tns:id>1</tns:id>
                <tns:name>Serveur Web Principal</tns:name>
                <tns:ipAddress>192.168.1.100</tns:ipAddress>
                <tns:status>true</tns:status>
            </tns:servers>
            <tns:servers>
                <tns:id>2</tns:id>
                <tns:name>Serveur Base de Données</tns:name>
                <tns:ipAddress>192.168.1.101</tns:ipAddress>
                <tns:status>false</tns:status>
            </tns:servers>
        </tns:getAllServersResponse>
    </soap:Body>
</soap:Envelope>
```

### 4. getServerStatus

Récupère uniquement le statut (true/false) d'un serveur.

**Requête**:
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:getServerStatusRequest>
            <tns:id>1</tns:id>
        </tns:getServerStatusRequest>
    </soap:Body>
</soap:Envelope>
```

**Réponse**:
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:getServerStatusResponse>
            <tns:status>true</tns:status>
        </tns:getServerStatusResponse>
    </soap:Body>
</soap:Envelope>
```

### 5. renameServer

Renomme un serveur existant.

**Requête**:
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:renameServerRequest>
            <tns:id>1</tns:id>
            <tns:newName>Serveur Web Principal - Renommé</tns:newName>
        </tns:renameServerRequest>
    </soap:Body>
</soap:Envelope>
```

**Réponse**:
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:renameServerResponse>
            <tns:server>
                <tns:id>1</tns:id>
                <tns:name>Serveur Web Principal - Renommé</tns:name>
                <tns:ipAddress>192.168.1.100</tns:ipAddress>
                <tns:status>true</tns:status>
            </tns:server>
        </tns:renameServerResponse>
    </soap:Body>
</soap:Envelope>
```

### 6. startServer

Démarre un serveur (met son statut à `true`).

**Requête**:
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:startServerRequest>
            <tns:id>1</tns:id>
        </tns:startServerRequest>
    </soap:Body>
</soap:Envelope>
```

**Réponse**:
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:startServerResponse>
            <tns:server>
                <tns:id>1</tns:id>
                <tns:name>Serveur Web Principal</tns:name>
                <tns:ipAddress>192.168.1.100</tns:ipAddress>
                <tns:status>true</tns:status>
            </tns:server>
        </tns:startServerResponse>
    </soap:Body>
</soap:Envelope>
```

### 7. stopServer

Arrête un serveur (met son statut à `false`).

**Requête**:
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:stopServerRequest>
            <tns:id>1</tns:id>
        </tns:stopServerRequest>
    </soap:Body>
</soap:Envelope>
```

**Réponse**:
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:stopServerResponse>
            <tns:server>
                <tns:id>1</tns:id>
                <tns:name>Serveur Web Principal</tns:name>
                <tns:ipAddress>192.168.1.100</tns:ipAddress>
                <tns:status>false</tns:status>
            </tns:server>
        </tns:stopServerResponse>
    </soap:Body>
</soap:Envelope>
```

### 8. deleteServer

Supprime un serveur. **Important**: Un serveur en cours d'exécution (statut = `true`) ne peut pas être supprimé.

**Requête**:
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:deleteServerRequest>
            <tns:id>1</tns:id>
        </tns:deleteServerRequest>
    </soap:Body>
</soap:Envelope>
```

**Réponse**:
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:deleteServerResponse>
            <tns:success>true</tns:success>
        </tns:deleteServerResponse>
    </soap:Body>
</soap:Envelope>
```

## Utilisation du service

### Accès au WSDL

Le fichier WSDL est accessible à l'adresse suivante :
```
http://localhost:8080/ws/servers.wsdl
```

### Test avec SoapUI

1. Ouvrir SoapUI
2. Créer un nouveau projet SOAP
3. Entrer l'URL du WSDL : `http://localhost:8080/ws/servers.wsdl`
4. SoapUI générera automatiquement les requêtes pour toutes les opérations
5. Remplir les paramètres et exécuter les requêtes

### Test avec cURL

Exemple de requête pour créer un serveur :

```bash
curl -X POST http://localhost:8080/ws \
  -H "Content-Type: text/xml; charset=utf-8" \
  -H "SOAPAction: \"\"" \
  -d '<?xml version="1.0" encoding="UTF-8"?>
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
               xmlns:tns="http://supnum.td1/soap">
    <soap:Body>
        <tns:createServerRequest>
            <tns:name>Serveur Test</tns:name>
            <tns:ipAddress>192.168.1.50</tns:ipAddress>
        </tns:createServerRequest>
    </soap:Body>
</soap:Envelope>'
```

### Test avec Postman

1. Créer une nouvelle requête POST
2. URL : `http://localhost:8080/ws`
3. Headers :
   - `Content-Type: text/xml; charset=utf-8`
   - `SOAPAction: ""`
4. Body : Sélectionner "raw" et coller la requête SOAP XML

## Gestion des erreurs

Le service peut retourner des erreurs SOAP Fault dans les cas suivants :

### Serveur non trouvé

```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
    <soap:Body>
        <soap:Fault>
            <faultcode>soap:Server</faultcode>
            <faultstring>Serveur non trouvé avec l'id: 999</faultstring>
        </soap:Fault>
    </soap:Body>
</soap:Envelope>
```

### Tentative de suppression d'un serveur en cours d'exécution

Si vous tentez de supprimer un serveur dont le statut est `true`, une exception sera levée.

### Erreur de validation

Les erreurs de validation (champs manquants, formats invalides) seront également retournées sous forme de SOAP Fault.

## Architecture

Le service SOAP suit une architecture en couches :

1. **Endpoint Layer** (`ServerEndpoint`) : Reçoit les requêtes SOAP et les transforme en appels de service
2. **Service Layer** (`ServerService`) : Contient la logique métier
3. **Repository Layer** (`ServerRepository`) : Gère l'accès aux données
4. **Entity Layer** (`ServerEntity`) : Représente les entités JPA

## Schéma XSD

Le schéma XSD complet est disponible dans `src/main/resources/servers.xsd`. Il définit :
- Le type complexe `server`
- Toutes les requêtes (Request)
- Toutes les réponses (Response)

## Notes techniques

- Le service utilise Spring Web Services (Spring-WS)
- Les modèles Java sont générés à partir du schéma XSD avec JAXB
- Le service est configuré pour utiliser le style Document/Literal
- Le namespace utilisé est `http://supnum.td1/soap`
- Le service écoute sur le chemin `/ws/*`

## Démarrage du service

Pour démarrer le service :

```bash
cd server-management
./mvnw.cmd spring-boot:run
```

Le service sera accessible sur `http://localhost:8080/ws` une fois démarré.

## Contraintes métier

1. **Création de serveur** : Le statut est toujours initialisé à `false` lors de la création
2. **Suppression** : Un serveur avec `status = true` ne peut pas être supprimé
3. **Adresse IP unique** : Chaque serveur doit avoir une adresse IP unique
4. **Nom unique** : Chaque serveur doit avoir un nom unique

