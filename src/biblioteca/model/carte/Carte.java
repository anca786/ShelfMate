package biblioteca.model.carte;
import biblioteca.model.persoana.Autor;
import java.util.List;
import java.util.Objects;

public class Carte implements Comparable<Carte>{
    private static int cnt = 0;
    private int id;
    private String titlu;
    private List<Autor> autori;
    private String gen;
    private double pretCumparare;

    public Carte(String titlu, List<Autor> autori, String gen, double pretCumparare) {
        this.id = ++cnt;
        this.titlu = titlu;
        this.autori = autori;
        this.gen = gen;
        this.pretCumparare = pretCumparare;
    }

    public Carte() {
    }

    public int getId() {
        return id;
    }

    public String getTitlu() {
        return titlu;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    public List<Autor> getAutori() {
        return autori;
    }

    public void setAutori(List<Autor> autori) {
        this.autori = autori;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getGen() {
        return gen;
    }

    public void setGen(String gen) {
        this.gen = gen;
    }

    public double getPretCumparare() {
        return pretCumparare;
    }

    public void setPretCumparare(double pretCumparare) {
        this.pretCumparare = pretCumparare;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Titlu: '" + titlu + "' | Gen: " + gen + " | Preț cumpărare: " + pretCumparare + " lei";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Carte carte = (Carte) o;
        return Objects.equals(titlu, carte.titlu);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(titlu);
    }

    @Override
    public int compareTo(Carte o) {
        return this.titlu.compareTo(o.titlu);
    }
}
