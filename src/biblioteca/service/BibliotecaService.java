package biblioteca.service;

import biblioteca.audit.AuditService;
import biblioteca.model.carte.Carte;
import biblioteca.model.carte.CarteAudio;
import biblioteca.model.carte.CarteFizica;
import biblioteca.model.persoana.Angajat;
import biblioteca.model.persoana.Autor;
import biblioteca.model.persoana.Client;
import biblioteca.model.recenzie.Recenzie;
import biblioteca.model.tranzactii.Comanda;
import biblioteca.model.tranzactii.Imprumut;
import biblioteca.repository.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

public class BibliotecaService {
    private TreeMap<String, CarteFizica> carteFizica;
    private TreeMap<String, CarteAudio> carteAudio;
    private List<Imprumut> imprumuturi;
    private List<Client> clienti;
    private List<Angajat> angajati;
    private List<Comanda> comenzi;
    private List<Recenzie> recenzii;
    private List<Autor> autori;

    public BibliotecaService() {
        this.carteFizica = new TreeMap<>();
        this.carteAudio = new TreeMap<>();
        this.imprumuturi = new ArrayList<>();
        this.clienti = new ArrayList<>();
        this.angajati = new ArrayList<>();
        this.comenzi = new ArrayList<>();
        this.recenzii = new ArrayList<>();
        this.autori = new ArrayList<>();

        try {
            this.clienti = ClientRepository.getInstance().readAll();
        } catch (Exception e) { System.out.println("Eroare incarcare clienti: " + e.getMessage()); }

        try {
            this.angajati = AngajatRepository.getInstance().readAll();
        } catch (Exception e) { System.out.println("Eroare incarcare angajati: " + e.getMessage()); }

        try {
            this.autori = AutorRepository.getInstance().readAll();
        } catch (Exception e) { System.out.println("Eroare incarcare autori: " + e.getMessage()); }

        try {
            List<Carte> toateCartile = CarteRepository.getInstance().readAll();
            for (Carte c : toateCartile) {
                if (c instanceof CarteFizica) {
                    CarteFizica cf = (CarteFizica) c;
                    carteFizica.put(cf.getTitlu(), cf);
                } else if (c instanceof CarteAudio) {
                    CarteAudio ca = (CarteAudio) c;
                    carteAudio.put(ca.getTitlu(), ca);                }
            }
        } catch (Exception e) { System.out.println("Eroare incarcare carti: " + e.getMessage()); }

        try {
            this.imprumuturi = ImprumutRepository.getInstance().readAll();
        } catch (Exception e) { System.out.println("Eroare incarcare imprumuturi: " + e.getMessage()); }

        try {
            List<ComandaRepository.ComandaBruta> comenziBrute = ComandaRepository.getInstance().readAllRaw();
            for (ComandaRepository.ComandaBruta cb : comenziBrute) {
                Client client = null;
                for (Client c : clienti) {
                    if (c.getId() == cb.clientId) {
                        client = c;
                        break;
                    }
                }
                Angajat angajat = null;
                for (Angajat a : angajati) {
                    if (a.getId() == cb.angajatId) {
                        angajat = a;
                        break;
                    }
                }
                if (client != null && angajat != null) {
                    comenzi.add(new Comanda(client, new ArrayList<>(), cb.dataComanda, angajat));
                }
            }
        } catch (Exception e) { System.out.println("Eroare incarcare comenzi: " + e.getMessage()); }

        try {
            List<RecenzieRepository.RecenzieBruta> recenziiBrute = RecenzieRepository.getInstance().readAllRaw();
            for (RecenzieRepository.RecenzieBruta rb : recenziiBrute) {
                Client client = null;
                for (Client c : clienti) {
                    if (c.getId() == rb.clientId) {
                        client = c;
                        break;
                    }
                }
                Carte carte = null;
                for (CarteFizica cf : carteFizica.values()) {
                    if (cf.getId() == rb.carteId) {
                        carte = cf;
                        break;
                    }
                }
                if (carte == null) {
                    for (CarteAudio ca : carteAudio.values()) {
                        if (ca.getId() == rb.carteId) {
                            carte = ca;
                            break;
                        }
                    }
                }
                if (client != null && carte != null) {
                    recenzii.add(new Recenzie(client, carte, rb.comentariu, rb.rating, rb.dataRecenzie));
                }
            }
        } catch (Exception e) { System.out.println("Eroare incarcare recenzii: " + e.getMessage()); }

        sincronizeazaContoareId();
    }


    public void adaugaCarteFizica(CarteFizica carte) {
        AuditService.getInstance().logAction("adaugaCarteFizica");
        if (carteFizica.containsKey(carte.getTitlu())) {
            System.out.println("Cartea există deja în inventar!");
            return;
        }
        carteFizica.put(carte.getTitlu(), carte);
        CarteRepository.getInstance().create(carte);
        System.out.println("Carte adăugată cu succes!");
    }

    public void adaugaCarteAudio(CarteAudio carte) {
        AuditService.getInstance().logAction("adaugaCarteAudio");
        if (carteAudio.containsKey(carte.getTitlu())) {
            System.out.println("Cartea există deja în inventar!");
            return;
        }
        carteAudio.put(carte.getTitlu(), carte);
        CarteRepository.getInstance().create(carte);
        System.out.println("Carte adăugată cu succes!");
    }

    public Carte cautaDupaTitlu(String titlu) {
        AuditService.getInstance().logAction("cautaDupaTitlu");
        if (carteFizica.containsKey(titlu)) {
            return carteFizica.get(titlu);
        }
        if (carteAudio.containsKey(titlu)) {
            return carteAudio.get(titlu);
        }
        System.out.println("Cartea nu a fost gasita!");
        return null;
    }

    public void cumpararaCarte(Client client, List<Carte> carti, Angajat angajat) {
        AuditService.getInstance().logAction("cumpararaCarte");
        if (!clienti.contains(client)) {
            System.out.println("Clientul nu este înregistrat!");
            return;
        }
        for (Carte carte : carti) {
            if (carte instanceof CarteFizica) {
                CarteFizica cf = (CarteFizica) carte;
                if (cf.getStoc() == 0) {
                    System.out.println("Cartea " + carte.getTitlu() + " nu este disponibilă!");
                    return;
                }
            }
        }
        for (Carte carte : carti) {
            if (carte instanceof CarteFizica) {
                CarteFizica cf = (CarteFizica) carte;
                cf.setStoc(cf.getStoc() - 1);
                CarteRepository.getInstance().update(cf);
            }
        }
        Comanda comanda = new Comanda(client, carti, LocalDate.now(), angajat);
        comenzi.add(comanda);
        ComandaRepository.getInstance().create(comanda);
        System.out.println("Comandă plasată cu succes! Total de plată: " + comanda.getPretFinal() + " lei");
    }

    public void imprumutaCarte(Client client, String titlu) {
        AuditService.getInstance().logAction("imprumutaCarte");
        if (!carteFizica.containsKey(titlu)) {
            System.out.println("Cartea nu există în inventar!");
            return;
        }
        CarteFizica carte = carteFizica.get(titlu);
        if (carte.getStoc() == 0) {
            System.out.println("Cartea nu este disponibilă!");
            return;
        }
        int imprumuturiActive = 0;
        for (Imprumut i : imprumuturi) {
            if (i.getClient().equals(client) && !i.isEsteReturnata()) {
                imprumuturiActive++;
            }
        }
        if (imprumuturiActive >= client.getNumarMaxImprumutari()) {
            System.out.println("Clientul a atins limita de împrumuturi!");
            return;
        }
        Imprumut imprumut = new Imprumut(client, carte, LocalDate.now());
        imprumuturi.add(imprumut);
        ImprumutRepository.getInstance().create(imprumut);
        carte.setStoc(carte.getStoc() - 1);
        CarteRepository.getInstance().update(carte);
        System.out.println("Carte împrumutată cu succes!");
    }

    public void returneazaCarte(Client client, String titlu) {
        AuditService.getInstance().logAction("returneazaCarte");
        Imprumut imprumutGasit = null;
        for (Imprumut i : imprumuturi) {
            if (i.getClient().equals(client)
                    && i.getCarte().getTitlu().equals(titlu)
                    && !i.isEsteReturnata()) {
                imprumutGasit = i;
                break;
            }
        }
        if (imprumutGasit == null) {
            System.out.println("Împrumutul nu a fost găsit!");
            return;
        }
        imprumutGasit.setEsteReturnata(true);
        imprumutGasit.setDataRetur(LocalDate.now());
        imprumutGasit.getCarte().setStoc(imprumutGasit.getCarte().getStoc() + 1);
        double penalizare = imprumutGasit.calculeazaPenalizare();
        imprumutGasit.setPenalizare(penalizare);
        ImprumutRepository.getInstance().update(imprumutGasit);
        CarteRepository.getInstance().update(imprumutGasit.getCarte());
        if (penalizare > 0) {
            System.out.println("Carte returnată cu întârziere! Penalizare: " + penalizare + " lei");
        } else {
            System.out.println("Carte returnată cu succes!");
        }
    }

    public void adaugaAutor(Autor autor) {
        AuditService.getInstance().logAction("adaugaAutor");
        autori.add(autor);
        AutorRepository.getInstance().create(autor);
        System.out.println("Autor adăugat cu succes!");
    }

    public Autor cautaAutorDupaNume(String nume) {
        AuditService.getInstance().logAction("cautaAutorDupaNume");
        for (Autor a : autori) {
            if (a.getNume().equalsIgnoreCase(nume)) {
                return a;
            }
        }
        System.out.println("Autorul nu a fost găsit!");
        return null;
    }

    public void inregistreazaClient(Client client) {
        AuditService.getInstance().logAction("inregistreazaClient");
        if (clienti.contains(client)) {
            System.out.println("Clientul este deja înregistrat!");
            return;
        }
        clienti.add(client);
        ClientRepository.getInstance().create(client);
        System.out.println("Client înregistrat cu succes!");
    }

    public Client cautaClientDupaNume(String nume) {
        AuditService.getInstance().logAction("cautaClientDupaNume");
        for (Client c : clienti) {
            if (c.getNume().equalsIgnoreCase(nume)) {
                return c;
            }
        }
        return null;
    }

    public void afiseazaToateCartile() {
        AuditService.getInstance().logAction("afiseazaToateCartile");
        System.out.println("=== Cărți fizice ===");
        carteFizica.values().forEach(System.out::println);
        System.out.println("=== Cărți audio ===");
        carteAudio.values().forEach(System.out::println);
    }

    public void afiseazaCartiDisponibile() {
        AuditService.getInstance().logAction("afiseazaCartiDisponibile");
        System.out.println("=== Cărți fizice disponibile ===");
        for (CarteFizica c : carteFizica.values()) {
            if (c.getStoc() > 0) {
                System.out.println(c);
            }
        }
        System.out.println("=== Cărți audio disponibile ===");
        for (CarteAudio c : carteAudio.values()) {
            System.out.println(c);
        }
    }

    public void afiseazaTotiClientii() {
        AuditService.getInstance().logAction("afiseazaTotiClientii");
        if (clienti.isEmpty()) {
            System.out.println("Nu există clienți înregistrați!");
            return;
        }
        System.out.println("=== Toți clienții ===");
        clienti.forEach(System.out::println);
    }

    public void afiseazaImprumuturiActive() {
        AuditService.getInstance().logAction("afiseazaImprumuturiActive");
        System.out.println("=== Împrumuturi active ===");
        for (Imprumut i : imprumuturi) {
            if (!i.isEsteReturnata()) {
                System.out.println(i);
            }
        }
    }

    public void afiseazaImprumuturiRestante() {
        AuditService.getInstance().logAction("afiseazaImprumuturiRestante");
        System.out.println("=== Împrumuturi restante ===");
        for (Imprumut i : imprumuturi) {
            if (!i.isEsteReturnata() && LocalDate.now().isAfter(i.getDataLimita())) {
                System.out.println(i + " | Penalizare: " + i.calculeazaPenalizare() + " lei");
            }
        }
    }

    public void afiseazaIstoriculClientului(Client client) {
        AuditService.getInstance().logAction("afiseazaIstoriculClientului");
        System.out.println("=== Istoricul clientului " + client.getNume() + " ===");
        System.out.println("-- Împrumuturi --");
        for (Imprumut i : imprumuturi) {
            if (i.getClient().equals(client)) {
                System.out.println(i);
            }
        }
        System.out.println("-- Comenzi --");
        for (Comanda c : comenzi) {
            if (c.getClient().equals(client)) {
                System.out.println(c);
            }
        }
    }

    public void adaugaAngajat(Angajat angajat) {
        AuditService.getInstance().logAction("adaugaAngajat");
        angajati.add(angajat);
        AngajatRepository.getInstance().create(angajat);
        System.out.println("Angajat adăugat cu succes!");
    }

    public void afiseazaAngajatiCuBonus() {
        AuditService.getInstance().logAction("afiseazaAngajatiCuBonus");
        System.out.println("=== Angajați cu bonus ===");
        for (Angajat a : angajati) {
            if (a.getAniVechime() >= 5) {
                System.out.println(a + " | Salariu total: " + a.getSalariuTotal() + " lei");
            }
        }
    }

    public Angajat cautaAngajatDupaNume(String nume) {
        AuditService.getInstance().logAction("cautaAngajatDupaNume");
        for (Angajat a : angajati) {
            if (a.getNume().equalsIgnoreCase(nume)) {
                return a;
            }
        }
        return null;
    }

    public void adaugaRecenzie(Client client, String titlu, String comentariu, int rating) {
        AuditService.getInstance().logAction("adaugaRecenzie");
        if (!clienti.contains(client)) {
            System.out.println("Clientul nu este înregistrat!");
            return;
        }
        Carte carte = cautaDupaTitlu(titlu);
        if (carte == null) return;
        if (rating < 1 || rating > 5) {
            System.out.println("Rating-ul trebuie să fie între 1 și 5!");
            return;
        }
        boolean aImprumutat = false;
        for (Imprumut i : imprumuturi) {
            if (i.getClient().equals(client) && i.getCarte().getTitlu().equals(titlu)) {
                aImprumutat = true;
                break;
            }
        }
        boolean aCumparat = false;
        for (Comanda c : comenzi) {
            if (c.getClient().equals(client)) {
                for (Carte carteCmd : c.getCarti()) {
                    if (carteCmd.getTitlu().equals(titlu)) {
                        aCumparat = true;
                        break;
                    }
                }
            }
        }
        if (!aImprumutat && !aCumparat) {
            System.out.println("Clientul nu poate lăsa o recenzie!");
            return;
        }
        Recenzie recenzie = new Recenzie(client, carte, comentariu, rating, LocalDate.now());
        recenzii.add(recenzie);
        RecenzieRepository.getInstance().create(recenzie);
        System.out.println("Recenzie adăugată cu succes!");
    }

    public void afiseazaRecenziiCarte(String titlu) {
        AuditService.getInstance().logAction("afiseazaRecenziiCarte");
        System.out.println("=== Recenzii pentru " + titlu + " ===");
        for (Recenzie r : recenzii) {
            if (r.getCarte().getTitlu().equals(titlu)) {
                System.out.println(r);
            }
        }
    }

    public void afiseazaRatingMediu(String titlu) {
        AuditService.getInstance().logAction("afiseazaRatingMediu");
        int total = 0;
        int contor = 0;
        for (Recenzie r : recenzii) {
            if (r.getCarte().getTitlu().equals(titlu)) {
                total += r.getRating();
                contor++;
            }
        }
        if (contor == 0) {
            System.out.println("Nu există recenzii pentru " + titlu);
        } else {
            System.out.println("Rating mediu pentru " + titlu + ": " + (double) total / contor + "/5");
        }
    }

//    public void afiseazaComenziClient(Client client) {
//        AuditService.getInstance().logAction("afiseazaComenziClient");
//        System.out.println("=== Comenzile clientului " + client.getNume() + " ===");
//        for (Comanda c : comenzi) {
//            if (c.getClient().equals(client)) {
//                System.out.println(c);
//            }
//        }
//    }

    public void afiseazaAutori() {
        AuditService.getInstance().logAction("afiseazaTotiAutorii");
        if (autori.isEmpty()) {
            System.out.println("Nu există autori înregistrați!");
            return;
        }
        System.out.println("=== Toți autorii ===");
        autori.forEach(System.out::println);
    }


    private void sincronizeazaContoareId() {
        try {
            int maxPersoanaId = 0;
            for (Client c : clienti) if (c.getId() > maxPersoanaId) maxPersoanaId = c.getId();
            for (Angajat a : angajati) if (a.getId() > maxPersoanaId) maxPersoanaId = a.getId();
            for (Autor au : autori) if (au.getId() > maxPersoanaId) maxPersoanaId = au.getId();

            java.lang.reflect.Field cntPersoana = biblioteca.model.persoana.Persoana.class.getDeclaredField("cnt");
            cntPersoana.setAccessible(true);
            cntPersoana.set(null, maxPersoanaId);

            int maxCarteId = 0;
            for (CarteFizica cf : carteFizica.values()) if (cf.getId() > maxCarteId) maxCarteId = cf.getId();
            for (CarteAudio ca : carteAudio.values()) if (ca.getId() > maxCarteId) maxCarteId = ca.getId();

            java.lang.reflect.Field cntCarte = biblioteca.model.carte.Carte.class.getDeclaredField("cnt");
            cntCarte.setAccessible(true);
            cntCarte.set(null, maxCarteId);

            int maxImpId = 0;
            for (Imprumut imp : imprumuturi) if (imp.getId() > maxImpId) maxImpId = imp.getId();

            java.lang.reflect.Field cntImp = biblioteca.model.tranzactii.Imprumut.class.getDeclaredField("cnt");
            cntImp.setAccessible(true);
            cntImp.set(null, maxImpId);

        } catch (Exception e) {
            System.out.println("Eroare la sincronizarea contoarelor ID: " + e.getMessage());
        }
    }
}