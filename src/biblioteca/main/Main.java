package biblioteca.main;

import biblioteca.model.carte.CarteAudio;
import biblioteca.model.carte.CarteFizica;
import biblioteca.model.enums.TipOpera;
import biblioteca.model.persoana.Angajat;
import biblioteca.model.persoana.Autor;
import biblioteca.model.persoana.Client;
import biblioteca.repository.DatabaseConnection;
import biblioteca.service.BibliotecaService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DatabaseConnection.getInstance();
        BibliotecaService service = new BibliotecaService();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            System.out.println("\n======= MENIU BIBLIOTECĂ =======");
            System.out.println("1. Adauga autor");
            System.out.println("2. Adaugă Carte Fizică");
            System.out.println("3. Adaugă Carte Audio");
            System.out.println("4. Înregistrează Client");
            System.out.println("5. Înregistrează Angajat");
            System.out.println("6. Caută carte după titlu");
            System.out.println("7. Împrumută o carte");
            System.out.println("8. Returnează o carte");
            System.out.println("9. Cumpără cărți");
            System.out.println("10. Adaugă recenzie");
            System.out.println("11. Afișează toți autorii");
            System.out.println("12. Afișează toate cărțile");
            System.out.println("13. Afișează cărți disponibile");
            System.out.println("14. Afișează toți clienții");
            System.out.println("15. Afișează împrumuturi active");
            System.out.println("16. Afișează împrumuturi restante");
            System.out.println("17. Afișează istoricul unui client");
            System.out.println("18. Afișează angajații cu bonus");
            System.out.println("19. Afișează recenziile unei cărți");
            System.out.println("20. Afișează rating mediu carte");
            System.out.println("0. Ieșire");
            System.out.print("Alege opțiunea: ");


            int optiune = scanner.nextInt();
            scanner.nextLine();

            switch (optiune) {
                case 1:
                    System.out.print("Nume: ");
                    String numeAut = scanner.nextLine();
                    System.out.print("Prenume: ");
                    String prenumeAut = scanner.nextLine();
                    System.out.print("Email: ");
                    String emailAut = scanner.nextLine();
                    System.out.print("Telefon: ");
                    String telefonAut = scanner.nextLine();
                    System.out.print("Biografie: ");
                    String bio = scanner.nextLine();
                    System.out.print("Nationalitate: ");
                    String nat = scanner.nextLine();
                    System.out.print("Tip opera (POEZIE/ROMAN/NUVELA/BIOGRAFIE/STIINTA_FICTIUNE/THRILLER): ");
                    String tipOp = scanner.nextLine();
                    service.adaugaAutor(new Autor(numeAut, prenumeAut, emailAut, telefonAut, bio, nat, TipOpera.valueOf(tipOp)));
                    break;

                case 2:
                    System.out.print("Titlu: ");
                    String titluF = scanner.nextLine();
                    System.out.print("Nume autor (sau 'stop' pentru a termina): ");
                    List<Autor> autoriCarte = new ArrayList<>();
                    String numeAutorF = scanner.nextLine();
                    while (!numeAutorF.equals("stop")) {
                        Autor autorGasit = service.cautaAutorDupaNume(numeAutorF);
                        if (autorGasit != null) {
                            autoriCarte.add(autorGasit);
                        }
                        System.out.print("Nume autor (sau 'stop' pentru a termina): ");
                        numeAutorF = scanner.nextLine();
                    }

                    System.out.print("Gen: ");
                    String genF = scanner.nextLine();
                    System.out.print("Pret cumparare: ");
                    double pretCumparareF = scanner.nextDouble();
                    System.out.print("Numar pagini: ");
                    int pagini = scanner.nextInt();
                    System.out.print("Pret inchiriere: ");
                    double pretInchiriere = scanner.nextDouble();
                    System.out.print("Stoc: ");
                    int stoc = scanner.nextInt();
                    scanner.nextLine();
                    service.adaugaCarteFizica(new CarteFizica(titluF, autoriCarte, genF, pretCumparareF, pagini, pretInchiriere, stoc));
                    break;

                case 3:
                    System.out.print("Titlu: ");
                    String titluA = scanner.nextLine();
                    System.out.print("Nume autor (sau 'stop' pentru a termina): ");
                    List<Autor> autoriCarteAudio = new ArrayList<>();
                    String numeAutorA = scanner.nextLine();
                    while (!numeAutorA.equals("stop")) {
                        Autor autorGasit = service.cautaAutorDupaNume(numeAutorA);
                        if (autorGasit != null) {
                            autoriCarteAudio.add(autorGasit);
                        }
                        System.out.print("Nume autor (sau 'stop' pentru a termina): ");
                        numeAutorA = scanner.nextLine();
                    }
                    System.out.print("Gen: ");
                    String genA = scanner.nextLine();
                    System.out.print("Pret cumparare: ");
                    double pretCumparareA = scanner.nextDouble();
                    System.out.print("Durata (minute): ");
                    int durata = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Narator: ");
                    String narator = scanner.nextLine();
                    System.out.print("Format (MP3, AAC etc): ");
                    String format = scanner.nextLine();
                    service.adaugaCarteAudio(new CarteAudio(titluA, autoriCarteAudio, genA, pretCumparareA, durata, narator, format));
                    break;

                case 4:
                    System.out.print("Nume: ");
                    String numeC = scanner.nextLine();
                    System.out.print("Prenume: ");
                    String prenumeC = scanner.nextLine();
                    System.out.print("Email: ");
                    String emailC = scanner.nextLine();
                    System.out.print("Telefon: ");
                    String telefonC = scanner.nextLine();
                    System.out.print("Adresa: ");
                    String adresaC = scanner.nextLine();
                    System.out.print("Este premium? (true/false): ");
                    boolean premium = scanner.nextBoolean();
                    scanner.nextLine();
                    service.inregistreazaClient(new Client(numeC, prenumeC, emailC, telefonC, adresaC, LocalDate.now(), premium));
                    break;

                case 5:
                    System.out.print("Nume: ");
                    String numeA = scanner.nextLine();
                    System.out.print("Prenume: ");
                    String prenumeA = scanner.nextLine();
                    System.out.print("Email: ");
                    String emailA = scanner.nextLine();
                    System.out.print("Telefon: ");
                    String telefonA = scanner.nextLine();
                    System.out.print("Functie: ");
                    String functie = scanner.nextLine();
                    System.out.print("Salariu: ");
                    double salariu = scanner.nextDouble();
                    System.out.print("Ani vechime: ");
                    int aniVechime = scanner.nextInt();
                    scanner.nextLine();
                    service.adaugaAngajat(new Angajat(numeA, prenumeA, emailA, telefonA, functie, salariu, aniVechime));
                    break;

                case 6:
                    System.out.print("Titlu: ");
                    String titluCauta = scanner.nextLine();
                    System.out.println(service.cautaDupaTitlu(titluCauta));
                    break;

                case 7:
                    System.out.print("Numele clientului: ");
                    String numeImp = scanner.nextLine();
                    System.out.print("Titlu carte: ");
                    String titluImp = scanner.nextLine();
                    Client clientImp = service.cautaClientDupaNume(numeImp);
                    if (clientImp == null) {
                        System.out.println("Clientul nu a fost găsit!");
                    } else {
                        service.imprumutaCarte(clientImp, titluImp);
                    }
                    break;

                case 8:
                    System.out.print("Numele clientului: ");
                    String numeRet = scanner.nextLine();
                    System.out.print("Titlu carte: ");
                    String titluRet = scanner.nextLine();
                    Client clientRet = service.cautaClientDupaNume(numeRet);
                    if (clientRet == null) {
                        System.out.println("Clientul nu a fost găsit!");
                    } else {
                        service.returneazaCarte(clientRet, titluRet);
                    }
                    break;

                case 9:
                    System.out.print("Numele clientului: ");
                    String numeCump = scanner.nextLine();
                    System.out.print("Numele angajatului: ");
                    String numeAng = scanner.nextLine();
                    Client clientCump = service.cautaClientDupaNume(numeCump);
                    Angajat angajat = service.cautaAngajatDupaNume(numeAng);
                    if (clientCump == null || angajat == null) {
                        System.out.println("Clientul sau angajatul nu a fost găsit!");
                        break;
                    }
                    List<biblioteca.model.carte.Carte> cartiCump = new ArrayList<>();
                    String titluCump = "";
                    while (true) {
                        System.out.print("Titlu carte (sau 'stop' pentru a termina): ");
                        titluCump = scanner.nextLine();
                        if (titluCump.equals("stop")) break;
                        biblioteca.model.carte.Carte carteCump = service.cautaDupaTitlu(titluCump);
                        if (carteCump != null) cartiCump.add(carteCump);
                    }
                    if (!cartiCump.isEmpty()) {
                        service.cumpararaCarte(clientCump, cartiCump, angajat);
                    }
                    break;

                case 10:
                    System.out.print("Numele clientului: ");
                    String numeRec = scanner.nextLine();
                    System.out.print("Titlu carte: ");
                    String titluRec = scanner.nextLine();
                    System.out.print("Comentariu: ");
                    String comentariu = scanner.nextLine();
                    System.out.print("Rating (1-5): ");
                    int rating = scanner.nextInt();
                    scanner.nextLine();
                    Client clientRec = service.cautaClientDupaNume(numeRec);
                    if (clientRec == null) {
                        System.out.println("Clientul nu a fost găsit!");
                    } else {
                        service.adaugaRecenzie(clientRec, titluRec, comentariu, rating);
                    }
                    break;

                case 11:
                    service.afiseazaAutori();
                    break;

                case 12:
                    service.afiseazaToateCartile();
                    break;

                case 13:
                    service.afiseazaCartiDisponibile();
                    break;

                case 14:
                    service.afiseazaTotiClientii();
                    break;

                case 15:
                    service.afiseazaImprumuturiActive();
                    break;

                case 16:
                    service.afiseazaImprumuturiRestante();
                    break;

                case 17:
                    System.out.print("Numele clientului: ");
                    String numeIst = scanner.nextLine();
                    Client clientIst = service.cautaClientDupaNume(numeIst);
                    if (clientIst == null) {
                        System.out.println("Clientul nu a fost găsit!");
                    } else {
                        service.afiseazaIstoriculClientului(clientIst);
                    }
                    break;

                case 18:
                    service.afiseazaAngajatiCuBonus();
                    break;

                case 19:
                    System.out.print("Titlu carte: ");
                    String titluRev = scanner.nextLine();
                    service.afiseazaRecenziiCarte(titluRev);
                    break;

                case 20:
                    System.out.print("Titlu carte: ");
                    String titluRating = scanner.nextLine();
                    service.afiseazaRatingMediu(titluRating);
                    break;


                case 0:
                    running = false;
                    System.out.println("La revedere!");
                    break;

                default:
                    System.out.println("Opțiune invalidă!");
            }
        }
        scanner.close();
    }
}