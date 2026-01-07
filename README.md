# 🧩 ToDo App — Gestione Attività con Spring Boot

Un'applicazione web per gestire attività (*task*) in modo semplice e intuitivo.  
Costruita con **Spring Boot**, **Thymeleaf**, **Bootstrap** e **MySQL Database**.

Il progetto è stato sviluppato per mostrare competenze in:
- 🧱 Progettazione architetturale **MVC**
- ⚙️ Uso di **Spring Boot** e **Thymeleaf**
- 💾 Gestione CRUD e persistenza con **JPA / MySQL**
- 🎨 Attenzione a UX/UI con **Bootstrap**
- 💡 Integrazione **JavaScript** per funzionalità front-end (orologio, dark mode, badge numerici)

---

## 🚀 Funzionalità Principali

✅ Creazione di nuovi task  
📋 Visualizzazione dei task da completare  
✅ Visualizzazione dei task completati in una pagina separata  
🔁 Possibilità di segnare un task come completo / incompleto  
🗑️ Eliminazione dei task  
🌙 Modalità chiara / scura (dark mode switch)  
🕓 Orologio dinamico nel footer  
🔢 Badge numerici nella navbar per vedere quanti task sono completi o incompleti  

---

## 🧠 Architettura del progetto

**Struttura del progetto (principali cartelle):**

todoApp/
├── src/
│ ├── main/
│ │ ├── java/com/example/todoApp/
│ │ │ ├── controller/ # Controller MVC (ViewController)
│ │ │ ├── model/ # Entità Task
│ │ │ ├── repository/ # Interfacce JPA
│ │ │ ├── service/ # Logica di business
│ │ │ └── TodoAppApplication.java
│ │ ├── resources/
│ │ │ ├── static/ # CSS e JS
│ │ │ ├── templates/ # File HTML Thymeleaf
│ │ │ │ ├── fragments/ # Layout condivisi (navbar, footer, ecc.)
│ │ │ │ ├── tasks.html
│ │ │ │ ├── completedTask.html
│ │ │ │ └── createTask.html
│ │ │ └── application.properties
│ └── test/
├── pom.xml
└── README.md


---

## ⚙️ Tecnologie Utilizzate

| Tecnologia | Descrizione |
|-------------|-------------|
| **Java 22** | Linguaggio principale |
| **Spring Boot** | Framework per sviluppo backend |
| **Spring Data JPA** | Accesso e gestione del database |
| **MySQL** | Database relazionale persistente |
| **Thymeleaf** | Template engine per le pagine HTML |
| **Bootstrap 5** | Stile e componenti front-end |
| **Maven** | Gestione dipendenze e build |
| **GitHub** | Versionamento del codice |

---

## 🧰 Come eseguire il progetto

### 1️⃣ Clona il repository

git clone https://github.com/TUO-USERNAME/todoApp.git

 ### 2️⃣ Importa in IntelliJ o Eclipse

Apri la cartella del progetto come progetto Maven.

### 3️⃣ Configura il database

Nel file application.properties imposta le tue credenziali MySQL:

spring.datasource.url=jdbc:mysql://localhost:3306/todoapp
spring.datasource.username=tuo_username
spring.datasource.password=la_tua_password
spring.jpa.hibernate.ddl-auto=update

### 4️⃣ Avvia l’app
mvn spring-boot:run

Oppure esegui la classe TodoAppApplication.java.

### 5️⃣ Apri il browser

👉 http://localhost:8080/tasks
