# 📚 ShelfMate

Aplicație de gestiune a unei biblioteci, dezvoltată în Java, cu persistență în bază de date MySQL.

---

## Descriere

Aplicația simulează funcționarea unei biblioteci digitale. Permite gestionarea cărților fizice și audio, a clienților, angajaților și autorilor, precum și a operațiunilor de împrumut, returnare, cumpărare și recenzare a cărților.

Toate datele sunt stocate într-o bază de date MySQL (găzduită pe Railway), iar fiecare acțiune importantă este înregistrată automat într-un fișier de audit CSV.

---

## ⚡ Funcționalități

- Adăugare autori, cărți fizice și audio
- Înregistrare clienți (standard și premium ✨) și angajați
- Împrumut și returnare cărți (cu calcul penalizare pentru întârziere)
- Cumpărare cărți (cu reducere 20% pentru clienți premium)
- Adăugare și vizualizare recenzii cu rating ⭐
- Vizualizare împrumuturi active și restante
- Afișare angajați cu bonus de vechime
- Audit automat al acțiunilor în `audit.csv`

---

## 🛠️ Tehnologii folosite

- Java (OOP, moștenire, interfețe, colecții, Singleton)
- MySQL — bază de date relațională
- JDBC — conexiune Java ↔ MySQL
- Railway — hosting bază de date

---

## 📁 Structura proiectului

```
src/
└── biblioteca/
    ├── audit/          # AuditService — logging în CSV
    ├── main/           # Main — meniu interactiv
    ├── model/
    │   ├── carte/      # Carte, CarteFizica, CarteAudio
    │   ├── enums/      # TipOpera
    │   ├── persoana/   # Persoana, Client, Angajat, Autor
    │   ├── recenzie/   # Recenzie
    │   └── tranzactii/ # Comanda, Imprumut
    ├── repository/     # CRUD pentru fiecare entitate + DatabaseConnection
    └── service/        # BibliotecaService — logica aplicației
```

---

## 🔐 Configurare bază de date

Conexiunea la baza de date se face prin fișierul `src/main/resources/db.properties` (neinclus în repository din motive de securitate).

Creează fișierul local după modelul `db.properties.example`:

```properties
db.url=jdbc:mysql://host:port/dbname
db.username=your_username
db.password=your_password
```

---

## 🚀 Rulare

1. Clonează repository-ul
2. Creează `db.properties` cu credențialele tale
3. Rulează `Main.java` din IntelliJ IDEA
4. Interacționează cu aplicația prin meniul din consolă
