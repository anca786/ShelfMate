package biblioteca.model.tranzactii;

import biblioteca.model.carte.Carte;
import biblioteca.model.persoana.Angajat;
import biblioteca.model.persoana.Client;

import java.time.LocalDate;
import java.util.List;

public class Comanda {
    private Client client;
    private List<Carte> carti;
    private LocalDate dataComanda;
    private double pretFinal;
    private Angajat angajat;

    public Comanda(Client client, List<Carte> carti, LocalDate dataComanda, Angajat angajat) {
        this.client = client;
        this.carti = carti;
        this.dataComanda = dataComanda;
        this.angajat = angajat;
        calculeazaPretFinal();
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public List<Carte> getCarti() {
        return carti;
    }

    public void setCarti(List<Carte> carti) {
        this.carti = carti;
    }

    public LocalDate getDataComanda() {
        return dataComanda;
    }

    public void setDataComanda(LocalDate dataComanda) {
        this.dataComanda = dataComanda;
    }

    public double getPretFinal() {
        return pretFinal;
    }


    public Angajat getAngajat() {
        return angajat;
    }

    public void setAngajat(Angajat angajat) {
        this.angajat = angajat;
    }

    public void calculeazaPretFinal()
    {
        double pret = carti.stream()
                .mapToDouble(Carte::getPretCumparare)
                .sum();
        this.pretFinal = client.isEstePremium() ? pret * 0.80 : pret;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("🛒 COMANDĂ | Client: ").append(client.getNume()).append(" ").append(client.getPrenume())
                .append(" | Procesată de: ").append(angajat.getNume()).append(" (").append(dataComanda).append(")")
                .append("\n   Cărți cumpărate: ");

        for (int i = 0; i < carti.size(); i++) {
            sb.append("'").append(carti.get(i).getTitlu()).append("'");
            if (i < carti.size() - 1) sb.append(", ");
        }

        sb.append("\n   Total de plată: ").append(pretFinal).append(" lei");
        return sb.toString();
    }
}
