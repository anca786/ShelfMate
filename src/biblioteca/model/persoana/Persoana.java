package biblioteca.model.persoana;

import java.util.Objects;

public class Persoana {
    private static int cnt = 0;
    private int id;
    private String nume;
    private String prenume;
    private String email;
    private String telefon;

    public Persoana(String nume, String prenume, String email, String telefon) {
        this.id = ++cnt;
        this.nume = nume;
        this.prenume = prenume;
        this.email = email;
        this.telefon = telefon;
    }

    public Persoana() {
    }

    public int getId() {
        return id;
    }


    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getPrenume() {
        return prenume;
    }

    public void setPrenume(String prenume) {
        this.prenume = prenume;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    @Override
    public String toString() {
        return nume + " " + prenume + " (Email: " + email + ", Tel: " + telefon + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Persoana persoana = (Persoana) o;
        return id == persoana.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
