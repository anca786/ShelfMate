package biblioteca.model.persoana;

import java.lang.ref.Cleaner;
import java.time.LocalDate;

public class Client extends Persoana{
    private String adresa;
    private LocalDate dataInregistrare;
    private boolean estePremium;
    private int numarMaxImprumutari;

    public Client(String nume, String prenume, String email, String telefon, String adresa, LocalDate dataInregistrare, boolean estePremium) {
        super(nume, prenume, email, telefon);
        this.adresa = adresa;
        this.dataInregistrare = dataInregistrare;
        this.estePremium = estePremium;
        this.numarMaxImprumutari = estePremium ? 5 : 2;
    }

    public Client(String adresa, LocalDate dataInregistrare, boolean estePremium) {
        this.adresa = adresa;
        this.dataInregistrare = dataInregistrare;
        this.estePremium = estePremium;
        this.numarMaxImprumutari = estePremium ? 5 : 2;
    }

    public Client(){

    }

    public int getNumarMaxImprumutari() {
        return numarMaxImprumutari;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public LocalDate getDataInregistrare() {
        return dataInregistrare;
    }
    

    public boolean isEstePremium() {
        return estePremium;
    }

    public void setEstePremium(boolean estePremium) {
        this.estePremium = estePremium;
        this.numarMaxImprumutari = estePremium ? 5 : 2;
    }

    @Override
    public String toString() {
        return super.toString() + " | Adresă: " + adresa + " | Înregistrat la: " + dataInregistrare + " | Tip: " + (estePremium ? "Premium ✨" : "Standard");
    }
}
