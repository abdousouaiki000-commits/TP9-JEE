# 📘 TP 9 – Authentification en mémoire avec Spring Security

## 🎯 Objectif

Mettre en place un système d’authentification avec Spring Security en utilisant des utilisateurs en mémoire et sécuriser l’accès aux routes selon les rôles.

---

## 🧰 Technologies

Java, Spring Boot, Spring Security, Thymeleaf, Maven

---

## 📁 Structure du projet

ma.fstg.security
├── SecurityDemoAppApplication.java
├── config/SecurityConfig.java
├── web/HomeController.java
├── web/AuthController.java
└── resources
  ├── templates/login.html
  └── application.properties

---

## 🔐 Configuration de sécurité

### Utilisateurs

* admin / 1234 → rôle ADMIN
* user / 1111 → rôle USER

### Règles d’accès

* /admin/** → ADMIN uniquement
* /user/** → USER et ADMIN
* / → authentification obligatoire

---

## ▶️ Lancement

1. Exécuter l’application
2. Accéder à : http://localhost:8082/login

---

## 🧪 Tests & Validation

### 1. Page de login

✔️ Vérifier que la page personnalisée s’affiche

📸 Capture :
![img.png](img.png)

---

### 2. Test USER

* login : user / 1111

✔️ Accès autorisé : /user/dashboard
❌ Accès refusé : /admin/dashboard

📸 Capture :
![img_1.png](img_1.png)
![img_2.png](img_2.png)

---

### 3. Test ADMIN

* login : admin / 1234

✔️ Accès : /admin/dashboard
✔️ Accès : /user/dashboard



---

### 4. Test Logout

✔️ Accès : /logout
✔️ Redirection vers login


---

## ✅ Résultat

* Authentification fonctionnelle ✔️
* Gestion des rôles correcte ✔️
* Page login personnalisée ✔️
* Sécurité des routes respectée ✔️

---

## ⚠️ Remarque

Les mots de passe utilisent {noop} → uniquement pour test
En production → utiliser BCrypt

---

## 👨‍💻 Auteur

Nom : souaiki abderrahmane
Filière : SIR
Établissement : FST
