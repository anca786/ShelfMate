package biblioteca.model.carte;
import biblioteca.model.persoana.Autor;
import java.util.List;

public class CarteFizica extends Carte{
    private int numarPagini;
    private double pretInchiriere;
    private int stoc;

    public CarteFizica(String titlu, List<Autor> autori, String gen, double pretCumparare, int numarPagini, double pretInchiriere, int stoc) {
        super(titlu, autori, gen, pretCumparare);
        this.numarPagini = numarPagini;
        this.pretInchiriere = pretInchiriere;
        this.stoc = stoc;
    }

    public CarteFizica(int numarPagini, double pretInchiriere, int stoc) {
        this.numarPagini = numarPagini;
        this.pretInchiriere = pretInchiriere;
        this.stoc = stoc;
    }

    public CarteFizica(){

    }

    public int getNumarPagini() {
        return numarPagini;
    }

    public void setNumarPagini(int numarPagini) {
        this.numarPagini = numarPagini;
    }

    public double getPretInchiriere() {
        return pretInchiriere;
    }

    public void setPretInchiriere(double pretInchiriere) {
        this.pretInchiriere = pretInchiriere;
    }

    public int getStoc() {
        return stoc;
    }

    public void setStoc(int stoc) {
        this.stoc = stoc;
    }

    @Override
    public String toString() {
        return "📚 CARTE FIZICĂ -> " + super.toString() +
                "\n   [Detalii]: " + numarPagini + " pagini | Preț închiriere: " + pretInchiriere + " lei | Stoc disponibil: " + stoc +
                "\n   [Autori]: " + getAutori();
    }
}
