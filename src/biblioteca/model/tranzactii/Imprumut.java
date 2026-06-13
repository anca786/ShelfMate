package biblioteca.model.tranzactii;

import biblioteca.model.carte.CarteFizica;
import biblioteca.model.persoana.Client;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Imprumut {
    private static int cnt = 0;
    private int id;
    private Client client;
    private CarteFizica carte;
    private LocalDate dataImprumut;
    private LocalDate dataLimita;
    private LocalDate dataRetur;
    private boolean esteReturnata;
    private double penalizare;

    public Imprumut(Client client, CarteFizica carte, LocalDate dataImprumut) {
        this.id = ++cnt;
        this.client = client;
        this.carte = carte;
        this.dataImprumut = dataImprumut;
        this.dataLimita = dataImprumut.plusDays(14);
        this.esteReturnata = false;
        this.penalizare = 0;
    }

    public int getId() {
        return id;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public CarteFizica getCarte() {
        return carte;
    }

    public void setCarte(CarteFizica carte) {
        this.carte = carte;
    }

    public LocalDate getDataImprumut() {
        return dataImprumut;
    }

    public void setDataImprumut(LocalDate dataImprumut) {
        this.dataImprumut = dataImprumut;
    }

    public LocalDate getDataLimita() {
        return dataLimita;
    }

    public void setDataLimita(LocalDate dataLimita) {
        this.dataLimita = dataLimita;
    }

    public LocalDate getDataRetur() {
        return dataRetur;
    }

    public void setDataRetur(LocalDate dataRetur) {
        this.dataRetur = dataRetur;
    }

    public boolean isEsteReturnata() {
        return esteReturnata;
    }

    public void setEsteReturnata(boolean esteReturnata) {
        this.esteReturnata = esteReturnata;
    }

    public double getPenalizare() {
        return penalizare;
    }

    public double calculeazaPenalizare() {
        if (dataRetur != null && dataRetur.isAfter(dataLimita)) {
            long zileIntarziere = ChronoUnit.DAYS.between(dataLimita, dataRetur);
            return zileIntarziere * 1.5;
        }
        return 0;
    }

    public void setPenalizare(double penalizare) {
        this.penalizare = penalizare;
    }


    @Override
    public String toString() {
        return "🔄 ÎMPRUMUT #" + id + " | Client: " + client.getNume() + " " + client.getPrenume() + " | Carte: '" + carte.getTitlu() + "'" +
                "\n   Perioadă: " + dataImprumut + " până la " + dataLimita +
                (esteReturnata ? " | Returnată la: " + dataRetur : " | 🔴 NERETURNATĂ") +
                (penalizare > 0 ? " | Penalizare: " + penalizare + " lei" : "");
    }
}
