# TP6 – Service Banque en CORBA

**Environnement :** JDK 8, IntelliJ IDEA, Maven, Git.

## Étape 1 – Environnement

Vérification du JDK 8 (`java -version`) et de `idlj`.

![Environnement](images/01_environnement.png)

## Étape 2 – Serveur

### Fichier Banque.idl

Définition du module `corbaBanque`, de la struct `Compte`, du typedef `tabComptes` et de l'interface `IBanqueRemote` avec ses six méthodes.

![Banque.idl](images/02a_banque_idl.png)

### Compilation IDL

```powershell
cd src
idlj -fall -v Banque.idl
```

![Compilation IDL serveur](images/02_idlj_serveur.png)

La compilation a généré le package `corbaBanque` (stub, skeleton, helpers).

### Servant, JNDI et serveur

- `BanqueImpl` hérite de `IBanqueRemotePOA` et contient le code des six opérations.
- `jndi.properties` indique l'adresse de l'annuaire (`iiop://localhost:900`).
- `BanqueServer` initialise l'ORB et le POA, publie le servant sous le nom `BK`, puis attend les clients.

![BanqueImpl](images/02c_banqueimpl.png)
![BanqueServer](images/02e_banqueserver.png)

## Étape 3 – Client

Copie de `Banque.idl` et `jndi.properties` dans le projet client, puis recompilation.

Première tentative : erreur car la commande a été lancée depuis la racine du projet.

![Erreur](images/03_client_erreur_idlj.png)

Correction : se placer dans `src` avant de lancer `idlj`.

![cd src](images/03_client_cd_src.png)

`BanqueClient` récupère la référence avec `lookup("BK")`, crée le stub avec `narrow`, puis appelle chaque méthode.

![BanqueClient](images/03c_banqueclient.png)

## Étape 4 – Exécution

Ordre : annuaire, serveur, client.

1. Annuaire `tnameserv`

![tnameserv](images/04a_tnameserv.png)

2. Serveur `BanqueServer`

![Serveur](images/04b_serveur.png)

3. Client `BanqueClient`

![Client](images/04c_client.png)

