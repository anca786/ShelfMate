package biblioteca.model.persoana;

public class Angajat extends Persoana{
    private String functie;
    private double salariu;
    private int aniVechime;

    public Angajat(String nume, String prenume, String email, String telefon, String functie, double salariu, int aniVechime) {
        super(nume, prenume, email, telefon);
        this.functie = functie;
        this.salariu = salariu;
        this.aniVechime = aniVechime;
    }

    public Angajat(String functie, double salariu, int aniVechime) {
        this.functie = functie;
        this.salariu = salariu;
        this.aniVechime = aniVechime;
    }

    public String getFunctie() {
        return functie;
    }

    public void setFunctie(String functie) {
        this.functie = functie;
    }

    public double getSalariu() {
        return salariu;
    }

    public void setSalariu(double salariu) {
        this.salariu = salariu;
    }

    public int getAniVechime() {
        return aniVechime;
    }

    public void setAniVechime(int aniVechime) {
        this.aniVechime = aniVechime;
    }

    public double getSalariuTotal() {
        if (aniVechime >= 10) return salariu * 1.50;
        else if (aniVechime >= 5) return salariu * 1.20;
        else return salariu;
    }

    @Override
    public String toString() {
        return super.toString() + " | Funcție: " + functie + " | Vechime: " + aniVechime + " ani | Salariu de bază: " + salariu + " lei";
    }
}
