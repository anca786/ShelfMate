package biblioteca.model.recenzie;

import biblioteca.model.carte.Carte;
import biblioteca.model.persoana.Client;

import java.time.LocalDate;

public class Recenzie {
    private Client client;
    private Carte carte;
    private String comentariu;
    private int rating;
    private LocalDate dataRecenzie;

    public Recenzie(Client client, Carte carte, String comentariu, int rating, LocalDate dataRecenzie) {
        this.client = client;
        this.carte = carte;
        this.comentariu = comentariu;
        this.rating = rating;
        this.dataRecenzie = dataRecenzie;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Carte getCarte() {
        return carte;
    }

    public void setCarte(Carte carte) {
        this.carte = carte;
    }

    public String getComentariu() {
        return comentariu;
    }

    public void setComentariu(String comentariu) {
        this.comentariu = comentariu;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public LocalDate getDataRecenzie() {
        return dataRecenzie;
    }

    public void setDataRecenzie(LocalDate dataRecenzie) {
        this.dataRecenzie = dataRecenzie;
    }

    @Override
    public String toString() {
        return "⭐ RECENZIE [" + rating + "/5] de la " + client.getNume() + " " + client.getPrenume() + " pentru '" + carte.getTitlu() + "'" +
                "\n   Comentariu: \"" + comentariu + "\" (" + dataRecenzie + ")";
    }
}
