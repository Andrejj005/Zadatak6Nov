public class Konobar extends Zaposleni {
    private double prekovremeniSati;

    public Konobar(String id, String ime, String prezime, double plataPoSatu, double ukupanBrojSati, double prekovremeniSati) {
        super(id, ime, prezime, plataPoSatu, ukupanBrojSati);
        this.prekovremeniSati = prekovremeniSati;
    }

    @Override
    public double obracunajPlatu() {
        // Redovna zarada za sedmicu
        double redovnaZarada = getUkupanBrojSati() * getPlataPoSatu();

        // Prekovremena zarada (20% veća satnica)
        double prekovremenaZarada = prekovremeniSati * getPlataPoSatu() * 1.20;

        // Mjesečna plata = 4 sedmice
        return 4 * (redovnaZarada + prekovremenaZarada);
    }

    @Override
    public String toString() {
        return "TIP: Konobar\n" +
               super.toString() + "\n" +
               "Prekovremeni sati: " + prekovremeniSati;
    }
}