package biblioteca.model.carte;
import biblioteca.model.persoana.Autor;
import java.util.List;

public class CarteAudio extends Carte{
    private int durata;
    private String narator;
    private String format;

    public CarteAudio(String titlu, List<Autor> autori, String gen, double pretCumparare, int durata, String narator, String format) {
        super(titlu, autori, gen, pretCumparare);
        this.durata = durata;
        this.narator = narator;
        this.format = format;
    }

    public CarteAudio(int durata, String narator, String format) {
        this.durata = durata;
        this.narator = narator;
        this.format = format;
    }

    public int getDurata() {
        return durata;
    }

    public void setDurata(int durata) {
        this.durata = durata;
    }

    public String getNarator() {
        return narator;
    }

    public void setNarator(String narator) {
        this.narator = narator;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    @Override
    public String toString() {
        return "🎧 CARTE AUDIO -> " + super.toString() +
                "\n   [Detalii]: Durată: " + durata + " min | Narator: " + narator + " | Format: " + format +
                "\n   [Autori]: " + getAutori();
    }
}
