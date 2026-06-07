# 🔓 LAB 12 — Validation du bypass de la détection de root Android avec Medusa

> **Objectif :** Découvrir comment utiliser Medusa (et, en alternative, Frida) pour neutraliser les mécanismes de détection de root d'une application Android de test dans un environnement autorisé, puis valider le comportement observé.

---

## 📖 Présentation

De nombreuses applications Android intègrent des mécanismes permettant de détecter si un appareil est rooté afin de limiter certaines fonctionnalités ou renforcer leur posture de sécurité.

Dans ce laboratoire, vous apprendrez à :

* préparer un environnement d'instrumentation Android ;
* utiliser **Medusa** pour appliquer un module de neutralisation de détection de root ;
* observer les mécanismes de détection mis en œuvre par une application de démonstration ;
* valider les résultats obtenus ;
* documenter méthodiquement les observations réalisées.

Un **plan B basé sur Frida** est également proposé lorsque Medusa n'est pas disponible.

---

## 🎯 Objectifs pédagogiques

À l'issue de ce laboratoire, vous serez capable de :

* Préparer un environnement Android compatible avec Frida ;
* Déployer et utiliser Medusa ;
* Comprendre les principaux mécanismes de détection de root ;
* Observer l'effet d'une instrumentation dynamique ;
* Valider les résultats obtenus dans une application de test ;
* Produire une documentation technique claire et structurée.

---

## ⚠️ Avertissement éthique et légal

Ce laboratoire est réalisé exclusivement dans un **cadre pédagogique et autorisé**.

### ✅ Autorisé

* Utiliser un appareil ou un émulateur dédié aux travaux pratiques ;
* Tester une application de démonstration prévue pour le laboratoire ;
* Observer les mécanismes de détection de root ;
* Documenter les résultats obtenus.

### ❌ Interdit

* Utiliser ces techniques contre des applications tierces sans autorisation ;
* Modifier ou perturber des applications réelles ;
* Manipuler des données appartenant à des tiers ;
* Réaliser des activités offensives hors périmètre.

---

## ⚙️ Prérequis

### Environnement

* Windows, macOS ou Linux ;
* Connexion Internet ;
* Droits administrateur ou sudo ;
* Python 3.8 ou supérieur ;
* pip ;
* Android Platform Tools (ADB).

### Appareil Android

* Android 8.0 ou supérieur recommandé ;
* Options développeur activées ;
* Débogage USB activé ;
* Câble USB ou émulateur Android.

### Outils

* Frida ;
* Frida Tools ;
* frida-server ;
* Medusa (si disponible) ;
* Application de démonstration intégrant une détection de root.

---

## 📂 Structure recommandée du projet

```text
LAB-12-Medusa/
├── captures/
├── preuves/
│   ├── installation/
│   ├── frida/
│   ├── medusa/
│   ├── validation/
│   └── plan_b/
├── scripts/
├── rapport_final.md
├── checklist_fin.md
└── README.md
```

---

# 🚀 Déroulement du laboratoire

## Étape 1 — Préparation de l'environnement

### Vérification de Python

```bash
python --version
pip --version
```

### Installation de Frida

```bash
pip install --upgrade frida frida-tools
```

Vérification :

```bash
frida --version
```

```bash
python -c "import frida; print(frida.__version__)"
```

### Vérification d'ADB

```bash
adb version
adb devices
```

Résultat attendu :

```text
device
```

---

## Étape 2 — Configuration de Frida

Identifier l'architecture Android :

```bash
adb shell getprop ro.product.cpu.abi
```

Déployer frida-server :

```bash
adb push frida-server /data/local/tmp/
adb shell chmod 755 /data/local/tmp/frida-server
```

Lancer le service :

```bash
adb shell "/data/local/tmp/frida-server -l 0.0.0.0"
```

Configurer les redirections :

```bash
adb forward tcp:27042 tcp:27042
adb forward tcp:27043 tcp:27043
```

Vérification :

```bash
frida-ps -Uai
```

---

## Étape 3 — Installation de Medusa

Installation depuis le dépôt :

```bash
git clone <DEPOT_MEDUSA>
cd Medusa
```

Installation des dépendances :

```bash
pip install -r requirements.txt
```

Vérification :

```bash
python medusa.py --help
```

ou

```bash
medusa --help
```

---

## Étape 4 — Comprendre la détection de root

Les applications Android peuvent détecter le root en vérifiant notamment :

* la présence de fichiers tels que `su` ou `busybox` ;
* certaines propriétés système ;
* l'exécution de commandes privilégiées ;
* des bibliothèques spécialisées de détection ;
* des appels natifs du système.

L'objectif du laboratoire est d'observer comment une instrumentation peut modifier ce comportement dans un environnement contrôlé.

---

## Étape 5 — Validation avec Medusa

Injection au lancement :

```bash
medusa --usb --spawn <package> --module root-bypass
```

ou :

```bash
python medusa.py --usb --spawn <package> --module root-bypass
```

Injection sur une application déjà lancée :

```bash
medusa --usb --attach <process> --module root-bypass
```

### Vérifications

* [ ] Injection réussie ;
* [ ] Journaux Medusa affichés ;
* [ ] Application fonctionnelle ;
* [ ] Comportement attendu observé.

---

## Étape 6 — Validation des résultats

Documenter :

### Avant instrumentation

* État initial de l'application ;
* Message affiché ;
* Capture d'écran.

### Après instrumentation

* Nouveau comportement observé ;
* Capture d'écran ;
* Journaux affichés ;
* Commentaires techniques.

---

## 🔄 Plan B : Frida

Si Medusa n'est pas disponible ou ne fonctionne pas correctement, une approche alternative utilisant Frida peut être étudiée afin d'atteindre le même objectif pédagogique.

### Vérifications à effectuer

* [ ] Frida connecté ;
* [ ] Scripts chargés ;
* [ ] Journaux générés ;
* [ ] Résultat observé.

---

## 📁 Collecte des preuves

Structure recommandée :

```text
preuves/
├── installation/
├── frida/
├── medusa/
├── validation/
└── plan_b/
```

Chaque élément doit contenir :

* captures d'écran ;
* commandes exécutées ;
* résultats observés ;
* commentaires d'analyse.

---

## 📋 Livrables attendus

### Rapport final

* `rapport_final.md`

### Checklist

* `checklist_fin.md`

### Preuves

* captures d'écran ;
* sorties de commandes ;
* journaux d'exécution ;
* observations.

---

## 📝 Rapport final

Le rapport devra comporter les sections suivantes :

### Informations générales

* Application testée ;
* Date ;
* Auditeur.

### Méthodologie

* Préparation de l'environnement ;
* Configuration de Frida ;
* Utilisation de Medusa ;
* Validation des résultats.

### Résultats

* Observations avant instrumentation ;
* Observations après instrumentation ;
* Analyse des comportements observés.

### Difficultés rencontrées

* Problèmes techniques ;
* Solutions mises en œuvre.

### Conclusion

* Enseignements tirés ;
* Limites du laboratoire ;
* Perspectives d'approfondissement.

---

## ✅ Checklist de fin

### Conformité

* [ ] Toutes les étapes ont été réalisées ;
* [ ] Les preuves ont été collectées ;
* [ ] Le rapport est complet ;
* [ ] Les observations sont documentées.

### Respect du périmètre

* [ ] Environnement autorisé uniquement ;
* [ ] Aucune donnée réelle manipulée ;
* [ ] Aucun système tiers testé.

### Qualité du rapport

* [ ] Structure claire ;
* [ ] Captures pertinentes ;
* [ ] Documentation complète ;
* [ ] Conclusions justifiées.

---

## 📊 Barème (sur 20)

| Critère                        | Points |
| ------------------------------ | ------ |
| Préparation de l'environnement | 4      |
| Configuration Frida            | 4      |
| Utilisation de Medusa          | 4      |
| Validation des résultats       | 3      |
| Collecte des preuves           | 3      |
| Qualité du rapport             | 2      |
| **Total**                      | **20** |

---

## 🎓 Conclusion

Ce laboratoire vous a permis de découvrir les principes de l'instrumentation dynamique appliquée aux mécanismes de détection de root Android.

Vous avez appris à préparer un environnement adapté, à utiliser des outils spécialisés comme Medusa et Frida, à observer les résultats obtenus et à produire une documentation professionnelle.

Ces compétences constituent une base importante pour comprendre les mécanismes de protection des applications mobiles et les méthodes d'analyse utilisées lors d'évaluations de sécurité réalisées dans un cadre strictement autorisé.

---

### Auteur

**Cours :** Sécurité des applications mobiles
**Laboratoire :** LAB 12 — Validation du bypass de la détection de root Android avec Medusa
**Version :** 1.0
**Licence :** Usage pédagogique uniquement.
