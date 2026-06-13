package biblioteca.model.persoana;


import biblioteca.model.enums.TipOpera;

public class Autor extends Persoana{
    private String biografie;
    private String nationalitate;
    private TipOpera tipOpera;

    public Autor(String nume, String prenume, String email, String telefon, String biografie, String nationalitate, TipOpera tipOpera) {
        super(nume, prenume, email, telefon);
        this.biografie = biografie;
        this.nationalitate = nationalitate;
        this.tipOpera = tipOpera;
    }

    public Autor(String biografie, String nationalitate, TipOpera tipOpera) {
        this.biografie = biografie;
        this.nationalitate = nationalitate;
        this.tipOpera = tipOpera;
    }

    public String getBiografie() {
        return biografie;
    }

    public void setBiografie(String biografie) {
        this.biografie = biografie;
    }

    public String getNationalitate() {
        return nationalitate;
    }

    public void setNationalitate(String nationalitate) {
        this.nationalitate = nationalitate;
    }

    public TipOpera getTipOpera() {
        return tipOpera;
    }

    public void setTipOpera(TipOpera tipOpera) {
        this.tipOpera = tipOpera;
    }

    @Override
    public String toString() {
        return super.toString() + " | Naționalitate: " + nationalitate + " | Gen operă: " + tipOpera;
    }
}
